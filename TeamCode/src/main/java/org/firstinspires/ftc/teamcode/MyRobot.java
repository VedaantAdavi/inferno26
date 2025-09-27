package org.firstinspires.ftc.teamcode;

import com.jumpypants.murphy.RobotContext;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.arcrobotics.ftclib.drivebase.MecanumDrive;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.Xarm;
import org.firstinspires.ftc.teamcode.subsystems.Claw;
import org.firstinspires.ftc.teamcode.subsystems.Zarm;


public class MyRobot extends RobotContext {

    public final MecanumDrive mecanum;
    public final Xarm xarm;
    public final Claw claw;
    public final Zarm zarm;

    public MyRobot(Telemetry telemetry, Gamepad gamepad1, Gamepad gamepad2, MecanumDrive mecanum, Xarm xarm, Claw claw, Zarm zarm) {
        super(telemetry, gamepad1, gamepad2);
        this.mecanum = mecanum;
        this.xarm = xarm;
        this.claw = claw;
        this.zarm = zarm;
    }
}
