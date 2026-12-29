package com.bankmange.bankManagement.Repository;

import com.bankmange.bankManagement.entity.AccountEnt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BankManRepo extends JpaRepository<AccountEnt, Integer> {

    @Query("SELECT MAX(a.accountNumber) FROM AccountEnt a")
    Integer findMaxAccountNumber();
}
