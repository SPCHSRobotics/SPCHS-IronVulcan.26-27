package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.HardwareMapping.RobotHardware;
import org.firstinspires.ftc.teamcode.Modules.Mechanum_Drive;
import org.firstinspires.ftc.teamcode.Controls.InputControls;
import org.firstinspires.ftc.teamcode.Tools.Debug;

@Autonomous(name="Simple Auto", group="Iterative Opmode")
public class SimpleAuto extends LinearOpMode {
    float leftX = 0;
    float leftY = 0;
    float rightX = 0;

    @Override
    public void runOpMode(){
        Debug fed = new Debug(telemetry);

        RobotHardware RobotHardwareObject = new RobotHardware(hardwareMap);
        Mechanum_Drive DrivingObject = new Mechanum_Drive();
        InputControls SimulatedInput = new InputControls(fed);
        ElapsedTime timer = new ElapsedTime();

        waitForStart();
        while (opModeIsActive()){
            //Timeline block. Must be in ascending order
            if (timer.seconds() < 1){
                leftY = 1;
            } else if (timer.seconds() < 2){
                leftY = 0;
            } else if (timer.seconds() < 3){
                leftY = -1;
            }

            //Execution block. These run multiple times a second.
            /* Bar for bar what's said in InputControls
             * //Omnidrive inputs
             * driving[0][0] = gamepad1.left_stick_x;
             * driving[0][1] = -gamepad1.left_stick_y;
             * driving[1][0] = gamepad1.right_stick_x;
             */
            SimulatedInput.driving[0][0] = leftX;
            SimulatedInput.driving[0][1] = -leftY;
            SimulatedInput.driving[1][0] = rightX;

            SimulatedInput.Update(fed, new Gamepad());
            DrivingObject.POV_Driving(
                    fed,
                    SimulatedInput.driving,
                    RobotHardwareObject.wheels
            );
        }
    }
}
