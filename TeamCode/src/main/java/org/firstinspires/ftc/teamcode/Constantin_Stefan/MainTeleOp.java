/*
 package org.firstinspires.ftc.teamcode.Constantin_Stefan;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

 @TeleOp
public class MainTeleOp extends LinearOpMode {
    private DcMotor FrontLeftMotor; // motoru de pe fata stanga
    private DcMotor FrontRightMotor; // motoru de pe fata dreapta
    private DcMotor backLeftMotor; // motoru de pe spate stanga
    private DcMotor backRightMotor; // motoru de pe spate dreapta





    @Override
    public void init(HardwareMap hardwareMap) {
        FrontLeftMotor = hardwareMap.get(DcMotor.class, "FrontLeftMotor");
        FrontRightMotor = hardwareMap.get(DcMotor.class, "FrontRightMotor");
        backLeftMotor = hardwareMap.get(DcMotor.class, "backLeftMotor");
        backRightMotor = hardwareMap.get(DcMotor.class, "backRightMotor");

        while(opModeIsActive()){
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;

            double frontLeftMotor = y + x + rx;
            double frontRightMotor = y - x - rx;
            double backLeftMotor = y - x + rx;
            double backRightMotor = y + x - rx;

        }


    }

     @Override
     public void runOpMode() throws InterruptedException {

     }

}
// e prost rau de tot codu asta smr eu cred ca am gesit mult

*/