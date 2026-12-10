package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Example Pedro Auto", group = "Autos")
public class ExamplePedroAuto extends OpMode {

    private Follower follower;
    private int pathState = 0;

    // 1. Define field poses: (x inches, y inches, heading in radians)
    // Field coordinates span 0 to 144 inches
    private final startPose = new Pose(10.0, 65.0, Math.toRadians(0));
    private final scorePose = new Pose(38.0, 65.0, Math.toRadians(0));
    private final Pose parkControlPose = new Pose(35.0, 20.0, Math.toRadians(90));
    private final Pose parkPose = new Pose(12.0, 15.0, Math.toRadians(90));

    // 2. Declare paths
    private PathChain scorePath, parkPath;

    // 3. Build paths using BezierLine (straight) and BezierCurve (curved)
    private void buildPaths() {
        scorePath = follower.pathBuilder()
                .addPath(new BezierLine(startPose, scorePose))
                .setLinearHeadingInterpolation(startPose.getHeading(), scorePose.getHeading())
                .build();

        parkPath = follower.pathBuilder()
                .addPath(new BezierCurve(scorePose, parkControlPose, parkPose))
                .setLinearHeadingInterpolation(scorePose.getHeading(), parkPose.getHeading())
                .build();
    }

    @Override
    public void init() {
        // Initialize Follower from your Constants file and set starting pose
        follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(startPose);
        buildPaths();
    }

    @Override
    public void loop() {
        // Must be called every loop to update localization and motor powers
        follower.update();
        autonomousPathUpdate();

        // Optional telemetry for debugging position
        telemetry.addData("State", pathState);
        telemetry.addData("X", follower.getPose().getX());
        telemetry.addData("Y", follower.getPose().getY());
        telemetry.addData("Heading (deg)", Math.toDegrees(follower.getPose().getHeading()));
        telemetry.update();
    }

    // 4. Simple state machine to run paths sequentially
    private void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                // Start driving to the scoring position
                follower.followPath(scorePath, true); // true = hold endpoint
                pathState = 1;
                break;

            case 1:
                // Wait until the follower finishes the current path
                if (!follower.isBusy()) {
                    // Trigger your scoring mechanism (servo/lift) here
                    follower.followPath(parkPath, true);
                    pathState = 2;
                }
                break;

            case 2:
                if (!follower.isBusy()) {
                    // Routine complete
                    pathState = -1;
                }
                break;
        }
    }
}