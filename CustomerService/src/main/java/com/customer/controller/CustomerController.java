package com.customer.controller;

import com.customer.dto.*;
import com.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Slf4j
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    
    @Autowired
    private CustomerService customerService;

    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Customer service is up!");
    }

    @PostMapping("/")
    public ResponseEntity<CustomerCreatedResponse> createCustomer(@Valid @RequestBody CustomerRequest request) {
        log.info("CustomerController - createCustomer: {}",request.getFirstName());
        CustomerCreatedResponse body = customerService.create(request);
        URI location = URI.create("/api/v1/customers/" + body.getExternalId());
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{externalId}")
    @PreAuthorize("hasAuthority('SCOPE_fdx:customers.read')")
    public ResponseEntity<CustomerResponse> getCustomerByExternalId(@PathVariable String externalId){
        log.info("CustomerController - getCustomerByExternalId: {}",externalId);
       CustomerResponse response =  customerService.getByExternalId(externalId);
        return ResponseEntity.ok()
                .eTag("\"" + response.getVersion() + "\"")  // RFC: ETag is a quoted string
                .body(response);
    }

    @GetMapping("/{externalId}/exists")
    @PreAuthorize("hasAuthority('SCOPE_fdx:customers.read')")
    public ResponseEntity<Boolean> checkCustomerExists(@PathVariable String externalId){
        log.info("CustomerController - checkCustomerExists: {}",externalId);
        boolean exists = customerService.exists(externalId);
        URI location = URI.create("/api/v1/customers/" + externalId);
        return ResponseEntity.created(location).body(exists);
    }

    @PreAuthorize("hasAuthority('SCOPE_admin:users.write')")
    @PatchMapping("/{id}/kyc-status")
    public ResponseEntity<Void> updateKycStatus(
            @PathVariable String id,
            @RequestBody UpdateKycStatusRequest request) {

        Integer newVersion = customerService.updateKycStatus(id, request.getKycStatus());

        // ✅ Return 204 No Content, only ETag
        return ResponseEntity.noContent()
                .eTag("\"" + newVersion + "\"")
                .build();
    }
    private Integer parseIfMatch(String ifMatch) {
        if (ifMatch == null || ifMatch.isBlank()) return null;
        // Accept bare numbers (e.g. 3) or quoted ("3")
        String v = ifMatch.replace("\"", "").trim();
        return Integer.valueOf(v);
    }

    @PatchMapping("/customers/{id}")
    public ResponseEntity<Void> updateCustomer(
            @PathVariable String id,
            @RequestHeader(name = "If-Match", required = false) String ifMatch,
            @RequestBody UpdateCustomerRequest request) {
        log.info("CustomerController - updateCustomer: {}",request.getFirstName());
        Integer expected = parseIfMatch(ifMatch);
        Integer newVersion = customerService.updateCustomer(id, request, expected);

        // ✅ Return 200 OK, no body, only ETag
        return ResponseEntity.ok()
                .eTag("\"" + newVersion + "\"")
                .build();
    }

    @GetMapping("/customers/exists")
    @PreAuthorize("hasAuthority('SCOPE_fdx:customers.read')")
    public ResponseEntity<Boolean> existsByEmail(@RequestParam String email) {
        log.info("CustomerController - existsByEmail: {}",email);
        //return ResponseEntity.ok(service.existsByEmail(email));
        return ResponseEntity.ok(customerService.existsByEmail(email));

    }

}

