package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import nl.beargineers.platform.ftc.TuningOpMode

/**
 * Measures the robot and suggests settings, with every tuning its parts offer: checking the wheels, characterizing the
 * drive, test moves for the follower, and those of parts you add, like a flywheel's gains.
 *
 * After START, gamepad 1's dpad picks a tuning, A runs it and X applies the settings it suggests; B stops it. In
 * between, the sticks drive the robot. Applied settings stay on the robot until the next install: `pullConfig` writes
 * them into config.properties, to keep them.
 */
@TeleOp(name = "Tune")
class Tune : TuningOpMode(::MyRobot)
