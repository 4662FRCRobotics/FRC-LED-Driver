// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotState;
import edu.wpi.first.wpilibj.SerialPort;

public class LEDControl {

  private SerialPort serialOut = new SerialPort(9600, SerialPort.Port.kUSB1);
  String prvAllianceColor = "";
  String prvRobotState = "";
  String prvRobotMode = "";
  String m_curLEDParm = "";
  String m_prvLEDParm = "";

  /** Creates a new LEDControl. */
  public LEDControl() {
  }

  public void periodic() {
    // This method will be called once per scheduler run

    // reduce rate?  not every cycle
    m_curLEDParm = getLEDParm();

    serialOut.writeString(m_curLEDParm);

  }

  public void simulationPeriodic() {
    
    m_curLEDParm = getLEDParm();

    if (m_curLEDParm != m_prvLEDParm) {
      System.out.println(m_curLEDParm);
    }

    m_prvLEDParm = m_curLEDParm;

  }

  private String getLEDParm() {
    String ledParm = getAlliance() + "," + getRobotState() + "," + getRobotMode();
    return ledParm;
  }

  private String getAlliance() {

    // 2027 change to MatchState.getAlliznce

    String allianceColor = "UNK";
    var alliance = DriverStation.getAlliance();
    if (alliance.isPresent()) {
      if (alliance.get() == DriverStation.Alliance.Red) {
        allianceColor = "RED";
      } else {
        allianceColor = "BLU";
      }
    }
    return allianceColor;
  }

  private String getRobotState() {
    String robotState = "UNK";
    if (RobotState.isDisabled()) {
      robotState = "DIS";
    } else {
      if (RobotState.isEnabled()) {
        robotState = "ENA";
      } else {
        if (RobotState.isEStopped()) {
          robotState = "STP";
        }
      }
    }
    return robotState;
  }

  private String getRobotMode() {
    String robotMode = "UNK";
    if (RobotState.isAutonomous()) {
      robotMode = "AUT";
    } else {
      if (RobotState.isTeleop()) {
        robotMode = "TEL";
      } else {
        if (RobotState.isTest()) { // 2027 becomes Utility mode
          robotMode = "TST";
        } else {
          if (RobotState.isEStopped()) {
            robotMode = "STP";
          }
        }
      }
    }

    return robotMode;
  }
}
