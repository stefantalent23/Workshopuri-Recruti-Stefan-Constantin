package org.firstinspires.ftc.teamcode.Constantin_Stefan;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class TemaDoiSiUnCoiTeleOP extends OpMode {
    private Servo servo;
    private DcMotorEx flywheel;

    public void runOpMode() {
        servo = hardwareMap.get(Servo.class, "servo");
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        servo.setPosition(0.0);
        telemetry.addData("Status", "Initialized");
        telemetry.update();


        waitForStart();
        while (opModeIsActive()) {
            if (gamepad1.left_trigger > 0.1) {
                servo.setPosition(1.0);
            } else if (gamepad1.right_trigger > 0.1) {
                servo.setPosition(0.0);
            }
            if (gamepad1.dpad_up) {
                flywheel.setPower(1.0);
                flywheel.setVelocity(1500);
            } else if (gamepad1.dpad_down) {
                flywheel.setVelocity(0);
            }
        }
    }

    @Override
    public void init() {

    }

    @Override
    public void loop() {

    }
}