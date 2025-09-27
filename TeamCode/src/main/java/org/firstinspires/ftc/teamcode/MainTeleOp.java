

package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.jumpypants.murphy.states.StateMachine;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.robotStates.IntakingState;
import org.firstinspires.ftc.teamcode.subsystems.Zarm;

@TeleOp(name="Murphy Practice Tele-Op", group="Linear OpMode")
public class MainTeleOp extends OpMode {
    private StateMachine stateMachine;

    @Override
    public void init() {
        MyRobot robotContext = new MyRobot(
                telemetry,
                gamepad1,
                gamepad2,
                new com.arcrobotics.ftclib.drivebase.MecanumDrive(
                        hardwareMap.get(Motor.class, "frontLeft"),
                        hardwareMap.get(Motor.class, "backLeft"),
                        hardwareMap.get(Motor.class, "frontRight"),
                        hardwareMap.get(Motor.class, "backRight")
                ),
                new org.firstinspires.ftc.teamcode.subsystems.Xarm(hardwareMap),
                new org.firstinspires.ftc.teamcode.subsystems.Claw(hardwareMap),
                new org.firstinspires.ftc.teamcode.subsystems.Zarm(hardwareMap)
        );

        stateMachine = new StateMachine(new IntakingState(robotContext), robotContext);
    }

    @Override
    public void loop() {
        stateMachine.step();
    }
}