import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheckingAccountTest {

    private CheckingAccount account;

    @BeforeEach
    void setUp() {
        // setup data for each test so it doesn't have to be repeated
        account = new CheckingAccount("John", "Doe", 0.05);
    }

    @Test
    void checkingAccountWithdrawal_supportsOverdraft_chargesFeeAccordingly() {
        // arrange
        account.deposit(50);

        // act
        account.withdrawal(100);

        // assert
        assertEquals(-80, account.getBalance());
    }

    @Test
    void Withdrawal() {
        // arrange
        account.deposit(50);

        // act
        account.withdrawal(20);

        // assert
        assertEquals(30, account.getBalance());
    }

    @Test
    void getInterestRate() {
        // assert
        assertEquals(0.05, account.getInterestRate());
    }

    @Test
    void setInterestRate() {
        // arrange
        account.setInterestRate(0.10);

        // assert
        assertEquals(0.10, account.getInterestRate());
    }
}