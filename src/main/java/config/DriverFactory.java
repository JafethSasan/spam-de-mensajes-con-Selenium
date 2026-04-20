/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver createDriver() {

        ChromeOptions options = new ChromeOptions();

        // Mantiene la sesión (evita escanear QR siempre)
        options.addArguments("user-data-dir=C:\\selenium\\perfil");

        // Opcional: desactivar notificaciones
        options.addArguments("--disable-notifications");

        return new ChromeDriver(options);
    }

}