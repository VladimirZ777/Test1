package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main() {
        System.setProperty("webdriver.chrome.driver", "C:\\DriverChrome\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("https://turbopeso.mx/");







        }
    }

