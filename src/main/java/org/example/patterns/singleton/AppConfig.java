package org.example.patterns.singleton;

import java.util.Properties;

public class AppConfig {
    public static final AppConfig INSTANCE = new AppConfig();
    private final Properties props;

    private AppConfig() {
        props = new Properties();
        props.put("env", "production");

    }

    private static AppConfig getInstance(){
        return INSTANCE;
    }

    public String get(String key){
        return props.getProperty(key);
    }
    public void set(String Key, String value){
        props.setProperty(Key, value);
    }
}
