package org.firstinspires.ftc.teamcode.Modules;

import com.qualcomm.robotcore.hardware.CRServo;

public class Blocker {
    public void Update(CRServo blockerServo, float power){
        blockerServo.setPower(power);
    }
}
