package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.Range;

@TeleOp
public class MainTeleOp extends LinearOpMode {
    private DcMotor FLMotor;
    private DcMotor FRMotor;
    private DcMotor BLMotor;
    private DcMotor BRMotor;
    private DcMotor InMotor;
    private DcMotor OutMotor;
    private CRServo Pollen;
    private DcMotor Transfer;
    private DcMotor Nectar;


    @Override
    public void runOpMode() {
        // find the data stuff
        FLMotor = hardwareMap.get(DcMotor.class, "FLMotor"); //port0
        FRMotor = hardwareMap.get(DcMotor.class, "FRMotor"); //port1
        BLMotor = hardwareMap.get(DcMotor.class, "BLMotor"); //port2
        BRMotor = hardwareMap.get(DcMotor.class, "BRMotor"); //port3
        InMotor = hardwareMap.get(DcMotor.class, "InMotor"); //port0
        OutMotor = hardwareMap.get(DcMotor.class, "OutMotor"); //port1
        Pollen = hardwareMap.get(CRServo.class, "pollen"); //port 5
        Transfer = hardwareMap.get(DcMotor.class, "transfer");
        Nectar = hardwareMap.get(DcMotor.class, "Nectar");
        FLMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        FRMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();

        while (opModeIsActive()) {
            // setting the power and the equations for cool wheel things
            double ForwardBack = -gamepad1.left_stick_y; //-
            double Rotate = gamepad1.left_stick_x;
            double LeftRight = gamepad1.right_stick_x; //-
            double SpeedMultiplier = 0.75;

            double FLP = (ForwardBack + LeftRight + Rotate) * SpeedMultiplier;//-
            double FRP = -(ForwardBack - LeftRight - Rotate) * SpeedMultiplier;
            double RLP = (ForwardBack - LeftRight + Rotate) * SpeedMultiplier;//-
            double RRP = -(ForwardBack + LeftRight - Rotate) * SpeedMultiplier;

            // Clip power to ensure it stays within -1.0 to 1.0
            FLP = Range.clip(FLP, -1.0, 1.0);
            RLP = Range.clip(RLP, -1.0, 1.0);
            RRP = Range.clip(RRP, -1.0, 1.0);

            // Set motor power
            FLMotor.setPower(FLP);
            FRMotor.setPower(FRP);
            BLMotor.setPower(RLP);
            BRMotor.setPower(RRP);
            if (gamepad1.left_bumper) {
                InMotor.setPower(-1);
            } else if (gamepad2.dpad_down) {
                InMotor.setPower(1);
                Transfer.setPower(-1);
                OutMotor.setPower(-1);
                Nectar.setPower(1);
            } else {
                InMotor.setPower(0);
            }
            if (gamepad2.dpad_up) {
                Transfer.setPower(0.8);
            } else {
                Transfer.setPower(0);
            }

            if (gamepad2.right_bumper) {
                OutMotor.setPower(1);
                Nectar.setPower(-1);
                //} else if (gamepad2.left_bumper) {
                //   OutMotor.setPower(0);
                //Nectar.setPower(0);
            }
            else {
                OutMotor.setPower(0);
                Nectar.setPower(0);
            }

            if (gamepad2.a) {
                Pollen.setPower(1);
                OutMotor.setPower(-1);
            } else {
                Pollen.setPower(0);
            }
            if (gamepad1.b) {
                OutMotor.setPower(1);
                Nectar.setPower(1);
                InMotor.setPower(1);
                Transfer.setPower(1);
                OutMotor.setPower(1);
                Pollen.setPower(1);
            } else {
                OutMotor.setPower(0);
                Nectar.setPower(0);
                InMotor.setPower(0);
                Transfer.setPower(0);
                OutMotor.setPower(0);
                Pollen.setPower(0);
            }

        }
    }
}
