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
    @Override
    public void runOpMode()
    {

        double traveled = frontLeftDrive.getCurrentPosition() / COUNTS_PER_INCH;
        double error = inches - traveled;
        double power = Range.clip(0.05 * error, -0.5, 0.5);
    }


}
