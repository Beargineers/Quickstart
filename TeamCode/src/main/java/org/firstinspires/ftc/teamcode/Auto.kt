package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.eventloop.opmode.Autonomous
import kotlinx.coroutines.CoroutineScope
import nl.beargineers.platform.drive.Waypoint
import nl.beargineers.platform.ftc.CoroutineOpMode
import nl.beargineers.platform.geometry.Alliance
import nl.beargineers.platform.geometry.FieldSymmetry
import nl.beargineers.platform.geometry.Pose
import nl.beargineers.platform.runtime.everyTick
import nl.beargineers.platform.units.cm
import nl.beargineers.platform.units.degrees

/**
 * An autonomous that drives a square and comes back. The robot starts at pose zero: x grows forward from there and y
 * to its left, and heading zero is the way it faces. Robot code reads top to bottom, each line waiting for the one
 * before it to finish.
 */
@Autonomous(name = "Auto")
class Auto : CoroutineOpMode() {
    private val robot by robot(::MyRobot)

    // Picked on the Driver Station before START, with gamepad 1's dpad, and remembered for the next run. Other choices,
    // like where the robot starts or which routine runs, are properties like this one.
    private val alliance by choice(Alliance.RED, Alliance.BLUE)

    override suspend fun CoroutineScope.onInit() {
        everyTick { show("Put the robot down facing away from you, then START") }
    }

    override suspend fun CoroutineScope.onStart() {
        val localizer = robot.localizer
        val follower = robot.follower
        localizer.pose = Pose.ZERO
        // Shows the pose every loop while the robot drives
        everyTick { show("Pose") { localizer.pose } }

        // The route is written for the red alliance. The blue alliance's side of the field is its mirror image, so on
        // blue the robot drives it mirrored: to the right where red goes left.
        fun forAlliance(pose: Pose) = if (alliance == Alliance.RED) pose else FieldSymmetry.FLIP_Y.map(pose)

        // 60 cm forward
        follower.driveTo(forAlliance(Pose(60.cm, 0.cm, 0.degrees)))
        // 60 cm to the left, turning a quarter turn on the way
        follower.driveTo(forAlliance(Pose(60.cm, 60.cm, 90.degrees)))
        // Back to the start through a corner, without stopping there
        follower.drivePath(
            Waypoint(forAlliance(Pose(0.cm, 60.cm, 0.degrees))),
            Waypoint(Pose.ZERO),
        )
    }
}
