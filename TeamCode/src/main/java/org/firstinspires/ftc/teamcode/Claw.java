package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

public class Claw {
    public double WRIST_MAX_POS;
    public double WRIST_MIN_POSITION;
    public double CLAW_OPEN_POS;
    public double CLAW_CLOSED_POS;
    private Servo wristServo;
    private Servo clawServo;
    private Servo wristservo;
    public void setWristPos(double pos) {
        wristServo.setPosition(pos);
    }
    public void setClawPos(double pos) {
        clawServo.setPosition(pos);

    }
}
