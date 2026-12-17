package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.util.Range.clip;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import com.qualcomm.robotcore.hardware.CRServo;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


@Autonomous

public class Auton extends LinearOpMode {

    private DcMotor FRMotor;
    private DcMotor FLMotor;
    private DcMotor BRMotor;
    private DcMotor BLMotor;
    private DcMotor InMotor;
    private DcMotor transMotor;
    private DcMotor pOutMotor;
    private DcMotor nOutMotor;
    private CRServo deflector;


    @Override
    public void runOpMode() {

        FLMotor = hardwareMap.get(DcMotor.class, "FLMotor");
        FRMotor = hardwareMap.get(DcMotor.class, "FRMotor");
        BLMotor = hardwareMap.get(DcMotor.class, "BLMotor");
        BRMotor = hardwareMap.get(DcMotor.class, "BRMotor");
        InMotor = hardwareMap.get(DcMotor.class, "InMotor");
        transMotor = hardwareMap.get(DcMotor.class, "transfer");
        pOutMotor = hardwareMap.get(DcMotor.class, "OutMotor");
        nOutMotor = hardwareMap.get(DcMotor.class, "Nectar");
        deflector = hardwareMap.get(CRServo.class, "pollen");
        //OtisAutoDrive autoDrive = new OtisAutoDrive(this, hardwareMap, FLMotor, FRMotor, BLMotor, BRMotor);


        //autoDrive.setStartPose(0.0, 0.0, 0.0); // IS START 0, or a set position

        telemetry.addLine("Otis is ready to serve");
        telemetry.update();


        waitForStart();
        // auton put here peoples

        if (opModeIsActive()) {
            InMotor.setPower(-1.0);
            fire(0, 8);
            //autoDrive.driveToPoint(36, 6, 0, 0.5, 6.0);
            sleep(1500);
            InMotor.setPower(-1.0);
            Translate(0.8, 0, 0);
            sleep(200);
            stopMotors();
            InMotor.setPower(0);
            //Translate(0, -0.8, 0);
            sleep(1500);
            stopMotors();




        }




    }
    private void fire(int fireOrientation, double firingTime) {
        long half = (long) (0.5 * firingTime * 1000);
        if (fireOrientation == 0) {
            pOutMotor.setPower(0.8);
            sleep(half);
            transMotor.setPower(0.8);
            sleep(half);
            transMotor.setPower(0);
            pOutMotor.setPower(0);
        }
        if (fireOrientation == 1) {
            nOutMotor.setPower(1.0);
            sleep(half);
            transMotor.setPower(0.8);
            sleep(half);
            transMotor.setPower(0);
            nOutMotor.setPower(0);
        }
        if (fireOrientation == 2) {
            pOutMotor.setPower(1.0);
            nOutMotor.setPower(1.0);
            sleep(half);
            transMotor.setPower(0.8);
            sleep(half);
            transMotor.setPower(0);
            pOutMotor.setPower(0);
            nOutMotor.setPower(0);
        }
    }


    private void setDrivePower(double left, double right) {
        FLMotor.setPower(left);
        BLMotor.setPower(left);
        FRMotor.setPower(right);
        BRMotor.setPower(right);
    }

    private void Translate(double x, double y, double r)
    {
        double ForwardBack = y;
        double LeftRight = x;
        double Rotate = r;
        double SpeedMultiplier = 1.0;
        double FLP = (ForwardBack + LeftRight + Rotate) * SpeedMultiplier;
        double FRP = -(ForwardBack - LeftRight - Rotate) * SpeedMultiplier;
        double RLP = (ForwardBack - LeftRight + Rotate) * SpeedMultiplier;
        double RRP = -(ForwardBack + LeftRight - Rotate) * SpeedMultiplier;


        // Clip power to ensure it stays within -1.0 to 1.0
        FLP = clip(FLP, -1.0, 1.0);
        FRP = clip(FRP, -1.0, 1.0);
        RLP = clip(RLP, -1.0, 1.0);
        RRP = clip(RRP, -1.0, 1.0);

        // Set motor power
        FLMotor.setPower(FLP);
        FRMotor.setPower(FRP);
        BLMotor.setPower(RLP);
        BRMotor.setPower(RRP);
    }


    //public class OtisAutoDrive {
    //private LinearOpMode opMode;
    //private DcMotor frontLeft, frontRight, backLeft, backRight;
    //private SparkFunOTOS otos;

    //private static final double kP_TransRights = 0.045; // big one
    //private static final double kD_TransRights = 0.005; // lil one
    //private static final double kP_Heading = 0.025; // big one part 2
    //private static final double kD_Heading = 0.002; // lil one part 2

    //private static final double pos_Tolerance = 0.75;   // inches
    //private static final double angle_Tolerance = 1.5;  // degrees

    //public OtisAutoDrive(LinearOpMode opMode, HardwareMap hardwareMap, DcMotor fl, DcMotor fr, DcMotor bl, DcMotor br) {
    //this.opMode = opMode; // TEMPPPPPP MOTOR NAMES PLEASE
    //this.frontLeft = fl;
    //this.frontRight = fr;
    //this.backLeft = bl;
    //this.backRight = br;

    // stop tha baddie when she done
    //frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    //frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    //backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    //backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    // me when otis
    //otos = hardwareMap.get(SparkFunOTOS.class, "sensor_otos");
    //otos.setLinearUnit(DistanceUnit.INCH);
    //otos.setAngularUnit(AngleUnit.DEGREES);

    // how offset is tha shi
    //otos.setOffset(new SparkFunOTOS.Pose2D(0.0, 0.0, 0.0));
    //otos.setLinearScalar(1.0);
    //otos.setAngularScalar(1.0);

    //otos.calibrateImu();
    //otos.resetTracking();
    //}

    /**
     * Drives the robot to a field coordinate (X, Y) and heading (degrees).
     * @param targetX Target X in inches
     * @param targetY Target Y in inches
     * @param targetHeading Target angle in degrees (-180 to 180)
     * @param maxSpeed Maximum motor power (0.1 to 1.0)
     * @param timeoutSeconds Failsafe timeout so auto never gets stuck
     */
    // ill leave this here it looks important
    //public void driveToPoint(double targetX, double targetY, double targetHeading, double maxSpeed, double timeoutSeconds) {
    // simple asf, x,y, direction, its speed, its timeout
    //ElapsedTime timer = new ElapsedTime();
    //ElapsedTime loopTimer = new ElapsedTime();

    //double prevErrorX = 0;
    //double prevErrorY = 0;
    //double prevErrorH = 0;

    //while (opMode.opModeIsActive() && timer.seconds() < timeoutSeconds) {
    //double dt = loopTimer.seconds();
    //loopTimer.reset();
    //if (dt == 0) dt = 0.01; // just in case it shits itself

    // Otis gives us the position
    //SparkFunOTOS.Pose2D current = otos.getPosition();

    // Otis isn't the brightest
    //double errorX = targetX - current.x;
    //double errorY = targetY - current.y;
    //double errorH = wrapAngle(targetHeading - current.h);

    // check if Otis is actually right
    //double distanceToTarget = Math.hypot(errorX, errorY);
    //if (distanceToTarget < pos_Tolerance && Math.abs(errorH) < angle_Tolerance) {
    //break;
    //}

    // Otis  pid time woo
    //double dErrorX = (errorX - prevErrorX) / dt;
    //double dErrorY = (errorY - prevErrorY) / dt;
    //double dErrorH = (errorH - prevErrorH) / dt;

    // Otis with his field centric brain
    //double fieldDriveX = (errorX * kP_TransRights) + (dErrorX * kD_TransRights);
    //double fieldDriveY = (errorY * kP_TransRights) + (dErrorY * kD_TransRights);
    //double turn = (errorH * kP_Heading) + (dErrorH * kD_Heading);

    // Otis is moving from field to robot
    // NOTE: In SparkFun OTOS default axes: +Y is forward, +X is right, +H is counter-clockwise
    // that line seems important
    //double headingRad = Math.toRadians(current.h);
    //double robotStrafe = fieldDriveX * Math.cos(headingRad) + fieldDriveY * Math.sin(headingRad);
    //double robotForward = -fieldDriveX * Math.sin(headingRad) + fieldDriveY * Math.cos(headingRad);

    // Otis needs to make it mecanum
    // Otis is also really shit at math and this is probably so unbelievably fucked
    //double rotate = -turn;
    //double flPower = robotForward + robotStrafe + rotate;
    //double frPower = -(robotForward - robotStrafe - rotate);
    //double blPower = robotForward - robotStrafe + rotate;
    //double brPower = -(robotForward + robotStrafe - rotate);

    // Otis needs to make sure the powers make sense
    //double maxPower = Math.max(
    //Math.max(Math.abs(flPower), Math.abs(frPower)),
    //Math.max(Math.abs(blPower), Math.abs(brPower))
    //);
    //if (maxPower > maxSpeed) {
    //flPower = (flPower / maxPower) * maxSpeed;
    //frPower = (frPower / maxPower) * maxSpeed;
    //blPower = (blPower / maxPower) * maxSpeed;
    //brPower = (brPower / maxPower) * maxSpeed;
    //}

    //frontLeft.setPower(flPower);
    //frontRight.setPower(frPower);
    //backLeft.setPower(blPower);
    //backRight.setPower(brPower);

    // Otis needs to think about the future
    //prevErrorX = errorX;
    //prevErrorY = errorY;
    //prevErrorH = errorH;

    // To monitor Otis' stupidity
    //opMode.telemetry.addData("Pos (X, Y, H)", "%.1f, %.1f, %.1f", current.x, current.y, current.h);
    //opMode.telemetry.addData("Target", "%.1f, %.1f, %.1f", targetX, targetY, targetHeading);
    //opMode.telemetry.update();
    //}

    //stopMotors();
    //}

    public void stopMotors() {
        FLMotor.setPower(0);
        FRMotor.setPower(0);
        BLMotor.setPower(0);
        BRMotor.setPower(0);

    }

    //public SparkFunOTOS.Pose2D getPose() {
    //return otos.getPosition();
    //}

    //public void setStartPose(double x, double y, double heading) {
    //otos.setPosition(new SparkFunOTOS.Pose2D(x, y, heading));
    //}

    //private double wrapAngle(double angle) {
    //while (angle > 180) angle -= 360;
    //while (angle < -180) angle += 360;
    //return angle;
    //}
}