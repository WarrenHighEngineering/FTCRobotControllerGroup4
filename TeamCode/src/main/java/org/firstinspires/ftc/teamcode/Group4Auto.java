package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@Config
@TeleOp(name = "Group 4 Auto", group = "Robot")
public class Group4Auto extends LinearOpMode
{

    public static double DRIVE_SPEED = 0.45;
    public static double TURN_SPEED = 0.4;


    public static double LEG_1_FORWARD_INCHES = 60.0;
    public static double TURN_TO_GOAL_DEGREES = -90.0;
    public static double LEG_2_TO_GOAL_INCHES = 60.0;

    public static double ROBOT_TRACK_WIDTH_INCHES = 14.0;
    public static int SCORE_PAUSE_MS = 1500;


    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor backLeftDrive;
    DcMotor backRightDrive;

    static final double COUNTS_PER_MOTOR_REV = 560;
    static final double WHEEL_DIAMETER_INCHES = 2.95;
    static final double COUNTS_PER_INCH = COUNTS_PER_MOTOR_REV / (WHEEL_DIAMETER_INCHES * Math.PI);

    @Override
    public void runOpMode()
    {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());


        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");

        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);

        frontLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("Press A on Gamepad 1.");
        telemetry.update();

        waitForStart();


        while (opModeIsActive()) {

            while (opModeIsActive() && !gamepad1.a) {
                telemetry.addLine("Press 'A' to run");
                telemetry.update();
            }

            if (opModeIsActive()) {


                driveStraight(DRIVE_SPEED, LEG_1_FORWARD_INCHES);
                sleep(300);


                turnDegrees(TURN_SPEED, TURN_TO_GOAL_DEGREES);
                sleep(300);


                telemetry.update();
                driveStraight(DRIVE_SPEED, LEG_2_TO_GOAL_INCHES);


                telemetry.update();
                sleep(SCORE_PAUSE_MS);

                telemetry.update();
                sleep(1000);
            }
        }
    }

    public void driveStraight(double speed, double inches) {
        int targetTicks = (int) (inches * COUNTS_PER_INCH);
        moveEncoders(speed, targetTicks, targetTicks);
    }

    public void turnDegrees(double speed, double degrees) {
        double arcInches = (Math.PI * ROBOT_TRACK_WIDTH_INCHES) * (degrees / 360.0);
        int targetTicks = (int) (arcInches * COUNTS_PER_INCH);
        moveEncoders(speed, targetTicks, -targetTicks);
    }

    private void moveEncoders(double speed, int leftTicks, int rightTicks) {
        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        frontLeftDrive.setTargetPosition(leftTicks);
        backLeftDrive.setTargetPosition(leftTicks);
        frontRightDrive.setTargetPosition(rightTicks);
        backRightDrive.setTargetPosition(rightTicks);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        backRightDrive.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        frontLeftDrive.setPower(Math.abs(speed));
        frontRightDrive.setPower(Math.abs(speed));
        backLeftDrive.setPower(Math.abs(speed));
        backRightDrive.setPower(Math.abs(speed));

        while (opModeIsActive() && frontLeftDrive.isBusy() && frontRightDrive.isBusy()) {
            telemetry.addData("Target Ticks", leftTicks);
            telemetry.addData("Left Pos", frontLeftDrive.getCurrentPosition());
            telemetry.addData("Right Pos", frontRightDrive.getCurrentPosition());
            telemetry.update();
        }

        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);
    }
}