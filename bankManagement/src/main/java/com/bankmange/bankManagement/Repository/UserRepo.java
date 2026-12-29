package com.bankmange.bankManagement.Repository;

import com.bankmange.bankManagement.entity.UserEnt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserEnt, Integer> {

    UserEnt findByUserName(String userName);
    @Query("SELECT MAX(a.userId) FROM UserEnt a")
    Integer findMaxId();
}
