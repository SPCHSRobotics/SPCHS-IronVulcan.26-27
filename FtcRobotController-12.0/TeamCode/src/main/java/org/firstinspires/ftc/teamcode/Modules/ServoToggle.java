
package org.firstinspires.ftc.teamcode.Modules;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

public class ServoToggle {

    // Variables
    private boolean previousButtonState = false;
    private boolean servoPosition = false;

    // Hardware
    private Servo flowerServo;

    // Constructor


    // Update function
    public void Update(Gamepad gamepad, Servo flowerServo) {

        boolean currentButtonState = gamepad.a;


        // The default library also comes with gamepad.aWasPressed() which does all of
        // the bellow logic for free.
        // Detect a new button press
        if (currentButtonState && !previousButtonState) {

            // Toggle servo position
            servoPosition = !servoPosition;

            if (servoPosition) {
                flowerServo.setPosition(0.5);
            } else {
                flowerServo.setPosition(0.0);
            }
        }

        // Store previous button state
        previousButtonState = currentButtonState;
    }
}
