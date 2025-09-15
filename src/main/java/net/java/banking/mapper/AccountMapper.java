package net.java.banking.mapper;
import net.java.banking.dto.AccountDto;
import net.java.banking.entity.Account;
public class AccountMapper {
    public static Account mapToAccount(AccountDto dto) {
        if (dto == null) return null;
        Account acc = new Account();
        acc.setId(dto.getId());
        acc.setAccountHolderName(dto.getAccountHolderName());
        acc.setBalance(dto.getBalance());
        return acc;
    }
    public static AccountDto mapToAccountDto(Account acc) {
        if (acc == null) return null;
        return new AccountDto(acc.getId(), acc.getAccountHolderName(), acc.getBalance());
    }
}
