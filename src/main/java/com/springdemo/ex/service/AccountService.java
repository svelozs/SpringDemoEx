package com.springdemo.ex.service;

import com.springdemo.ex.dto.AccountDTO;
import com.springdemo.ex.exception.NotFoundException;
import com.springdemo.ex.model.Account;
import com.springdemo.ex.model.AccountStatus;
import com.springdemo.ex.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService implements IAccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Account createAccount(AccountDTO request) {
        Account account = new Account();
        account.setAccountNumber(request.getAccountNumber());
        account.setCustomerName(request.getCustomerName());
        account.setBalance(request.getBalance());
        account.setStatus(AccountStatus.ACTIVE);

        return accountRepository.save(account);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Cuenta con ID " + id + " no encontrada"));
    }

    @Override
    public Account blockAccount(Long id) {
        Account account = this.getAccountById(id);
        account.setStatus(AccountStatus.BLOCKED);
        return accountRepository.save(account);
    }
}
