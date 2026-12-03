package org.firstinspires.ftc.teamcode.Modules;

import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.teamcode.Tools.Debug;

public class Intake {

    public void Update_Intake(Debug fed, DcMotor Intake, int intakeState) {
        Intake.setPower(intakeState);
    }
}