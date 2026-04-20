/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cr.ac.una.whatsappsender;

import config.DriverFactory;
import Service.WhatsAppService;
import org.openqa.selenium.WebDriver;

public class Main {

public static void main(String[] args) {
        WebDriver driver = DriverFactory.createDriver();
        WhatsAppService service = new WhatsAppService(driver);

        String phoneNumber = "507XXXXXXXX"; 
        
        // Usando Text Blocks para múltiples líneas
        String message = "aquí va el texto que quieras enviar";

        int cantidad = 1; // Ajustado a 1 para no enviarlo 100 veces seguidas (a menos que quieras hacer spam)

        service.openWhatsApp();
        service.openChat(phoneNumber);
        service.sendMessages(message, cantidad);
    }
}