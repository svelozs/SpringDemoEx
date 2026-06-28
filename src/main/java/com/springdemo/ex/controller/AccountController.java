package com.springdemo.ex.controller;

import com.springdemo.ex.dto.AccountDTO;
import com.springdemo.ex.model.Account;
import com.springdemo.ex.service.IAccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private IAccountService accountService;

    // POST /accounts : Crear cuenta
    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody AccountDTO request) {
        Account newAccount = accountService.createAccount(request);
        return new ResponseEntity<>(newAccount, HttpStatus.CREATED);
    }

    // GET /accounts : Consultar todas las cuentas
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    // GET /accounts/{id} : Consultar cuenta por ID
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    // PUT /accounts/{id}/block : Bloquear cuenta
    @PutMapping("/{id}/block")
    public ResponseEntity<Account> blockAccount(@PathVariable Long id) {
        return ResponseEntity.ok(accountService.blockAccount(id));
    }
}
