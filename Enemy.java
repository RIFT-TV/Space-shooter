package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;


public class Enemy extends Entity {
	 
	/**
	 * A stationary enemy target. It doesn't move at all — it just sits
	 * in place until it's shot down. Once every enemy on screen is
	 * destroyed, GameEngine spawns a fresh batch in the same formation.
	 */

	 
	    private int health;
	 
	    public Enemy(double x, double y, int health) {
	        super(x, y, 32, 32);
	        this.health = health;
	        // vx and vy stay at their default of 0 — this enemy never moves.
	    }
	 
	    public void takeDamage(int amount) {
	        health -= amount;
	        if (health <= 0) {
	            active = false;
	        }
	    }
	}
	 