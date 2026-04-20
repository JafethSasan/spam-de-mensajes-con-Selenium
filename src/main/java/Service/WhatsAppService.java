/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WhatsAppService {

    private WebDriver driver;
    private WebDriverWait wait;

    public WhatsAppService(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void openWhatsApp() {
    driver.get("https://web.whatsapp.com");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));

    // Espera hasta que aparezca la interfaz principal (después del login)
    wait.until(driver -> {
        return driver.findElements(By.id("pane-side")).size() > 0;
    });

    System.out.println("Login completado correctamente");
    }

    public void openChat(String phoneNumber) {
        String url = "https://web.whatsapp.com/send?phone=" + phoneNumber + "&text=";
        driver.get(url);

        // Espera el campo de texto
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[@contenteditable='true']")
        ));
    }

 public void sendMessages(String message, int count) {

    // Nota: WhatsApp a veces tiene 2 divs 'contenteditable'. 
    // Si tu xpath falla alguna vez, intenta usar: By.xpath("//div[@title='Escribe un mensaje']")
    WebElement input = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[@contenteditable='true']")
            )
    );

    for (int i = 0; i < count; i++) {
        // Hacemos clic para asegurarnos de que la caja tiene el foco
        input.click();

        // Dividimos el mensaje tomando en cuenta los saltos de línea (\n o \r\n)
        String[] lineas = message.split("\\r?\\n");

        for (int j = 0; j < lineas.length; j++) {
            // Escribimos la línea actual
            input.sendKeys(lineas[j]);
            
            // Si NO es la última línea, simulamos un "Shift + Enter" para bajar de renglón
            if (j < lineas.length - 1) {
                input.sendKeys(Keys.chord(Keys.SHIFT, Keys.ENTER));
            }
        }

        // Una vez que se escribió todo el bloque, enviamos el mensaje completo con un Enter normal
        input.sendKeys(Keys.ENTER);

        // Pequeña pausa opcional por si envías múltiples mensajes (count > 1) para evitar bloqueos
        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}   
    
}