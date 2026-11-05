package org.firstinspires.ftc.teamcode.Constantin_Stefan;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp
public class WorkshpoTeleOP extends OpMode {
    private DcMotorEx motor;

    @Override
    public void init(){
        motor = hardwareMap.get(DcMotorEx.class, "motor");
        motor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    @Override
    public void loop(){
        motor.setVelocity(1000);
        motor.setTargetPosition(690);
        motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        motor.setPower(0.5);
        if (!motor.isBusy()){
            motor.setPower(0);
        }
        telemetry.addData("Viteza", motor.getVelocity());
    }
}
