package com.customer.service;

import com.commons.exception.VersionMismatchException;
import com.customer.dto.*;
import com.customer.entity.Customer;
import com.customer.exceptions.ConflictException;
import com.customer.exceptions.CustomerNotFoundException;
import com.customer.exceptions.ResourceNotFoundException;
import com.customer.mapper.CustomerMapper;
import com.customer.model.KycStatus;
import com.customer.repository.CustomerRepository;
import com.customer.util.Fingerprints;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService {
    
    private final CustomerMapper mapper;
    private final CustomerRepository repository;

    public CustomerCreatedResponse create(CustomerRequest request) {

        log.info("CustomerService - Creating customer with email: {}", request.getEmail());
        String externalId = request.getExternalId();
        String fp = Fingerprints.customerCreate(request.getFirstName(), request.getLastName(), request.getEmail(), request.getPhone(), request.getAddress());
        Optional<Customer> existingCustomer = repository.findByExternalId(externalId);
        //customer with same externalId existes
        if(existingCustomer.isPresent()) {
            Customer customer = existingCustomer.get();
            if(customer.getRequestFingerprint().equals(fp)) {
                return mapper.toCreatedResponse(customer);
            } else {
                throw new ConflictException("ExternalId already exists with different data");
            }
        }
        //customer with same email existes
        if(repository.existsByEmail(request.getEmail())){
            throw new ConflictException("Email already exists with different data");
        }

        Customer entity = mapper.toEntity(request);
        entity.setActive(false);
        entity.setKycStatus(KycStatus.PENDING);
        entity.setRequestFingerprint(fp);
        Customer savedCustomer = repository.saveAndFlush(entity);
        return mapper.toCreatedResponse(savedCustomer);
    }

    public CustomerResponse getByExternalId(String externalId){
        log.info("CustomerService - getByExternalId(): {}", externalId);
     Customer customer = repository.findByExternalId(externalId).orElseThrow(() -> new ResourceNotFoundException("Customer with externalId"));
     return mapper.toResponse(customer);
    }

    public boolean exists(String externalId){

        return repository.findByExternalId(externalId).isPresent();
    }

    public boolean existsByEmail(String email){

        return repository.existsByEmail(email);
    }

    public CustomerResponse getById(Long id){
        log.info("CustomerService - getById(): {}", id);
        return repository.findById(id)
                .map(mapper::toResponse).orElseThrow(() -> new ResourceNotFoundException(("Customer with id: "+id+" not found")));
    }

    public Integer updateCustomer(String id, UpdateCustomerRequest request, Integer expected){

        log.info("CustemerService - updateCustomer() : {}", request.getEmail());
       Customer c =  repository.findByExternalId(id).orElseThrow(() -> new CustomerNotFoundException("Customer with exeernalId "+id+" not found"));
       if(expected == null){
           throw new RuntimeException("If-Match header is required");
       }
       if(!expected.equals(c.getVersion())){
           throw new VersionMismatchException("Stale version. Current=" + c.getVersion() + ", If-Match=" + expected);
       }
        mapper.updateCustomerFromRequest(request, c);
       Customer customer = repository.save(c);
       return mapper.toResponse(customer).getVersion();
    }

    public Integer updateKycStatus(String id, String kycStatus){
        log.info("CustomerService - updateKycStatus(): {}", kycStatus);
        Customer c = repository.findByExternalId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with externalId: " + id));


        if ("VERIFIED".equalsIgnoreCase(kycStatus)) {
            CustomerRegistrationRequest request =
                    new CustomerRegistrationRequest(c.getEmail(), "default-password", c.getExternalId());
           // authServiceClient.registerCustomer(request);
            c.setKycStatus(KycStatus.VERIFIED);
            c.setActive(true);
            repository.save(c);
        }
        return c.getVersion();
    }

}

