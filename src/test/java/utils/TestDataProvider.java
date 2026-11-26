package utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "validLoginData")
    public static Object[][] getValidLoginData() {
        return new Object[][] {
                { "user@example.com", "Password@123" },
                { "john.doe@example.com", "SecurePass@456" },
                { "test.user@company.com", "TestPass@789" },
                { "standard_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "invalidEmailData")
    public static Object[][] getInvalidEmailData() {
        return new Object[][] {
                { "invalidemail", "Password@123" }, // invalid email
                { "user@", "Password@123" },
                { "user@domain", "Password@123" },
                { "user domain@example.com", "Password@123" }
        };
    }

    @DataProvider(name = "emptyFieldData")
    public static Object[][] getEmptyFieldData() {
        return new Object[][] {
                { "", "Password@123" },           // Empty email
                { "user@example.com", "" },      // Empty password
                { "", "" }                        // Both empty
        };
    }

    @DataProvider(name = "wrongPasswordData")
    public static Object[][] getWrongPasswordData() {
        return new Object[][] {
                { "user@example.com", "WrongPass@123" },
                { "user@example.com", "InvalidPassword" },
                { "user@example.com", "123456" }
        };
    }
}