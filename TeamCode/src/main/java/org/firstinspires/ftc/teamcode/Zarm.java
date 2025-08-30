package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;

public class Zarm {
    private Motor motor;
    public void setSpeed(double s) {
        motor.set(1);
    }
    public void tickPID() {
        PIDController pidController = new PIDController(0.2,0.1,0.3);
        motor.set(pidController.calculate(motor.encoder.getPosition()));
    }

    public double MAX_POS;
    public double MIN_POS;
    private Motor slideMotor;
    private PIDController SLIDE_PID;


}
