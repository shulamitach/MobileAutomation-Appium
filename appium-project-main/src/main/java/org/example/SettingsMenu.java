package org.example;

public enum SettingsMenu {
    SYSTEM("System"),
    USERS("Users"),
    LANGUAGES("Languages"),
    DISPLAY("Display");

    private final String value;
    SettingsMenu(String value) { this.value = value; }
    public String getValue() { return value; }
}
