package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.hardware.motors.Motor;

public class Xarm {

    public void setPower(double s) {
        slideMotor.set(Math.max(MIN_POS, Math.min(MAX_POS, s)));
    }
    public double MAX_POS;
    public double MIN_POS;
    public double FORWARD_MAX_POWER;
    private Motor slideMotor;



}
