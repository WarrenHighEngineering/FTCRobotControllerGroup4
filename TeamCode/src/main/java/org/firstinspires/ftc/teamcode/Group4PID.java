package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;


import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;



@Autonomous(name = "Group 4 PID", group = "Robot")
public class Group4PID extends LinearOpMode
{

    static final double COUNTS_PER_MOTOR_REV = 560;
    static final double WHEEL_DIAMETER_INCHES = 2.95;
    static final double COUNTS_PER_INCH = COUNTS_PER_MOTOR_REV / (WHEEL_DIAMETER_INCHES * Math.PI);

    DcMotor frontLeftDrive;

    @Override
    public void runOpMode()
    {

        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");

        double inches = 24.0;

        frontLeftDrive.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        waitForStart();


        while (opModeIsActive())
        {

            double traveled = frontLeftDrive.getCurrentPosition() / COUNTS_PER_INCH;
            double error = inches - traveled;
            double power = Range.clip(0.05 * error, -0.5, 0.5);
        }
    }


}
