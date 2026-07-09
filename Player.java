package application;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * The Player's ship. Knows how to move and fire — but doesn't know
 * anything about keyboards or graphics. Whatever frontend you build
 * later just calls these methods.
 */

public class Player extends Entity {

	 private double fireCooldown = 0;
	 
	    private static final double FIRE_RATE = 0.3;   // seconds between shots
	    private static final double SPEED = 200;        // units per second
	 
	    public Player(double x, double y) {
	        super(x, y, 40, 40);
	    }
	 
	    public void moveLeft(double deltaTime)  { x -= SPEED * deltaTime; }
	    public void moveRight(double deltaTime) { x += SPEED * deltaTime; }
	    public void moveUp(double deltaTime)    { y -= SPEED * deltaTime; }
	    public void moveDown(double deltaTime)  { y += SPEED * deltaTime; }
	 
	    /** Keeps the ship from flying off the edges of the world. */
	    public void clampToBounds(double minX, double maxX, double minY, double maxY) {
	        x = Math.max(minX, Math.min(x, maxX - width));
	        y = Math.max(minY, Math.min(y, maxY - height));
	    }
	 
	    public boolean canFire() {
	        return fireCooldown <= 0;
	    }
	 
	    /** Creates a bullet in front of the ship, moving upward. */
	    public Bullet fire() {
	        fireCooldown = FIRE_RATE;
	        Bullet b = new Bullet(x + width / 2 - 2, y, Bullet.Owner.PLAYER);
	        b.setVelocity(0, -400); // negative Y = moving up the screen
	        return b;
	    }
	 
	    public void updateCooldown(double deltaTime) {
	        if (fireCooldown > 0) fireCooldown -= deltaTime;
	    }
	 
	}