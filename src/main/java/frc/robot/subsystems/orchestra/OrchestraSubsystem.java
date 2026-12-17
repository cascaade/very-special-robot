package frc.robot.subsystems.orchestra;

import com.ctre.phoenix6.Orchestra;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.subsystems.orchestra.OrchestraConstants.*;

public class OrchestraSubsystem extends SubsystemBase {
    private final Orchestra orchestra;

    private final TalonFX motor1;
    private final TalonFX motor2;
    private final TalonFX motor3;

    private final boolean musicLoaded;
    
    public OrchestraSubsystem() {
        orchestra = new Orchestra();

        motor1 = new TalonFX(ORCHESTRA_MOTOR_CAN_IDs[0]);
        motor2 = new TalonFX(ORCHESTRA_MOTOR_CAN_IDs[1]);
        motor3 = new TalonFX(ORCHESTRA_MOTOR_CAN_IDs[2]);

        motor1.getConfigurator().apply(ORCHESTRA_MOTOR_CONFIG);
        motor2.getConfigurator().apply(ORCHESTRA_MOTOR_CONFIG);
        motor3.getConfigurator().apply(ORCHESTRA_MOTOR_CONFIG);

        orchestra.addInstrument(motor1, 0);
        orchestra.addInstrument(motor2, 1);
        orchestra.addInstrument(motor3, 2);

        StatusCode status = orchestra.loadMusic("output.chrp");
        musicLoaded = status.isOK();
        if (!musicLoaded) {
            DriverStation.reportError("Failed to load output.chrp: " + status, false);
        }
    }

    public Command runPlayMusic() {
        return runOnce(() -> {
            if (!orchestra.isPlaying()) {
                orchestra.play();
            }
        });
    }
}
