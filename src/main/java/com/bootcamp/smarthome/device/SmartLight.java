package com.bootcamp.smarthome.device;

import com.bootcamp.smarthome.exceptions.InvalidValueException;
import lombok.extern.slf4j.Slf4j;

/**
 * A dimmable smart light bulb.
 *
 * Supports brightness control in the range [0, 100] where
 * 0 = fully off (dimmed) and 100 = fully bright.
 */
@Slf4j
public class SmartLight extends Device {

    /** Brightness level. Valid range: 0–100 inclusive. */
    private int brightness;

    public SmartLight(String deviceId, String name, boolean isOnline) {
        super(deviceId, name, isOnline);
        this.brightness = 50;
    }

    // -------------------------------------------------------------------------
    // Device-specific behaviour
    // -------------------------------------------------------------------------

    /**
     * Sets the brightness of this light.
     *
     * Valid range: 0–100 inclusive.
     */
    public void setBrightness(int level) throws InvalidValueException {
        if(level < 0 || level > 100) {
            throw new InvalidValueException("Level ", level, "is not allowed!");
        }
        this.brightness = level;
        log.info(" {} brightness set to {}%", getName(), level);
    }

    @Override
    public void executeCommand(String command) throws InvalidValueException {
        if (command.startsWith("SET_BRIGHTNESS")) {
            String[] parts = command.split(" ");
            int level = (parts.length > 1) ? Integer.parseInt(parts[1]) : 50;
            setBrightness(level);
        } else if (command.equals("TURN_ON")) {
            turnOn();
        } else if (command.equals("TURN_OFF")) {
            turnOff();
        } else {
            log.warn("Unknown command for SmartLight {} : {} ", getName(), command);
        }
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public int getBrightness() {
        return brightness;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | brightness=%3d%%", brightness);
    }
}
