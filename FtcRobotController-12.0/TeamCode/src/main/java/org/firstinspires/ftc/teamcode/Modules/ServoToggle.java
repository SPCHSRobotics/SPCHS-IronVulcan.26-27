
package org.firstinspires.ftc.teamcode.Modules;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

public class ServoToggle {

    // Variables
    private boolean previousButtonState = false;
    private boolean servoPosition = false;

    // Hardware
    private Servo servo;

    // Constructor
    public ServoToggle(Servo servo) {
        this.servo = servo;
    }

    // Update function
    public void Update(Gamepad gamepad) {

        boolean currentButtonState = gamepad.a;

        // Detect a new button press
        if (currentButtonState && !previousButtonState) {

            // Toggle servo position
            servoPosition = !servoPosition;

            if (servoPosition) {
                servo.setPosition(0.5);
            } else {
                servo.setPosition(0.0);
            }
        }

        // Store previous button state
        previousButtonState = currentButtonState;
    }
}
