package debugdriveshowdownTest;

import debugdriveshowdown.GithubLogin;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GithubLoginTest {

    //  Both username and password too short (<4)
    @Test
    public void testBothTooShort() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("abc", "123");
        Assert.assertEquals(result, "username & password length must be > 4");
    }

    // Both username and password too long (>15)
    @Test
    public void testBothTooLong() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("averyverylongusername", "averyverylongpassword");
        Assert.assertEquals(result, "username & password length must be < 15");
    }

    // Username too short (<4)
    @Test
    public void testUsernameTooShort() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("abc", "validPass12");
        Assert.assertEquals(result, "username length must be > 4");
    }

    // Username too long (>15)
    @Test
    public void testUsernameTooLong() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("averyverylongusername", "validPass12");
        Assert.assertEquals(result, "username length must be < 15");
    }

    // Password too short (<4)
    @Test
    public void testPasswordTooShort() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("validUser", "123");
        Assert.assertEquals(result, "password length must be > 4");
    }

    //  Password too long (>15)
    @Test
    public void testPasswordTooLong() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("validUser", "averyverylongpassword");
        Assert.assertEquals(result, "password length must be < 15");
    }

    //  Valid length but invalid credentials (wrong password)
    @Test
    public void testInvalidLogin() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("klu2300032431", "wrongPass123");
        Assert.assertEquals(result, "❌ Invalid login");
    }

    //  Valid credentials
    @Test
    public void testValidLogin() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("avramkumar", "Klu@02322500");
        Assert.assertEquals(result, "✅ Logged in successfully");
    }

    //  Empty username
    @Test
    public void testEmptyUsername() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("", "Klu@02322500");
        Assert.assertEquals(result, "username length must be > 4");
    }

    //  Empty password
    @Test
    public void testEmptyPassword() throws InterruptedException {
        String result = GithubLogin.credentialsLogin("klu2300032431", "");
        Assert.assertEquals(result, "password length must be > 4");
    }
}
