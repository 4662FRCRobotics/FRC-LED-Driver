// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotState;
import edu.wpi.first.wpilibj.SerialPort;

public class LEDControl {

  //private SerialPort serialOut = new SerialPort(9600,SerialPort.Port.kUSB);
  private SerialPort serialOut; 
  String m_curLEDParm = "";
  String m_prvLEDParm = "";

  /** Creates a new LEDControl. */
  public LEDControl() {
    setArduinoPort();
  }

  private void setArduinoPort() {
    try {
      serialOut = new SerialPort(9600,SerialPort.Port.kUSB);
      System.out.println("assign serialOut");
    } catch (Exception e) {
      System.out.println("Failed serialOut with " + e);
    }
  }

  public void periodic() {
    // This method will be called once per scheduler run

    // reduce rate? not every cycle
    m_curLEDParm = getLEDParm();

    if (!m_curLEDParm.equals(m_prvLEDParm)) {
      System.out.println(m_curLEDParm + "/" + m_prvLEDParm);
      serialOut.writeString(m_curLEDParm);
      m_prvLEDParm = m_curLEDParm;
    }

 

  }

  public void simulationPeriodic() {

    m_curLEDParm = getLEDParm();

    if (!m_curLEDParm.equals(m_prvLEDParm)) {
      System.out.println(m_curLEDParm + "/" + m_prvLEDParm);
      m_prvLEDParm = m_curLEDParm;
    }

  }

  private String getLEDParm() {
    // String ledParm = getAlliance() + "," + getRobotState() + "," +
    // getRobotMode();
    String ledParm = getAlliance()
        + getBoolChar(RobotState.isDisabled())
        + getBoolChar(RobotState.isEnabled())
        + getBoolChar(RobotState.isEStopped())
        + getBoolChar(RobotState.isAutonomous())
        + getBoolChar(RobotState.isTeleop())
        + getBoolChar(RobotState.isTest());
    return ledParm;
  }

  private String getAlliance() {

    // 2027 change to MatchState.getAlliznce

    String allianceColor = "U";
    var alliance = DriverStation.getAlliance();
    if (alliance.isPresent()) {
      if (alliance.get() == DriverStation.Alliance.Red) {
        allianceColor = "R";
      } else {
        allianceColor = "B";
      }
    }
    return allianceColor;
  }

  private String getBoolChar(boolean stateBool) {
    if (stateBool) {
      return "T";
    } else {
      return "F";
    }
  }

}
