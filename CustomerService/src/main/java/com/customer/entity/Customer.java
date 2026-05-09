package com.customer.entity;

import com.customer.model.KycStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Entity
@Table(name = "customers",
uniqueConstraints = {
    @UniqueConstraint(name="uniq_customers_email", columnNames = "email"),
    @UniqueConstraint(name="uniq_customers_external_id", columnNames = "externalid")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    @Column(name="version", nullable = false)
    private Integer version;
    
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;
    
    @Column(name = "email", nullable = false)
    private String email;
    
    @Column(name = "phone")
    private String phone;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "external_id", nullable = false, unique = true)
    private String externalId;

    @Enumerated(EnumType.STRING)
    @Column(name = "kyc-status", nullable = false)
    private KycStatus kycStatus;

    @Column(name="active", nullable = false)
    private boolean active;

    @Column(name="request_fingerprint", nullable = false)
    private String requestFingerprint;

    @CreationTimestamp
    @Column(name="created_at", nullable = false, updatable = false)
    private Timestamp createdAt;

    @UpdateTimestamp
    @Column(name="updated_at", nullable = false)
    private Timestamp updatedAt;
}

