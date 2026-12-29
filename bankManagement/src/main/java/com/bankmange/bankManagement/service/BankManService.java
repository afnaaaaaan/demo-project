package com.bankmange.bankManagement.service;

import com.bankmange.bankManagement.Repository.BankManRepo;
import com.bankmange.bankManagement.Repository.UserRepo;
import com.bankmange.bankManagement.config.SecurityConfig;
import com.bankmange.bankManagement.dto.LoginRequest;
import com.bankmange.bankManagement.dto.LoginResponse;
import com.bankmange.bankManagement.dto.RegisterRequest;
import com.bankmange.bankManagement.dto.RegisterResponse;
import com.bankmange.bankManagement.entity.AccountEnt;
import com.bankmange.bankManagement.entity.UserEnt;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BankManService {

    @Autowired
    private BankManRepo bankManRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    public AccountEnt getAccount(int id) {
     AccountEnt  account  = bankManRepo.findById(id).orElse(null);
     if(account != null){
         System.out.println("Account found!");
     }
     else {
         System.out.println("Account Does not exist");
     }
     return account;
    }

    public List<AccountEnt> getAll(){
        return bankManRepo.findAll();
    }

    public AccountEnt saveAccount(AccountEnt accountEnt){
        return bankManRepo.save(accountEnt);
    }

    public AccountEnt updateAcc(AccountEnt accountEnt){
        return bankManRepo.save(accountEnt);
    }

    @Transactional
    public void delAcc(int accountNumber){
        bankManRepo.deleteById(accountNumber);
    }

    public LoginResponse login(LoginRequest loginRequest){
        UserEnt user = userRepo.findByUserName(loginRequest.getUserName());

        if(user!=null){
            if(passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
                AccountEnt accountEnt = getAccount(user.getAcNum());
                LoginResponse response = new LoginResponse();
                response.setUsername(user.getUserName());
                response.setAcNum(user.getAcNum());
                response.setName(accountEnt.getName());
                response.setBalance(accountEnt.getBalance());
                return response;
            }
            else{
                return null;
            }
        }
        else{
            return null;
        }
    }

    public RegisterResponse register(RegisterRequest registerRequest){
        UserEnt userEnt = userRepo.findByUserName(registerRequest.getUserName());
        if(userEnt!=null){
            return null;
        }
        else {
            UserEnt user = new UserEnt();
            user.setUserName(registerRequest.getUserName());
            user.setPassword(registerRequest.getPassword());
            int id = userRepo.findMaxId() + 1;
            user.setUserId(id);
            AccountEnt account = new AccountEnt();
            account.setBalance(0);
            account.setName(registerRequest.getName());
            int acNum = bankManRepo.findMaxAccountNumber() + 1;
            account.setAccountNumber(acNum);
            user.setAcNum(acNum);
            user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
            bankManRepo.save(account);
            userRepo.save(user);
            RegisterResponse response = new RegisterResponse();
            response.setUserName(user.getUserName());
            response.setAcNum(user.getAcNum());
            response.setUserId(user.getUserId())    ;
            response.setBal(account.getBalance());
            return response;
        }
    }
}
