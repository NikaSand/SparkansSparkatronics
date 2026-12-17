package org.firstinspires.ftc.teamcode;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
/*public class MainTeleOp extends LinearOpMode {
    private DcMotor FLMotor;
    private DcMotor FRMotor;
    private DcMotor BLMotor;
    private DcMotor BRMotor;
    @Override
    public void runOpMode() {
        // find the data stuff
        FLMotor = hardwareMap.get(DcMotor.class, "FLMotor"); //port0
        FRMotor = hardwareMap.get(DcMotor.class, "FRMotor"); //port1
        BLMotor = hardwareMap.get(DcMotor.class, "BLMotor"); //port2
        BRMotor = hardwareMap.get(DcMotor.class, "BRMotor"); //port3
        FLMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        FRMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {
            // setting the power and the equations for cool wheel things
            double ForwardBack = -gamepad1.left_stick_y; //-
            double Rotate = -gamepad1.left_stick_x;
            double LeftRight = gamepad1.right_stick_x; //-
            double SpeedMultiplier = 1.0;
            double FLP = -(ForwardBack + LeftRight + Rotate) * SpeedMultiplier;
            double FRP = (ForwardBack - LeftRight - Rotate) * SpeedMultiplier;
            double RLP = -(ForwardBack - LeftRight + Rotate) * SpeedMultiplier;
            double RRP = (ForwardBack + LeftRight - Rotate) * SpeedMultiplier;
            // Clip power to ensure it stays within -1.0 to 1.0
            FLP = Range.clip(FLP, -1.0, 1.0);
            RLP = Range.clip(RLP, -1.0, 1.0);
            RRP = Range.clip(RRP, -1.0, 1.0);
            // Set motor power
            FLMotor.setPower(FLP);
            FRMotor.setPower(FRP);
            BLMotor.setPower(RLP);
            BRMotor.setPower(RRP);
        }
    }
}*/
public class LimelightTest extends OpMode {
    double Kp = 0.02; //Adjustable number, Increase if turning too slow, Decrease if overshooting the tag
    double Ki = 0.0; //Adjustable number, Only adjust if problems persist
    double Kd = 0.01; //Adjustable number, Increase if oscillates
    double intergral = 0;
    double lastError = 0;
    long lasttime = 0;
    double maxspeed = 0.5;
    LLResult result;
    private Limelight3A limelight;
    private IMU imu;
    @Override
    public void init() {
        limelight = hardwareMap.get(Limelight3A.class,"limelight"); //"Limelight" is the name
        limelight.pipelineSwitch(0); // Number is april tag
        limelight.setPollRateHz(5);
        imu = hardwareMap.get(IMU.class,"imu");
        RevHubOrientationOnRobot revHubOrientationOnRobot = new RevHubOrientationOnRobot(com.qualcomm.hardware.rev.RevHubOrientationOnRobot.LogoFacingDirection.UP,
                com.qualcomm.hardware.rev.RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(revHubOrientationOnRobot));
    }
    @Override
    public void start() {
        limelight.start();
    }
    @Override
    public void loop() {
        YawPitchRollAngles orientation = imu.getRobotYawPitchRollAngles();
        limelight.updateRobotOrientation(orientation.getYaw());
        result = limelight.getLatestResult();
        if (result != null && result.isValid()){
            Pose3D botpose = result.getBotpose_MT2();
            telemetry.addData("Tx",result.getTx());
            telemetry.addData("Ty",result.getTy());
            telemetry.addData("Area",result.getTa());
            telemetry.addData("BotPose",botpose.toString());
            telemetry.addData("Yaw", botpose.getOrientation().getYaw());
            //PID();
        }
        else{
            telemetry.addData("Limelight", "No Valid Target");
        }
        telemetry.update();

    }/*
    @Override
    public void stop(){
    }
    public void PID(){
        List<LLResultTypes.FiducialResult> tags = result.getFiducialResults();
        if (!tags.isEmpty()){
            double error = tags.get(0).getTargetXDegrees();
            long time = System.nanoTime();
            double dt = (time - lasttime) / 1e9;
            if (lasttime != 0 && dt >0){
                intergral += error + dt;
                double dev = (error -lastError) / dt;
                double output = Kp * error
                        + Ki * intergral
                        + Kd * dev;
                output = Math.max(-maxspeed,Math.min(maxspeed,output));
                telemetry.addData("PID error",error);
                telemetry.addData("PID output",output);
//                if (Math.abs(error) < 1){
//                    turretMotor.setPower(0);
//                } else{
//                    turretMotor.setPower(output);
//                }
            }
            lastError = error;
            lasttime = time;
        }

    }*/
}