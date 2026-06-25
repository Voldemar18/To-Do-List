package ru.student.testing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.student.testing.dto.AccountResponseDTO;
import ru.student.testing.model.Account;
import ru.student.testing.repository.AccountRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    @Transactional
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Transactional(readOnly = true)
    public AccountResponseDTO getAccountWithTasks(Long id) {
        Account account = accountRepository.findByIdWithTasks(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

        return new AccountResponseDTO(
                account.getId(),
                account.getName(),
                account.getSurname(),
                account.getAge(),
                account.getTasks()
        );
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Transactional
    public Account updateAccount(Long id, Account accountDetails) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

        account.setName(accountDetails.getName());
        account.setSurname(accountDetails.getSurname());
        account.setAge(accountDetails.getAge());

        return accountRepository.save(account);
    }

    @Transactional
    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account not found with id: " + id);
        }
        accountRepository.deleteById(id);
    }
}