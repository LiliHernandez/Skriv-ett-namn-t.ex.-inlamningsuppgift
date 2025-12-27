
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

    import static org.junit.jupiter.api.Assertions.assertEquals;


    public class registrationMyStepdefs {

        private WebDriver driver;

        //3 St olika wait.
        private void waitAndSendKeys(WebDriver driver, By locator, String text) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
        }
        private void waitAndClick(WebDriver driver, By locator) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        }
        private WebElement waitForVisibility(WebDriver driver, By locator) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        }
        //Stänger ner browser i slutet
            @After
            public void teardown() {
                if (driver != null) {
                    driver.quit();
                }
            }
        //Öppnar alt browser
            @Given("I open registration page {string} in {string}")
        public void iOpenRegistrationPageIn(String url, String browser) {
                String b = browser.trim().toLowerCase();

                if(b.equals("chrome")) {
                driver = new ChromeDriver();

            } else if (b.equals("firefox")) {
                driver = new FirefoxDriver();
            } else {
                    throw new IllegalArgumentException("Unsupported browser: " + browser);
                }
            driver.get(url);
        }
            //Fylla in info i vald element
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
            //Hittar element och klickar
        @And("I submit the registration form")
        public void iSubmitTheRegistrationForm() {
            //Hittar element, väntar och klickar i.
            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_18']"));
            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_21']"));
            //Account confirmation
            waitAndClick(driver, By.cssSelector("label[for='sign_up_25']"));
            waitAndClick(driver, By.cssSelector("label[for='sign_up_26']"));
            //Klickar på COMMUNICATION PREFERENCES elementer
            waitAndClick(driver, By.cssSelector("label[for='sign_up_28']"));
            waitAndClick(driver, By.cssSelector("label[for$='codeofethicsandconduct']"));
            waitAndClick(driver,By.cssSelector ("input[type='submit']"));

        }
        @Then("The passwords mismatch")
        public void ThePasswordsMismatch() {
            //Hämtar element som man vill jämföra texten med.
            WebElement errorMessage = waitForVisibility(driver, By.cssSelector("span[for='signupunlicenced_confirmpassword']"));
            String actualText = errorMessage.getText().trim();
            assertEquals("Password did not match", actualText);
        }
            //Hämtar elemebt och jämför om texten stämmer
            @Then("I see the registration confirm message")
            public void iSeeTheRegistrationConfirmMessage() {
                WebElement confirmationHeader = waitForVisibility(driver, By.cssSelector("h5[class='bold']"));
                String actualText = confirmationHeader.getText().trim();
                assertEquals("Your Basketball England Membership Number is:", actualText);
        }
            //Hämtar element och jämför text.
        @Then("I see fail message")
        public void iSeeFailMessage() {
                WebElement text = waitForVisibility(driver, By.cssSelector("span[for='member_lastname']"));
                String failMessage = text.getText().trim();
                assertEquals("Last Name is required", failMessage);
            }

            //Hämtar Elemebt med css selector och klickar på vald element.
        @And("I complete all mandatory selections except terms and conditions")
        public void iCompleteAllMandatorySelectionsExceptTermsAndConditions() {
            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_18']"));
            waitAndClick(driver, By.cssSelector("label[for='signup_basketballrole_21']"));
            waitAndClick(driver, By.cssSelector("label[for='sign_up_26']"));
            waitAndClick(driver, By.cssSelector("label[for='sign_up_28']"));
            waitAndClick(driver, By.cssSelector("label[for$='codeofethicsandconduct']"));
            waitAndClick(driver, By.cssSelector ("input[type='submit']"));
        }
            //Hämtar och jämför elementens text
        @Then("I see terms and conditions error message")
        public void iSeeTermsAndConditionsErrorMessage() {
            WebElement conditionAndTerm = waitForVisibility(driver, By.cssSelector("span[class='warning field-validation-error']"));
            String actualText = conditionAndTerm.getText().trim();

            assertEquals("You must confirm that you have read and accepted our Terms and Conditions", actualText);

        }
    }
