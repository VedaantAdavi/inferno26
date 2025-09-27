
package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.jumpypants.murphy.RobotContext;
import com.jumpypants.murphy.tasks.Task;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Zarm {
    private final Motor ZARM_MOTOR;


    public static double EXTENSION_INTAKING_POSITION = 200;
    public static double EXTENSION_OUTTAKING_POSITION = 1000;
    public static double SHOULDER_INTAKING_POSITION = 0.0;
    public static double SHOULDER_OUTTAKING_POSITION = 1.0;

    public static final double MAX_POS = 4.0;
    public static final double MIN_POS = 0.0;

    public Zarm(HardwareMap hardwareMap) {
        ZARM_MOTOR = new Motor(hardwareMap, "shoulderMotor");

        ZARM_MOTOR.setRunMode(Motor.RunMode.RawPower);

        ZARM_MOTOR.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        ZARM_MOTOR.resetEncoder();
    }

    // To be called periodically in the main OpMode loop


    public class MoveShoulderTask extends Task {
        private final double targetPosition;

        public MoveShoulderTask(RobotContext robotContext, double targetPosition) {
            super(robotContext);
            this.targetPosition = targetPosition;
        }

        @Override
        protected void initialize(RobotContext robotContext) {
        }

        @Override
        protected boolean run(RobotContext robotContext) {
            double currentPos = ZARM_MOTOR.getCurrentPosition();
            return Math.abs(MAX_POS - currentPos) > 5; // Tolerance of 5 ticks

        }
    }
}