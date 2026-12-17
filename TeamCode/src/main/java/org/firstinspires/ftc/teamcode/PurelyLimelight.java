package org.firstinspires.ftc.teamcode;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import java.util.List;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;
@TeleOp
public class PurelyLimelight extends OpMode {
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
        //limelight.setPollRateHz(5);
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
            //telemetry.addData("BotPose",botpose.toString());
            //telemetry.addData("Yaw", botpose.getOrientation().getYaw());
            //PID();
        }
        else{
            telemetry.addData("Limelight", "No Valid Target");
        }
        telemetry.update();
    }
}