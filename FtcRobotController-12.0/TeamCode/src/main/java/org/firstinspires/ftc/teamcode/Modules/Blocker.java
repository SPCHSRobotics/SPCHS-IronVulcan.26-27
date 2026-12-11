package org.firstinspires.ftc.teamcode.Modules;

import com.qualcomm.robotcore.hardware.DcMotor;

public class Blocker {
    public void Update(DcMotor blockerMotor, float power){
        blockerMotor.setPower(power);
    }
}
