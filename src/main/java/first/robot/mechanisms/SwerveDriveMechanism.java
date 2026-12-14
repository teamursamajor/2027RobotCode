
package first.robot.mechanisms;


import static org.wpilib.units.Units.DegreesPerSecond;
import static org.wpilib.units.Units.MetersPerSecond;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Trigger;
import org.wpilib.units.measure.LinearVelocity;
import org.wpilib.units.measure.AngularVelocity;

import first.robot.constants.DriveConstants;

public class SwerveDriveMechanism implements Mechanism {
    public final Trigger exampleCondition = new Trigger(() -> false);

    public Command Drive(LinearVelocity TargetVelX, LinearVelocity TargetVelY, AngularVelocity AngVel, boolean FieldOriented, boolean RateLimiter){
        return run(coroutine -> {
            while (true) {
            if(TargetVelX.abs(MetersPerSecond) < DriveConstants.LinearVelocityDeadBand.in(MetersPerSecond)){
                TargetVelX.equals(MetersPerSecond.of(0));
            }
            if(TargetVelY.abs(MetersPerSecond) < DriveConstants.LinearVelocityDeadBand.in(MetersPerSecond)){
                TargetVelY.equals(MetersPerSecond.of(0));
            }
            if(AngVel.abs(DegreesPerSecond) < DriveConstants.AngularVeloctiyDeadBand.in(DegreesPerSecond)){
                AngVel.equals(DegreesPerSecond.of(0));
            }


            
            coroutine.yield();
            }
        })
        .named("Drive");
    }

}

