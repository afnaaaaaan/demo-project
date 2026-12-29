package com.bankmange.bankManagement.controller;

import com.bankmange.bankManagement.Repository.UserRepo;
import com.bankmange.bankManagement.dto.*;
import com.bankmange.bankManagement.entity.AccountEnt;
import com.bankmange.bankManagement.entity.UserEnt;
import com.bankmange.bankManagement.service.BankManService;
import com.bankmange.bankManagement.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/bank")
public class AccountController {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private BankManService bankManService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/account/login")
    public ResponseEntity<?> logIn(@RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUserName(),
                        loginRequest.getPassword()
                )
        );
        String token = jwtService.generateToken(authentication);

        return ResponseEntity.ok(token);
    }

    @PostMapping("/account/registration")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest){
        RegisterResponse response = bankManService.register(registerRequest);
        if(response == null){
            return ResponseEntity.notFound().build();
        }
        else{
            return ResponseEntity.ok(response);
        }
    }

    @GetMapping("/account/{id}")
    public ResponseEntity<AccountEnt> getAccount(@PathVariable int id){
        AccountEnt accountEnt =  bankManService.getAccount(id);
        if(accountEnt != null){
            return ResponseEntity.ok(accountEnt);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/accounts")
    public List<AccountEnt> getAccount1(){
        return bankManService.getAll();
    }

    @PostMapping("/post")
    public AccountEnt createUser(@RequestBody AccountEnt accountEnt){
        return bankManService.saveAccount(accountEnt);
    }

    @PutMapping("/account/{id}")
    public ResponseEntity<AccountEnt> updateAcc(@PathVariable int id, @RequestBody AccountEnt actEnt){
        AccountEnt accountEnt = bankManService.getAccount(id);
        if(accountEnt == null) {
            return ResponseEntity.notFound().build();
        }
        accountEnt.setName(actEnt.getName());
        accountEnt.setBalance(actEnt.getBalance());
        AccountEnt update = bankManService.updateAcc(accountEnt);
        return ResponseEntity.ok(update);
    }
    @PatchMapping("/account/{id}/deposit")
    public ResponseEntity<AccountEnt> deposit(@PathVariable int id, @Valid @RequestBody Deposit reqDep){
        AccountEnt accountEnt = bankManService.getAccount(id);
        if(accountEnt == null) {
            return ResponseEntity.notFound().build();
        }
        accountEnt.setBalance(accountEnt.getBalance() + reqDep.getAmount());
        AccountEnt update = bankManService.updateAcc(accountEnt);
        return ResponseEntity.ok(update);
    }
    @PatchMapping("/account/{id}/withdraw")
    public ResponseEntity<?> withdraw(@PathVariable int id, @Valid @RequestBody Withdraw reqWith){
        AccountEnt accountEnt = bankManService.getAccount(id);
        if(accountEnt == null) {
            return ResponseEntity.notFound().build();
        }
        if(accountEnt.getBalance() < reqWith.getAmount()){
            return ResponseEntity.badRequest().body("Insufficient balance");
        }
        accountEnt.setBalance(accountEnt.getBalance() - reqWith.getAmount());
        AccountEnt update = bankManService.updateAcc(accountEnt);
        return ResponseEntity.ok(update);
    }
    @PatchMapping("/account/{id}/transfer")
    public ResponseEntity<?> transfer(@PathVariable int id, @Valid @RequestBody Transfer trans){
        AccountEnt accountEnt = bankManService.getAccount(id);
        if(accountEnt == null) {
            return ResponseEntity.notFound().build();
        }
        AccountEnt transfer = bankManService.getAccount(trans.getAcNum());
        if(transfer == null) {
            return ResponseEntity.notFound().build();
        }
        if(accountEnt.getBalance()<trans.getAmount()){
            return ResponseEntity.badRequest().body("Insufficient funds");
        }
        accountEnt.setBalance(accountEnt.getBalance() - trans.getAmount());
        transfer.setBalance(transfer.getBalance() + trans.getAmount());
        AccountEnt update1 = bankManService.updateAcc(accountEnt);
        AccountEnt update2 = bankManService.updateAcc(transfer);
        return ResponseEntity.ok(List.of(update1, update2));
    }


    @DeleteMapping("/account/{accountNumber}")
    public void delAcc(@PathVariable int accountNumber){
        bankManService.delAcc(accountNumber);
    }

}