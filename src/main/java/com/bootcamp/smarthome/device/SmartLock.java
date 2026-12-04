package com.bootcamp.smarthome.device;

import com.bootcamp.smarthome.exceptions.InvalidCommandException;
import lombok.extern.slf4j.Slf4j;

/**
 * A PIN-protected smart door lock.
 *
 * The lock can be locked or unlocked via a 4-digit PIN.
 * Every failed unlock attempt is treated as a security event.
 */
@Slf4j
public class SmartLock extends Device {

    private boolean isLocked;
    private final String storedPin;

    public SmartLock(String deviceId, String name, boolean isOnline, String pin) {
        super(deviceId, name, isOnline);
        this.isLocked = true;
        this.storedPin = pin;
    }

    // -------------------------------------------------------------------------
    // Device-specific behaviour
    // -------------------------------------------------------------------------

    /**
     * Validates the supplied PIN against the stored PIN.
     */
    public void validatePin(String pin) throws InvalidCommandException {
        if (pin == null)  {
            throw new InvalidCommandException("Pin is null");
        }

        if (pin.equals(storedPin)) {
            isLocked = false;
            log.info("{}, is unlocked successfully", getName());
        }
        else {
            log.error("SECURITY ALERT: PIN IS INCORRECT");
        }

    }

    public void lock() {
        isLocked = true;
        log.info("{}, locked", getName());
    }

    @Override
    public void executeCommand(String command) throws InvalidCommandException {
        if (command.startsWith("UNLOCK")) {
            String[] parts = command.split(" ");
            String pin = (parts.length > 1) ? parts[1] : null;
            validatePin(pin);
        } else if (command.equals("LOCK")) {
            lock();
        } else if (command.equals("TURN_ON")) {
            turnOn();
        } else if (command.equals("TURN_OFF")) {
            turnOff();
        } else {
            log.warn("Unknown command for SmartLock {}  : {} ", getName(), command);
        }
    }

    // -------------------------------------------------------------------------
    // Getters
    // -------------------------------------------------------------------------

    public boolean isLocked() {
        return isLocked;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | locked=%b", isLocked);
    }
}
