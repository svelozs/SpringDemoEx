package com.springdemo.ex.service;

import com.springdemo.ex.dto.AccountDTO;
import com.springdemo.ex.model.Account;
import java.util.List;

public interface IAccountService {
    Account createAccount(AccountDTO request);
    List<Account> getAllAccounts();
    Account getAccountById(Long id);
    Account blockAccount(Long id);
}
