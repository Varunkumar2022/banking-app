package net.java.banking.service.impl;
import net.java.banking.dto.AccountDto;
import net.java.banking.entity.Account;
import net.java.banking.mapper.AccountMapper;
import net.java.banking.repository.AccountRepository;
import net.java.banking.service.AccountService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository repo;
    public AccountServiceImpl(AccountRepository repo) {
        this.repo = repo;
    }
    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account saved = repo.save(account);
        return AccountMapper.mapToAccountDto(saved);
    }
    @Override
    public AccountDto getAccountById(Long id) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        return AccountMapper.mapToAccountDto(acc);
    }
    @Override
    public AccountDto deposit(Long id, Double amount) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        double total = (acc.getBalance() == null ? 0.0 : acc.getBalance()) + (amount == null ? 0.0 : amount);
        acc.setBalance(total);
        Account saved = repo.save(acc);
        return AccountMapper.mapToAccountDto(saved);
    }
    @Override
    public AccountDto withdraw(Long id, Double amount) {
        Account acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account does not exist"));
        double current = (acc.getBalance() == null ? 0.0 : acc.getBalance());
        if (amount == null) amount = 0.0;
        if (current < amount) {
            throw new RuntimeException("Insufficient amount");
        }
        acc.setBalance(current - amount);
        Account saved = repo.save(acc);
        return AccountMapper.mapToAccountDto(saved);
    }
    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = repo.findAll();
        return accounts.stream()
                .map(AccountMapper::mapToAccountDto)
                .collect(Collectors.toList());
    }
    @Override
    public void deleteAccount(Long id) {
        repo.findById(id).orElseThrow(() -> new RuntimeException("Account does not exist"));
        repo.deleteById(id);
    }
}
