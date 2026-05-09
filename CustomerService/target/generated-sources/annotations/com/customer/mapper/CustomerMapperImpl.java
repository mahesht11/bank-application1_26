package com.customer.mapper;

import com.customer.dto.CustomerCreatedResponse;
import com.customer.dto.CustomerRequest;
import com.customer.dto.CustomerResponse;
import com.customer.dto.UpdateCustomerRequest;
import com.customer.entity.Customer;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.annotation.processing.Generated;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-06T22:02:34+0530",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class CustomerMapperImpl implements CustomerMapper {

    private final DatatypeFactory datatypeFactory;

    public CustomerMapperImpl() {
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        }
        catch ( DatatypeConfigurationException ex ) {
            throw new RuntimeException( ex );
        }
    }

    @Override
    public Customer toEntity(CustomerRequest request) {
        if ( request == null ) {
            return null;
        }

        Customer.CustomerBuilder customer = Customer.builder();

        customer.firstName( request.getFirstName() );
        customer.lastName( request.getLastName() );
        customer.email( request.getEmail() );
        customer.phone( request.getPhone() );
        customer.address( request.getAddress() );
        customer.externalId( request.getExternalId() );

        return customer.build();
    }

    @Override
    public CustomerResponse toResponse(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerResponse.CustomerResponseBuilder customerResponse = CustomerResponse.builder();

        customerResponse.id( customer.getId() );
        customerResponse.firstName( customer.getFirstName() );
        customerResponse.lastName( customer.getLastName() );
        customerResponse.email( customer.getEmail() );
        customerResponse.phone( customer.getPhone() );
        customerResponse.address( customer.getAddress() );
        customerResponse.externalId( customer.getExternalId() );
        customerResponse.active( customer.isActive() );
        customerResponse.kycStatus( customer.getKycStatus() );
        customerResponse.createdAt( xmlGregorianCalendarToLocalDateTime( dateToXmlGregorianCalendar( customer.getCreatedAt() ) ) );
        customerResponse.updatedAt( xmlGregorianCalendarToLocalDateTime( dateToXmlGregorianCalendar( customer.getUpdatedAt() ) ) );
        customerResponse.version( customer.getVersion() );

        return customerResponse.build();
    }

    @Override
    public CustomerCreatedResponse toCreatedResponse(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerCreatedResponse.CustomerCreatedResponseBuilder customerCreatedResponse = CustomerCreatedResponse.builder();

        customerCreatedResponse.externalId( customer.getExternalId() );
        customerCreatedResponse.kycStatus( customer.getKycStatus() );
        customerCreatedResponse.version( customer.getVersion() );
        customerCreatedResponse.createdAt( xmlGregorianCalendarToLocalDateTime( dateToXmlGregorianCalendar( customer.getCreatedAt() ) ) );

        return customerCreatedResponse.build();
    }

    @Override
    public void updateCustomerFromRequest(UpdateCustomerRequest request, Customer customer) {
        if ( request == null ) {
            return;
        }

        if ( request.getFirstName() != null ) {
            customer.setFirstName( request.getFirstName() );
        }
        if ( request.getLastName() != null ) {
            customer.setLastName( request.getLastName() );
        }
        if ( request.getEmail() != null ) {
            customer.setEmail( request.getEmail() );
        }
        if ( request.getPhone() != null ) {
            customer.setPhone( request.getPhone() );
        }
        if ( request.getAddress() != null ) {
            customer.setAddress( request.getAddress() );
        }
    }

    private XMLGregorianCalendar dateToXmlGregorianCalendar( Date date ) {
        if ( date == null ) {
            return null;
        }

        GregorianCalendar c = new GregorianCalendar();
        c.setTime( date );
        return datatypeFactory.newXMLGregorianCalendar( c );
    }

    private static LocalDateTime xmlGregorianCalendarToLocalDateTime( XMLGregorianCalendar xcal ) {
        if ( xcal == null ) {
            return null;
        }

        if ( xcal.getYear() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMonth() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getDay() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getHour() != DatatypeConstants.FIELD_UNDEFINED
            && xcal.getMinute() != DatatypeConstants.FIELD_UNDEFINED
        ) {
            if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED
                && xcal.getMillisecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond(),
                    Duration.ofMillis( xcal.getMillisecond() ).getNano()
                );
            }
            else if ( xcal.getSecond() != DatatypeConstants.FIELD_UNDEFINED ) {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute(),
                    xcal.getSecond()
                );
            }
            else {
                return LocalDateTime.of(
                    xcal.getYear(),
                    xcal.getMonth(),
                    xcal.getDay(),
                    xcal.getHour(),
                    xcal.getMinute()
                );
            }
        }
        return null;
    }
}
