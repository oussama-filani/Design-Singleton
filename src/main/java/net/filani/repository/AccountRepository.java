package net.filani.repository;

import net.filani.model.BankAccount;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public interface AccountRepository {
    BankAccount save(BankAccount bankAccount);
    List<BankAccount> findAll();
    Optional<BankAccount> findById(Long id);
    List<BankAccount> searchAccount(Predicate<BankAccount> predicate);
    BankAccount update(BankAccount account);
    void deleteById(Long id);

}
