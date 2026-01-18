import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        // setup data for each test so it doesn't have to be repeated
        account = new BankAccount("John", "Doe");
    }

    @org.junit.jupiter.api.Test
    void deposit() {
        // act
        account.deposit(100);

        // assert
        assertEquals(100, account.getBalance());
    }

    @org.junit.jupiter.api.Test
    void deposit_negativeValueDoesNotChangeBalance() {
        // act
        account.deposit(-100);

        // assert
        assertEquals(0, account.getBalance());
    }

    @org.junit.jupiter.api.Test
    void withdrawal() {
        // arrange
        account.deposit(500);

        // act
        account.withdrawal(100);

        // assert
        assertEquals(400, account.getBalance());
    }

    @org.junit.jupiter.api.Test
    void withdrawal_negativeValueDoesNotChangeBalance() {
        // arrange
        account.deposit(500);

        // act
        account.withdrawal(-100);

        // assert
        assertEquals(500, account.getBalance());
    }

    @org.junit.jupiter.api.Test
    void getFirstName() {
        // assert
        assertEquals("John", account.getFirstName());
    }

    @org.junit.jupiter.api.Test
    void setFirstName() {
        // act
        account.setFirstName("Jane");

        // assert
        assertEquals("Jane", account.getFirstName());
    }

    @org.junit.jupiter.api.Test
    void getLastName() {
        // assert
        assertEquals("Doe", account.getLastName());
    }

    @org.junit.jupiter.api.Test
    void setLastName() {
        // act
        account.setLastName("Smith");

        // assert
        assertEquals("Smith", account.getLastName());
    }

    // this test asserts that the UUID field, which is not settable due to my personal choice to make it a UUID
    // and have it be auto generated in the constructor, is not null so we know it is valid.
    @org.junit.jupiter.api.Test
    void getAccountId_isInitializedInConstructor() {
        // assert
        assertNotNull(account.getAccountId());
    }

    @org.junit.jupiter.api.Test
    void getBalance() {
        // act
        account.deposit(100);

        // assert
        assertEquals(100, account.getBalance());
    }

    @org.junit.jupiter.api.Test
    void accountSummaryData() {
        // act
        String row = account.accountSummaryData();

        // assert
        assertNotNull(row);
        assertFalse(row.isBlank());
    }
}