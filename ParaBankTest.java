package petProject;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class ParaBankTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = null;

		System.out.println("Please Enter a Number:\n 1 for chrome\n 2 for firefox\n 3 for EdgeDriver ");
		Scanner input = new Scanner(System.in);
		int browser;

		try {
			browser = input.nextInt();
			input.close();
		} catch (Exception e) {
			System.out.println("invalid input. please enter a number between 1-2");
			input.close();
			return;
		}

		switch (browser) {
		case 1:
			driver = new ChromeDriver();
			break;

		case 2:
			driver = new FirefoxDriver();
			break;

		case 3:
			driver = new EdgeDriver();
			break;

		default:
			System.out.println("invalid input");
		}
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");

		// click registration link
		// driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[1]/div/p[2]/a")).click();

//		// fill up registration form
//		driver.findElement(By.id("customer.firstName")).sendKeys("Meher");
//		driver.findElement(By.id("customer.lastName")).sendKeys("Afroz");
//		driver.findElement(By.id("customer.address.street")).sendKeys("Mirpur-1");
//		driver.findElement(By.id("customer.address.city")).sendKeys("Dhaka");
//		driver.findElement(By.id("customer.address.state")).sendKeys("Dhaka");
//		driver.findElement(By.id("customer.address.zipCode")).sendKeys("1216");
//		driver.findElement(By.id("customer.phoneNumber")).sendKeys("01816900477");
//		driver.findElement(By.id("customer.ssn")).sendKeys("477");
//		driver.findElement(By.id("customer.username")).sendKeys("meher afroz");
//		driver.findElement(By.id("customer.password")).sendKeys("315binu");
//		driver.findElement(By.id("repeatedPassword")).sendKeys("315binu");
//		driver.findElement(By.xpath("//*[@id=\"customerForm\"]/table/tbody/tr[13]/td[2]/input")).click();

		// login
		driver.findElement(By.name("username")).sendKeys("meher afroz");
		driver.findElement(By.name("password")).sendKeys("315binu");
		driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/form/div[3]/input")).click();

		// verify login
		String ExpectedURL = "https://parabank.parasoft.com/parabank/overview.htm";
		String CurrentURL = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedURL, CurrentURL, "URL mismatch");
		System.out.println("You are loged in");

		// verify Account Services options

		// 1. Transfer fund
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[1]/ul/li[3]/a")).click();
		driver.findElement(By.id("amount")).sendKeys("1236");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/div[2]/input")).click();
		Thread.sleep(3000);
		// verify transfer
		WebElement msg = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[2]/h1"));
		String expectedmsg = "Transfer Complete!";
		String currentmsg = msg.getText();
		Assert.assertEquals(expectedmsg, currentmsg);
		System.out.println("Transfer Completed checked by hard assertion");
		Thread.sleep(3000);

		
		
		// 2.bill pay
		// click bill pay link
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[1]/ul/li[4]/a")).click();
		// Enter payee information
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[1]/td[2]/input"))
				.sendKeys("Meher");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[2]/td[2]/input"))
				.sendKeys("mirpur1, Block D");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[3]/td[2]/input"))
				.sendKeys("Mirpur");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[4]/td[2]/input"))
				.sendKeys("Dhaka");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[5]/td[2]/input"))
				.sendKeys("1216");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[6]/td[2]/input"))
				.sendKeys("01816900477");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[8]/td[2]/input"))
				.sendKeys("12345");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[9]/td[2]/input"))
				.sendKeys("12345");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[11]/td[2]/input"))
				.sendKeys("4771");
		// click sent payment button
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[14]/td[2]/input"))
				.click();

		// verify Payment
		WebElement paymentmsg = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[2]/h1"));
		String expectedMsg = "Bill Payment Complete";
		String currentMsg = paymentmsg.getText();
		Assert.assertEquals(expectedMsg, currentMsg);
		System.out.println("bill pay Completed checked by hard assertion");
		Thread.sleep(3000);

		
		
		// 3.Update info
		// Click Update contact info link
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[1]/ul/li[6]/a")).click();
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[3]/td[2]/input"))
				.sendKeys("Mirpur-1,D Block");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[8]/td[2]/input"))
				.click();
        //verify Update info
		WebElement updatemsg = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[2]/h1"));
		String expectedText = "Profile Updated";
		String currentText = updatemsg.getText();
		Assert.assertEquals(expectedText, currentText);
		System.out.println("bill pay Completed checked by hard assertion");
		Thread.sleep(3000);

		
		
		// 4. Request Loan 
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[1]/ul/li[7]/a")).click();
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[1]/td[2]/input"))
				.sendKeys("21098");
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[2]/td[2]/input"))
		.sendKeys("1098");
		//Click Apply button
		driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[1]/form/table/tbody/tr[4]/td[2]/input"))
				.click();

		//verify request submited or not
		WebElement requestmsg = driver.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[2]/h1"));
		String expectedReqText = "Loan Request Processed";
		String currentReqText = requestmsg.getText();
		Assert.assertEquals(expectedReqText,currentReqText);
		System.out.println("Loan Request Processedchecked by hard assertion");
		Thread.sleep(3000);
		
		
		// check Services page
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/ul[1]/li[3]/a")).click();
		String ExpectedUrl = "https://parabank.parasoft.com/parabank/services.htm";
		String CurrentUrl = driver.getCurrentUrl();
		Assert.assertEquals(ExpectedUrl, CurrentUrl);
		System.out.println("Navigated to services page");
		Thread.sleep(300);

		// check Admin page
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/ul[1]/li[6]/a")).click();
		String expectedUrl = "https://parabank.parasoft.com/parabank/admin.htm";
		String currentUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl, currentUrl);
		System.out.println("Navigated to Admin page");

//		
//		// driver.manage().window().minimize();
//		// driver.close();
	}

}
