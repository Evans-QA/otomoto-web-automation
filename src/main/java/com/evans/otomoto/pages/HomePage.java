package com.evans.otomoto.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

    // Selektory (Locators)
    private By acceptCookiesBtn = By.id("onetrust-accept-btn-handler");
    private By searchInput = By.id("search-input"); // Przykładowy ID - zaraz sprawdzimy realne

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void acceptCookies() {
        try {
            driver.findElement(acceptCookiesBtn).click();
        } catch (Exception e) {
            System.out.println("Cookies pop-up not found.");
        }
    }

    public void searchForCar(String brand, String model) {
        // Tu dodamy logikę wybierania z dropdownów (BMW, M3)
        // Rekruter wspomniał o checkboxach - tu je klikniemy
    }
}