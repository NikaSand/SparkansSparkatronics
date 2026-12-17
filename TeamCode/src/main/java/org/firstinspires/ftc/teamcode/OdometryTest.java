package org.firstinspires.ftc.teamcode;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.Range;

@TeleOp
public class OdometryTest extends LinearOpMode {
    private DcMotor FLMotor;
    private DcMotor FRMotor;
    private DcMotor BLMotor;
    private DcMotor BRMotor;
    //private DcMotor upIntake;
    //private CRServo Shooter;
    private SparkFunOTOS otos;

    IMU imu;

    @Override
    public void runOpMode() {
        // find the data stuff
        FLMotor = hardwareMap.get(DcMotor.class, "FLMotor"); //port0
        FRMotor = hardwareMap.get(DcMotor.class, "FRMotor"); //port1
        BLMotor = hardwareMap.get(DcMotor.class, "BLMotor"); //port2
        BRMotor = hardwareMap.get(DcMotor.class, "BRMotor"); //port3
        //    upIntake = hardwareMap.get(DcMotor.class, "InMotor");
        //  Shooter = hardwareMap.get(CRServo.class, "pollen");
        imu = hardwareMap.get(IMU.class, "imu");
        IMU.Parameters myIMUparameters;

        //FLMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        //FRMotor.setDirection(DcMotorSimple.Direction.REVERSE);


        imu.initialize(
                new IMU.Parameters(
                        new RevHubOrientationOnRobot(
                                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                                RevHubOrientationOnRobot.UsbFacingDirection.DOWN
                        )
                )
        );

        imu.resetYaw();

        //Odometer stuff
        otos = hardwareMap.get(SparkFunOTOS.class, "otos");
        otos.setLinearUnit(DistanceUnit.INCH);
        otos.setAngularUnit(AngleUnit.DEGREES);
        otos.calibrateImu();
        otos.resetTracking();

        waitForStart();

        while (opModeIsActive()) {

            if (gamepad1.options) {
                imu.resetYaw();
            }
            //if (gamepad2.right_trigger_pressed) {
            //    upIntake.setPower(100);
            //}
            //float triggerPressure = gamepad2.left_trigger;
            //if (triggerPressure > 0.1) {
            //    Shooter.setPower(1);
            //} else {
            //    Shooter.setPower(0);
            //    }

            // setting the power and the equations for cool wheel things
            double ForwardBack = gamepad1.left_stick_y; //-
            double Rotate = -gamepad1.left_stick_x;
            double LeftRight = gamepad1.right_stick_x; //-
            double SpeedMultiplier = 1.0;

            double FLP = (ForwardBack + LeftRight + Rotate) * SpeedMultiplier;
            double FRP = -(ForwardBack - LeftRight - Rotate) * SpeedMultiplier;
            double RLP = (ForwardBack - LeftRight + Rotate) * SpeedMultiplier;
            double RRP = -(ForwardBack + LeftRight - Rotate) * SpeedMultiplier;

            // Clip power to ensure it stays within -1.0 to 1.0
            FLP = Range.clip(FLP, -1.0, 1.0);
            FRP = Range.clip(FRP, -1.0, 1.0);
            RLP = Range.clip(RLP, -1.0, 1.0);
            RRP = Range.clip(RRP, -1.0, 1.0);

            // Set motor power
            FLMotor.setPower(FLP);
            FRMotor.setPower(FRP);
            BLMotor.setPower(RLP);
            BRMotor.setPower(RRP);

            SparkFunOTOS.Pose2D pos = otos.getPosition();

            double ypos1 = pos.y;
            telemetry.addData("OTOS X", pos.x);
            double ypos = Math.round(ypos1);
            double xpos = Math.round(pos.x);
            double rotpos = Math.round(pos.h);
            telemetry.addData("OTOS Y", pos.y);
            telemetry.addData("OTOS Heading", pos.h);
            boolean startypos = false;
            boolean startxpos = false;
            boolean startrotpos = true;

            if (gamepad1.dpad_up) {
                //if (startypos == true) {
                if (ypos > 0.5){
                    FRMotor.setPower(0.5);
                    FLMotor.setPower(-0.5);
                    BRMotor.setPower(0.5);
                    BLMotor.setPower(-0.5);
                    //startxpos = false;
                    //startrotpos = false;
                } else if (ypos < -0.5) {
                    FRMotor.setPower(-0.5);
                    FLMotor.setPower(0.5);
                    BRMotor.setPower(-0.5);
                    BLMotor.setPower(0.5);
                    //startxpos = false;
                    //startrotpos = false;
                } else {
                    //startxpos = true;
                    //startrotpos = true;
                }
                //        }
                //if (startrotpos == true) {
                if (rotpos > 1){
                    FRMotor.setPower(-0.5);
                    FLMotor.setPower(-0.5);
                    BRMotor.setPower(-0.5);
                    BLMotor.setPower(-0.5);
                    //startxpos = false;
                    //startypos = false;
                } else if (rotpos < -1) {
                    FRMotor.setPower(0.5);
                    FLMotor.setPower(0.5);
                    BRMotor.setPower(0.5);
                    BLMotor.setPower(0.5);
                    //startxpos = false;
                    //startypos = false;
                } else {
                    //startxpos = true;
                    //startypos = true;
                }
                //}
                //if (startxpos == true) {
                if (xpos > 0.5){
                    FRMotor.setPower(-0.5);
                    FLMotor.setPower(0.5);
                    BRMotor.setPower(-0.5);
                    BLMotor.setPower(-0.5);
                    //startrotpos = false;
                    //startypos = false;
                } else if (xpos < -0.5) {
                    FRMotor.setPower(0.5);
                    FLMotor.setPower(-0.5);
                    BRMotor.setPower(0.5);
                    BLMotor.setPower(0.5);
                    //startrotpos = false;
                    //startypos = false;
                } else {
                    //startrotpos = true;
                    //startypos = true;
                }
//                }
            }
            telemetry.update();
        }
    }
}
