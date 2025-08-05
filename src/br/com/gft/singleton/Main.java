package br.com.gft.singleton;

public class Main {
    public static void main(String[] args) {

        ConfigManager config1 = ConfigManager.getInstance();
        config1.setProperty("env", "production");
        config1.setProperty("debug", "false");

        ConfigManager config2 = ConfigManager.getInstance();

        System.out.println("Ambiente: " + config2.getProperty("env"));
        System.out.println("Modo Debug: " + config2.getProperty("debug"));

        System.out.println("Mesma instância? " + (config1 == config2));
    }
}
