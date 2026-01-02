package net.filani.repository;

import net.filani.model.AccountStatus;
import net.filani.model.AccountType;
import net.filani.model.BankAccount;
import net.filani.model.BankDirector;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class AccountRepositoryImpl implements AccountRepository {
    private final static AccountRepositoryImpl accountRepository;

    static {
        System.out.println("Singleton instantiation");
        accountRepository = new AccountRepositoryImpl();
    }

    private AccountRepositoryImpl(){}
    private Map<Long, BankAccount> bankAccountMap = new HashMap<>();
    private long accountsCount=0;
    @Override
    public synchronized BankAccount save(BankAccount bankAccount) {
        Long accountId;
        accountId=++accountsCount;
        bankAccount.setAccountId(accountId);
        bankAccountMap.put(accountId,bankAccount);
        return bankAccount;
        }


    @Override
    public List<BankAccount> findAll() {

        return bankAccountMap.values().stream().toList();
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        BankAccount account = bankAccountMap.get(id);
        if (account==null)
            return Optional.empty();
        else
            return Optional.of(account);
    }

    @Override
    public List<BankAccount> searchAccount(Predicate<BankAccount> predicate) {

        return bankAccountMap.values().stream().filter(predicate).collect(Collectors.toList());
    }

    @Override
    public BankAccount update(BankAccount account) {
        bankAccountMap.put(account.getAccountId(),account);
        return account;
    }

    @Override
    public void deleteById(Long id) {
        bankAccountMap.remove(id);

    }
    public void populateData(){
        for (int i = 0; i < 10; i++) {
           BankAccount account = BankDirector.accountBuilder()
                   .balance(10000+Math.random()*90000)
                   .type(Math.random()>0.5? AccountType.SAVING_ACCOUNT:AccountType.CURRENT_ACCOUNT)
                   .status(Math.random()>0.5? AccountStatus.CREATED:AccountStatus.ACTIVATED)
                   .currency(Math.random()>0.5?"MAD":"USD")
                   .build();
           save(account);

        }
        System.out.println("**************");
        System.out.println(Thread.currentThread().getName());
        System.out.println("Account Count = "+ accountsCount);
        System.out.println("Size:"+bankAccountMap.values().size());
        System.out.println("**************");

    }

    public synchronized static AccountRepositoryImpl getInstance(){
//        if (accountRepository==null){
//            System.out.println("Singleton instantiation");
//            accountRepository=new AccountRepositoryImpl();
//            accountRepository.populateData();
//        }
        return accountRepository;
    }
}
