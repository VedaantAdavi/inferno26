

package org.firstinspires.ftc.teamcode.subsystems;

import com.arcrobotics.ftclib.controller.PIDController;
import com.arcrobotics.ftclib.hardware.motors.Motor;
import com.jumpypants.murphy.RobotContext;
import com.jumpypants.murphy.tasks.Task;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Xarm {
    private final Motor EXTENSION_MOTOR;

    private final PIDController EXTENSION_PID = new PIDController(0.01, 0, 0.005);


    public static double EXTENSION_INTAKING_POSITION = 200;
    public static double EXTENSION_OUTTAKING_POSITION = 1000;
    public static double SHOULDER_INTAKING_POSITION = 0.0;
    public static double SHOULDER_OUTTAKING_POSITION = 1.0;

    public Xarm(HardwareMap hardwareMap) {
        EXTENSION_MOTOR = new Motor(hardwareMap, "extensionMotor");

        EXTENSION_MOTOR.setRunMode(Motor.RunMode.RawPower);

        EXTENSION_MOTOR.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);


        EXTENSION_MOTOR.resetEncoder();

    }

    // To be called periodically in the main OpMode loop
    public void calculatePID() {
        double extensionPower = EXTENSION_PID.calculate(EXTENSION_MOTOR.getCurrentPosition());


        EXTENSION_MOTOR.set(extensionPower);

    }

    public class MoveExtensionTask extends Task {
        private final double targetPosition;

        public MoveExtensionTask(RobotContext robotContext, double targetPosition) {
            super(robotContext);
            this.targetPosition = targetPosition;
        }

        @Override
        protected void initialize(RobotContext robotContext) {
            EXTENSION_PID.setSetPoint(targetPosition);
        }

        @Override
        protected boolean run(RobotContext robotContext) {
            return Math.abs(EXTENSION_MOTOR.getCurrentPosition() - targetPosition) > 10; // Tolerance of 10 ticks
        }
    }


}
