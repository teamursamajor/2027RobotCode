// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.constants;

import static org.wpilib.units.Units.DegreesPerSecond;
import static org.wpilib.units.Units.MetersPerSecond;

import org.wpilib.units.measure.*;
public final class DriveConstants {
  public static final LinearVelocity LinearVelocityDeadBand = MetersPerSecond.of(0.1);
  public static final AngularVelocity AngularVeloctiyDeadBand = DegreesPerSecond.of(1);
}
