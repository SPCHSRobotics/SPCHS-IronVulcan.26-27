package org.firstinspires.ftc.teamcode;

//Importing the libraries needed to run "Main.java"
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Modules.ServoToggle;
import org.firstinspires.ftc.teamcode.HardwareMapping.RobotHardware;    //Import Hardware
import org.firstinspires.ftc.teamcode.Tools.Debug;                      //Import Debug
import org.firstinspires.ftc.teamcode.Controls.InputControls;           //Import Controls
import org.firstinspires.ftc.teamcode.Modules.Mechanum_Drive;           //Import Driving module
import org.firstinspires.ftc.teamcode.Modules.Intake;                   //Import intake module
import org.firstinspires.ftc.teamcode.Modules.Shooter;                  //Import shooter module
import org.firstinspires.ftc.teamcode.Modules.Blocker;                  //Import blocker module


@TeleOp(name="Main", group="Linear OpMode")
public class Main extends LinearOpMode {

    private ElapsedTime runtime = new ElapsedTime();



    @Override
    public void runOpMode() {
        //Initialize our tools
        Debug fed = new Debug(telemetry); //We've named it "fed" for typing convenience, and because it's purpose is to keep things in order.

        // Wait for the game to start (driver presses PLAY)
        fed.Tag_Print("always_on", "Status: Initialized");
        RobotHardware RobotHardwareObject = new RobotHardware(hardwareMap); //Initialize Hardware as an object
        InputControls InputControlObject = new InputControls(fed);    //Load out input bindings
        //Load modules
        Mechanum_Drive DrivingObject = new Mechanum_Drive();
        Intake IntakeObject = new Intake();
        Shooter ShooterObject = new Shooter();
        ServoToggle ServoToggleObject = new ServoToggle();
        Blocker BlockerObject =  new Blocker();


        //Telemetry business
        telemetry.update();
        waitForStart();
        runtime.reset();


        // Run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            // Call our functions here
            InputControlObject.Update(
                    fed,
                    gamepad1

            );

            DrivingObject.POV_Driving(
                    fed,
                    InputControlObject.driving,
                    RobotHardwareObject.wheels
            );
            IntakeObject.Update_Intake(
                    fed,
                    RobotHardwareObject.intake,
                    InputControlObject.intakeState

            );
            ShooterObject.Update_Shooter(
                    fed,
                    RobotHardwareObject.shooter,
                    InputControlObject.shooterOn

            );

            ServoToggleObject.Update(gamepad1,
                    RobotHardwareObject.flowerDingus
            );

            BlockerObject.Update(
                    RobotHardwareObject.blockerServo,
                    InputControlObject.blockerPower
            );
        }

    }
}
