
    import io.cucumber.java.After;
    import io.cucumber.java.en.And;
    import io.cucumber.java.en.Given;
    import io.cucumber.java.en.Then;
    import io.cucumber.java.en.When;

    import org.openqa.selenium.By;

    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;

    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.firefox.FirefoxDriver;

    import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;

    import java.time.Duration;
    import java.util.Objects;

    import static org.junit.jupiter.api.Assertions.assertEquals;


    public class registrationMyStepdefs {

        private WebDriver driver;

        private void waitAndSendKeys (WebDriver driver, By locator, String text) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            Objects.requireNonNull(wait.until(ExpectedConditions.visibilityOfElementLocated(locator))).sendKeys(text);
        }
        private void waitAndClick(WebDriver driver, By locator) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(locator))).click();

        }
        private WebElement waitForVisibility(WebDriver driver, By locator) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        }

            @After
            public void teardown() {
                if (driver != null) {
                    driver.quit();
                }
            }

            @Given("I open registration page {string} in {string}")
        public void iOpenRegistrationPageIn(String Url, String browser) {

            if(browser.equals("Chrome")) {
                driver = new ChromeDriver();

            } else if (browser.equals("firefox")) {
                driver = new FirefoxDriver();
            }
            driver.get(Url);
        }
        @When("I fill in the registration form with {string}, {string}, {string}, {string}, {string}, {string}, {string}")
        public void iFillInTheRegistrationFormWith(String DateOfBirth, String FirstName, String LastName, String Email, String EmailConfirm, String Password, String ConfirmPassword) {
            waitAndSendKeys(driver, By.name("DateOfBirth"), DateOfBirth);
            waitAndSendKeys(driver, By.name("Forename"), FirstName);
            waitAndSendKeys(driver, By.name("Surname"), LastName);
            waitAndSendKeys(driver, By.id("member_emailaddress"), Email);
            waitAndSendKeys(driver, By.name("ConfirmEmailAddress"), EmailConfirm);
            waitAndSendKeys(driver, By.id("signupunlicenced_password"), Password);
            waitAndSendKeys(driver, By.name("ConfirmPassword"), ConfirmPassword);

        }
        @And("I submit the registration form")
        public void iSubmitTheRegistrationForm() {

            //Choose Roll

            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_18']"));

            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_21']"));


            //Account confirmation
            waitAndClick(driver, By.cssSelector("label[for='sign_up_25']"));
            waitAndClick(driver, By.cssSelector("label[for='sign_up_26']"));

            //COMMUNICATION PREFERENCES
            driver.findElement(By.cssSelector("label[for='sign_up_28']")).click();
            driver.findElement(By.cssSelector("label[for$='codeofethicsandconduct']")).click();
            driver.findElement(By.cssSelector ("input[type='submit']")).click();

        }
        @Then("The passwords mismatch")
        public void ThePasswordsMismatch() {


            WebElement errorMessage = waitForVisibility(driver, By.cssSelector("span[for='signupunlicenced_confirmpassword']"));
            String actualText = errorMessage.getText().trim();

            assertEquals("Password did not match", actualText);
        }
            @Then("I see the registration confirm message")
            public void iSeeTheRegistrationConfirmMessage() {
                WebElement confirmationHeader = waitForVisibility(driver, By.cssSelector("h5[class='bold']"));
                String actualText = confirmationHeader.getText().trim();
                assertEquals("Your Basketball England Membership Number is:", actualText);
        }
        @Then("I see fail message")
        public void iSeeFailMessage() {
                WebElement text = waitForVisibility(driver, By.cssSelector("span[class='warning field-validation-error']"));
                String failMessage = text.getText().trim();
                assertEquals("Last Name is required", failMessage);
            }
        @And("I complete all mandatory selections except terms and conditions")
        public void iCompleteAllMandatorySelectionsExceptTermsAndConditions() {
            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_18']"));
            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_21']"));
            waitAndClick(driver, By.cssSelector("label[for='sign_up_26']"));
            driver.findElement(By.cssSelector("label[for='sign_up_28']")).click();
            driver.findElement(By.cssSelector("label[for$='codeofethicsandconduct']")).click();
            driver.findElement(By.cssSelector ("input[type='submit']")).click();
        }

        @Then("I see terms and conditions error message")
        public void iSeeTermsAndConditionsErrorMessage() {
            WebElement conditionAndTerm = waitForVisibility(driver, By.cssSelector("span[class='warning field-validation-error']"));
            String actualText = conditionAndTerm.getText().trim();

            assertEquals("You must confirm that you have read and accepted our Terms and Conditions", actualText);

        }
    }
