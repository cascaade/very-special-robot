package frc.robot.subsystems.orchestra;

import com.ctre.phoenix6.configs.AudioConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;

public class OrchestraConstants {
    public static final int[] ORCHESTRA_MOTOR_CAN_IDs = new int[] { 16, 17, 18 };
    public static final TalonFXConfiguration ORCHESTRA_MOTOR_CONFIG = new TalonFXConfiguration()
        .withAudio(
            new AudioConfigs()
                .withAllowMusicDurDisable(true)
                .withBeepOnBoot(false)
                .withBeepOnConfig(false)
        );
}
