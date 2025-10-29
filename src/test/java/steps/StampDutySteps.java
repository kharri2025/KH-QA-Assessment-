package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.Instant;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class StampDutySteps {
        WebDriver driver = new ChromeDriver();

    //open target website to display Check motor vehicle stamp duty page
    @Given("I navigate to the stamp duty calculator page")
    public void navigateToStampDutyCalculator() {
        driver.get("https://www.service.nsw.gov.au/transaction/check-motor-vehicle-stamp-duty");

    }
    //Click the Check online button
    @When("I click on {string}")
    public void clickButton(String buttonText) {
        driver.findElement(By.linkText("Check online")).click();
    }

    //Select radio button Y or N (Is this registration for a passenger vehicle?)
    @And("I select {string} for passenger vehicle")
    public void selectPassengerVehicle(String option) {
        String suffix = "";
        if (option.equalsIgnoreCase("Yes")) {
            suffix = "Y";
        } else if (option.equalsIgnoreCase("No")) {
            suffix = "N";
        }
        String id = "passenger_" + suffix; //builds passenger_Y or passenger_N
        WebElement radio = driver.findElement(By.id(id));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);
    }
    //Enter a purchase price
    @And("I enter {string} as the purchase price")
    public void enterPurchasePrice(String price) {
        WebElement priceField = driver.findElement(By.id("purchasePrice"));
        priceField.clear();
        priceField.sendKeys(price);
    }
    //Enter the Calculate button
    @And("I click {string}")
    public void clickCalculateButton(String Calculate) {
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
       driver.findElement(By.xpath("//button[contains(text(),'" + Calculate + "')]")).click();
    }
    // duty payable amount is displayed within window
    @Then("I should see the duty payable value")
    public void verifyDutyPayable() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement modal = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("modal-open")));

     // find the duty payable value
        WebElement dutyPayable = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("(//td[contains(@class,'focus') and contains(@class,'focus right') and contains(text(),'$')])[2]")
        ));
        String value = dutyPayable.getText();
        System.out.println("The duty payable is " + value);
    }
     // locating the close button and clicking to close modal
    @And("I click the close button {string}")
    public void clickCloseButton(String Close) {
        WebElement closeButton = driver.findElement(By.xpath("(//button[contains(@class, 'btn') and contains(@class, 'btn-default') and contains(text(),'Close')])"));
        closeButton.click();

        
        driver.quit();


    }

}

