package gisa;
import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.ScannedRobotEvent;
import java.awt.Color;
import robocode.*;

/**
 * Maguilão da bagaceira - Gisele e Samuel
 */

public class Maguilaodabagaceira extends AdvancedRobot {
	public void run() {
		// Seleção de cores
		setBodyColor(Color.green);
		setGunColor(Color.white);
		setRadarColor(Color.yellow);
		setScanColor(Color.yellow);

		// Loop de movimento
		while (true) {
		
			setTurnRight(100000);
			setMaxVelocity(13);
			ahead(100000);
		
		}
    }

    @Override
  public void onScannedRobot(ScannedRobotEvent e) {
  		//Situação: um robô é captado no radar.
		fire(Rules.MAX_BULLET_POWER); //Tiro com força máxima.
	}

   	public void onHitRobot(HitRobotEvent e) {
		//Situação: o robô choca com outro.	
		if (e.getBearing() > -10 && e.getBearing() < 10) {
			fire(3);
		}
		if (e.isMyFault()) {
			turnRight(10);
		}
	}

	public void onHitWall(HitWallEvent e){
		//Situação: robô atinge a parede.
		back(2);

}
}