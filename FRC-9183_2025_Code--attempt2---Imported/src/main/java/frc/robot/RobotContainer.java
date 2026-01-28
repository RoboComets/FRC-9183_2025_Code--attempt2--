// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.XboxController;
import frc.robot.Constants.OIConstants;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.Shooter;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import com.revrobotics.CANSparkMax;
import com.revrobotics.CANSparkLowLevel.MotorType;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/*
 * This class is where the bulk of the robot should be declared.  Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls).  Instead, the structure of the robot
 * (including subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems
  private final DriveSubsystem m_robotDrive = new DriveSubsystem();

  public final Shooter shoot = new Shooter();


  // The driver's controller
  CommandXboxController m_driverController = new CommandXboxController(OIConstants.kDriverControllerPort);
  CommandXboxController m_shooterController = new CommandXboxController(OIConstants.kShooterControllerPort);
  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {
    // Configure the button bindings
    configureButtonBindings();

    // Configure default commands
    m_robotDrive.setDefaultCommand(
        // The left stick controls translation of the robot.
        // Turning is controlled by the X axis of the right stick.
        new RunCommand(
            () -> m_robotDrive.drive(
                -MathUtil.applyDeadband(m_driverController.getLeftY(), OIConstants.kDriveDeadband),
                -MathUtil.applyDeadband(m_driverController.getLeftX(), OIConstants.kDriveDeadband),
                -MathUtil.applyDeadband(m_driverController.getRightX(), OIConstants.kDriveDeadband),
                false, true),
            m_robotDrive));


  }





  /**
   * Use this method to define your button->command mappings. Buttons can be
   * created by
   * instantiating a {@link edu.wpi.first.wpilibj.GenericHID} or one of its
   * subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then calling
   * passing it to a
   * {@link JoystickButton}.
   */
  private void configureButtonBindings() {
    //Check bindings with the team
    m_driverController.rightBumper().whileTrue(new RunCommand(() -> m_robotDrive.setX(), m_robotDrive));
    m_shooterController.rightTrigger().whileTrue(new RunCommand(() -> shoot.shoot()));
    m_shooterController.rightBumper().whileTrue(new RunCommand(() -> shoot.dropAlgae()));

    m_shooterController.leftBumper().whileTrue(new RunCommand(() -> shoot.holdAlgae()));

    m_shooterController.leftBumper().whileTrue(new RunCommand(() -> shoot.lowerAlgaeArm())); 
    m_shooterController.rightBumper().whileFalse(new RunCommand(() -> shoot.stopAlgaeMotor()));
    m_shooterController.rightBumper().whileTrue(new RunCommand(() -> shoot.riseAlgaeArm()));
   

   // m_shooterController.leftBumper().whileFalse(new RunCommand(() -> shoot.stopAlgaeMotor()));

    //m_shooterController.leftTrigger().whileTrue(new RunCommand(() -> shoot.intake()));
    m_shooterController.rightTrigger().whileFalse(new RunCommand(() -> shoot.stopMotors()));
    //m_driverController.rightBumper().whileTrue(Commands.startEnd(() -> ), null, null)

    m_shooterController.rightBumper().or(m_shooterController.leftBumper())
    .whileTrue(new RunCommand(() -> shoot.increaseTimer()));
    m_shooterController.rightBumper().or(m_shooterController.leftBumper())
    .whileFalse(new RunCommand(() -> shoot.stopTimer()));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    
    return m_robotDrive.runOnce(() -> m_robotDrive.drive(.5,0,0,false,false))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,0,false,false)))
      .andThen(new InstantCommand(() ->shoot.shoot()))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->shoot.stopMotors()))

      .andThen(new InstantCommand(() ->m_robotDrive.drive(-.25,-.5,-.5,false,false)))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() -> m_robotDrive.drive(-.5,0,0.0,false,false)))
      .andThen(new WaitCommand(.5))
      .andThen(new InstantCommand(() -> m_robotDrive.drive(0,0,0.0,false,false)))
      .andThen(new WaitCommand(.5))
      //.andThen(new InstantCommand(() ->m_robotDrive.drive(0,-.5,0,false,false)))
      //.andThen(new WaitCommand(1)
      //.andThen(new InstantCommand(() ->m_robotDrive.drive(1,0,0,false,false)))
      //.andThen(new WaitCommand(1)
      //.andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,-.5,false,false)))
      //.andThen(new WaitCommand(.5)


      .andThen(new InstantCommand(() ->m_robotDrive.drive(.5,0,0,false,false)))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,0,false,false)))
      .andThen(new InstantCommand(() ->shoot.shoot()))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->shoot.stopMotors()))
      .andThen(new InstantCommand(() -> m_robotDrive.drive(-.5,0,0.0,false,false)))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,0,false,false)))
      .andThen(new WaitCommand(.5))

      .andThen(new InstantCommand(() ->m_robotDrive.drive(.5,0,0,false,false)))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,0,false,false)))
      .andThen(new InstantCommand(() ->shoot.shoot()))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->shoot.stopMotors()))
      .andThen(new InstantCommand(() -> m_robotDrive.drive(-.5,0,0.0,false,false)))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->m_robotDrive.drive(0,.5,.5,false,false)))
      .andThen(new WaitCommand(1))
      //.andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,.5,false,false)))
      //.andThen(new WaitCommand(.5)
      //.andThen(new InstantCommand(() ->m_robotDrive.drive(1,0,0,false,false)))
      //.andThen(new WaitCommand(.5)
      //.andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,-.5,false,false)))
      //.andThen(new WaitCommand(1)
      .andThen(new InstantCommand(() ->m_robotDrive.drive(0,0,0,false,false)))
      .andThen(new InstantCommand(() ->shoot.shoot()))
      .andThen(new WaitCommand(1))
      .andThen(new InstantCommand(() ->shoot.stopMotors()))
      //.andThen(new InstantCommand(() -> shoot.stopMotors()))
      
      .andThen(new WaitCommand(2.0))
      ;
    //fix this runOnce error
  }
}
//