package org.firstinspires.ftc.teamcode.Constantin_Stefan;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

@TeleOp
public class ColorSensor extends OpMode {
NormalizedColorSensor sensor;

    public enum ColorType{red,blue,green,unknown}
    public ColorType DetectedColor;

    public DcMotorEx Motor;

    @Override
    public void init() {
        sensor = hardwareMap.get(NormalizedColorSensor.class, "ColorSensor");
        Motor = hardwareMap.get(DcMotorEx.class, "Motor");

        sensor.setGain(10);

    }

    @Override
    public void loop() {
        NormalizedRGBA Colors = sensor.getNormalizedColors();
        float alpha;
        float normblue;
        float normred;
        float normgreen;
        alpha = Colors.alpha;
        normgreen = Colors.green/alpha;
        normblue = Colors.blue/alpha;
        normred = Colors.red/alpha;
        telemetry.addData("red", normred);
        telemetry.addData("blue", normblue);
        telemetry.addData("green", normgreen);
        telemetry.addData("alpha", alpha);
        telemetry.addData("culoarea detectata", DetectedColor);
        telemetry.update();
        if(normred>normblue && normred>normgreen){
            DetectedColor = ColorType.red;
            Motor.setPower(-0.5);
        }
        else if(normblue>normred && normblue>normgreen){
            DetectedColor = ColorType.blue;
            Motor.setPower(1);
        }
        else if(normgreen>normred && normgreen>normblue){
            DetectedColor = ColorType.green;
            Motor.setPower(0.5);
        }
        else{
            DetectedColor = ColorType.unknown;
            Motor.setPower(0);
        }
        if(alpha>0.7 && normred>0.4){
            telemetry.addData("culoarea detectata", "rosu");
        }
        else if(alpha>0.7 && normblue>0.4){
            telemetry.addData("culoarea detectata", "albastru");
        }
        else if(alpha>0.7 && normgreen>0.4){
            telemetry.addData("culoarea detectata", "verde");
        }
        else{
            telemetry.addData("culoarea detectata", "nu stiu");
        }


    }
}
