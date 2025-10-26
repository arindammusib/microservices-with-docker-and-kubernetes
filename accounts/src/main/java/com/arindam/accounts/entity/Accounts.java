package com.arindam.accounts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Accounts {
    @Id
    private long customerId;
    private long accountNumber;
    private String accountType;
    private String branchAddress;
}
