package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(600);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 13.873)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-11.77, -61.1, Math.toRadians(90)))
                .splineToConstantHeading(new Vector2d(-35.5,-33.8),Math.toRadians(90))
        .strafeToLinearHeading(new Vector2d(-60,-56), Math.toRadians(-100), new TranslationalVelConstraint(60), new ProfileAccelConstraint(-90, 90))
             /*   .splineToConstantHeading(new Vector2d(-36,-33.8),Math.toRadians(90))
                        .strafeToLinearHeading(new Vector2d(-55,-58), Math.toRadians(-90))
                //.splineToConstantHeading(new Vector2d(-55,-50),Math.toRadians(-90))
            //    .turn(Math.toRadians(180))
            //    .lineToY(-57)
           //     .turn(Math.toRadians(-180))
                .strafeToLinearHeading(new Vector2d(-22,-35), Math.toRadians(90))
           //     .strafeTo(new Vector2d(-22,-35))
                .strafeToLinearHeading(new Vector2d(-55,-58), Math.toRadians(-90))
               // .splineToConstantHeading(new Vector2d(-55,-50),Math.toRadians(90))
            //    .turn(Math.toRadians(180))
              //  .lineToY(-57)
              //  .turn(Math.toRadians(-180))
                .strafeToLinearHeading(new Vector2d(-7,-35), Math.toRadians(90))
             //   .strafeTo(new Vector2d(-7,-35))
                .strafeToLinearHeading(new Vector2d(-55,-55), Math.toRadians(-90))
                .strafeToLinearHeading(new Vector2d(-10,-23), Math.toRadians(0))
                .strafeToLinearHeading(new Vector2d(-55,-55), Math.toRadians(-90))

            //    .strafeTo(new Vector2d(-55,-50))*/
            //    .lineToY(-57)






/*    .strafeTo(new Vector2d(-55,-55))
      .turn(Math.toRadians(45))
      .waitSeconds(.2)
      .strafeTo(new Vector2d(-47,-42))
      .turn(Math.toRadians(45))
      .lineToY(-38)
      .waitSeconds(.2)
      .strafeTo(new Vector2d(-55,-55))
      .turn(Math.toRadians(-45))
      .waitSeconds(.2)
      .strafeTo(new Vector2d(-57,-42))
      .turn(Math.toRadians(45))
      .lineToY(-38)
      .waitSeconds(.2)
      .strafeTo(new Vector2d(-55,-55))
      .turn(Math.toRadians(-45))
      .waitSeconds(.2)
      .lineToY(-50)
      .turn(Math.toRadians(135))
      .strafeTo(new Vector2d(-56,-25))
      .strafeTo(new Vector2d(-55,-55))
      .turn(Math.toRadians(-135))
      .waitSeconds(.2)
      .splineToConstantHeading(new Vector2d(-30,-10),Math.toRadians(0))
      .turn(Math.toRadians(-45))
      .lineToX(-25)
      .waitSeconds(.2)
      .lineToX(-30)
      .turn(Math.toRadians(45))
      .strafeTo(new Vector2d(-55,-55))
      .waitSeconds(.2)
      .splineToConstantHeading(new Vector2d(-30,-10),Math.toRadians(0))
      .turn(Math.toRadians(-45))
      .lineToX(-25) */







                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_OFFICIAL)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}