package br.com.gft.singleton;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {

    private static ConfigManager instance;

    private Map<String, String> config = new HashMap<>();

    private ConfigManager() {}

    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public void setProperty(String key, String value) {
        config.put(key, value);
    }

    public String getProperty(String key) {
        return config.get(key);
    }
}
