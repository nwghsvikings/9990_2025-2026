package org.firstinspires.ftc.teamcode.TeleOp;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import java.util.Timer;

@TeleOp
public class
TestDrive9990 extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        Drivetrain drivetrain = new Drivetrain();
        drivetrain.init(hardwareMap);
        drivetrain.ResetEncoder(); //set the ARM position to 0. Arm should start claw open, and down on the ground in front of robot.
        boolean CLAW_TOGGLE = false;
        boolean HIGHSPEED = true;
        boolean SPEED_TOGGLE = false;
        boolean MANUAL_ARM = false;
        boolean CLAW_START_POSITION2 = false;
        double CLAW_POS = 0;
        waitForStart(); //Do not do anything until we hit the start button, do not move on init



        while (opModeIsActive()) {
            //*****************
            //Add telemetry data to driver station screen
            //*****************
            telemetry.addData("9990 Robotics:", "On the move!!!");
            //telemetry.addData("FL Wheel:", drivetrain.topLeftDriveMotor.getCurrentPosition());
            telemetry.addData("Left Odometry:", drivetrain.bottomRightDriveMotor.getCurrentPosition());
            telemetry.addData("Right Odometry:", drivetrain.topLeftDriveMotor.getCurrentPosition());
            //telemetry.addData("RF Wheel:", drivetrain.topRightDriveMotor.getCurrentPosition());
            telemetry.addData("Back Odometry:", drivetrain.topRightDriveMotor.getCurrentPosition());
            //telemetry.addData("BL Wheel:", drivetrain.bottomLeftDriveMotor.getCurrentPosition());
            //telemetry.addData("BR Wheel:", drivetrain.bottomRightDriveMotor.getCurrentPosition());
            telemetry.addData("Claw", drivetrain.claw1.getPosition());
            telemetry.addData("Arm", drivetrain.arm.getCurrentPosition());
            telemetry.update();



            double lsy = gamepad1.left_stick_y;
            double lsx = gamepad1.left_stick_x;
            double rsx = gamepad1.right_stick_x;
            //drivetrain.intake(gamepad1, gamepad2);
            drivetrain.moveRobot(lsy, lsx, rsx);
            if(gamepad1.left_trigger > 0.1) {
                drivetrain.moveRobot(.3 * lsy, .3 * lsx, .3 * rsx);
            }

            if (!CLAW_START_POSITION2) {
                drivetrain.arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                drivetrain.arm.setTargetPosition(-300);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                drivetrain.arm.setPower(0.4);
                while (drivetrain.arm.isBusy()) {
                    drivetrain.arm.setPower(0.2);
                }

                drivetrain.arm.setPower(0);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
                CLAW_START_POSITION2 = true;
            }

            //*****************
            //CLAW - X BUTTON CONTROLS CLAW - X TOGGLES POSITION
            //*****************
            CLAW_POS = drivetrain.claw1.getPosition();
            if (gamepad1.x & !CLAW_TOGGLE & CLAW_POS != 1) { //OPEN CLAW1
                CLAW_TOGGLE = true;
                drivetrain.claw1.setPosition(1);
            }
            if (gamepad1.x & !CLAW_TOGGLE & CLAW_POS != 0) { //CLOSE CLAW1
                CLAW_TOGGLE = true;
                drivetrain.claw1.setPosition(0);
            }
            if (!gamepad1.x) {
                CLAW_TOGGLE = false;
            }



            if(gamepad1.a) {
                drivetrain.arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                drivetrain.arm.setTargetPosition(-43);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                drivetrain.arm.setPower(0.4);
                while (drivetrain.arm.isBusy()) {
                    drivetrain.arm.setPower(0.2);
                }
                drivetrain.arm.setPower(0);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

            }
            if(gamepad1.b) {
                drivetrain.arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                drivetrain.arm.setTargetPosition(-300);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                drivetrain.arm.setPower(0.4);
                while (drivetrain.arm.isBusy()) {
                    drivetrain.arm.setPower(0.2);
                }
                drivetrain.arm.setPower(0);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            }

            if (gamepad1.back) {
                MANUAL_ARM = false;
                drivetrain.ResetEncoder();
            }
            if(gamepad1.left_bumper) { //LOWER ARM LEFT BUMPER - FROM FRONT
                MANUAL_ARM = true;
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
                drivetrain.arm.setPower(.3);
            }
            else if(gamepad1.right_bumper) { //RAISE ARM RIGHT BUMPER - FROM FRONT
                MANUAL_ARM = true;
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
                drivetrain.arm.setPower(-.3);
            }
            else {
                if(MANUAL_ARM) {
                    drivetrain.arm.setPower(0);
                    drivetrain.arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
                }
            }
            if (gamepad1.dpad_up & false) {
                drivetrain.arm.setTargetPosition(-1855);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                if (drivetrain.arm.isBusy()) {
                    drivetrain.arm.setPower(1);
                }
                if (drivetrain.arm.getCurrentPosition() > -1300) {
                    drivetrain.topArm1.setPosition(0); //MOVE UPPER ARM UP AND BACKWARDS
                    drivetrain.topArm2.setPosition(1);
                }
            }
            if (gamepad1.dpad_down & false) {
                if (drivetrain.arm.getCurrentPosition() < -1400) {
                    //ROTATES FRONT INTAKE OUTSIDE ROBOT AS LONG AS VERTICAL SLIDER IS UP
                    drivetrain.bottomArm1.setPosition(1);
                    drivetrain.bottomArm2.setPosition(0);
                }
                if (drivetrain.bottomArm1.getPosition() == 1 & drivetrain.bottomArm2.getPosition() == 0) {
                    //IF FRONT INTAKE IS OUTSIDE ROBOT, WE CAN MOVE VERTICAL SLIDER DOWN
                    sleep(1300);
                    drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    drivetrain.arm.setTargetPosition(-135);
                    if (drivetrain.arm.isBusy()) {
                        drivetrain.arm.setPower(1);
                    }
                    if (drivetrain.arm.getCurrentPosition() < -1300) {
                        drivetrain.topArm1.setPosition(1); //MOVE UPPER ARM DOWN AND IN
                        drivetrain.topArm2.setPosition(0);
                    }
                }
            }

            if (gamepad1.y & false) {
                //MOVES VERTIAL SLIDER UP
                drivetrain.arm.setTargetPosition(-1855);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                if (drivetrain.arm.isBusy()) {
                    drivetrain.arm.setPower(1);
                }
                sleep(1200);
                //ROTATES FRONT ARM INSIDE ROBOT
                drivetrain.bottomArm1.setPosition(0);
                drivetrain.bottomArm2.setPosition(1);
                sleep(1200);
                //MOVES CLAW ARM DOWN READY TO PICKUP BLOCK
                drivetrain.topArm1.setPosition(1);
                drivetrain.topArm2.setPosition(0);


                drivetrain.arm.setTargetPosition(-160);
                drivetrain.arm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                if (drivetrain.arm.isBusy()) {
                    drivetrain.arm.setPower(1);
                }
            }
        }
    }
}

