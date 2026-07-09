package application;
import java.util.ArrayList;
import java.util.List;

public class Gameengine {

	 

	 
	/**
	 * GameEngine is the heart of the backend. It owns every entity in the
	 * world, advances the simulation one tick at a time, and answers
	 * questions ("where's the player?", "where are the enemies?") that a
	 * frontend would need in order to draw the screen.
	 *
	 * Simplified mode: a fixed grid of stationary enemies sits near the
	 * top of the world. The player flies around and shoots them. As soon
	 * as the last one falls, a brand new grid spawns immediately — no
	 * score, no lives, no difficulty ramp. Just an endless shooting
	 * gallery.
	 *
	 * Nothing in this class knows how to draw a pixel. That separation is
	 * intentional — it's the same reason our earlier location-tracker kept
	 * the Java server ignorant of what the React UI looked like.
	 */

	 
	    private final Player player;
	    private final List<Bullet> bullets = new ArrayList<>();
	    private final List<Enemy> enemies = new ArrayList<>();
	 
	    private static final int ENEMY_ROWS = 2;
	    private static final int ENEMY_COLS = 4;
	    private static final int ENEMY_HEALTH = 2;
	 
	    private final double worldWidth;
	    private final double worldHeight;
	 
	    public GameEngine(double worldWidth, double worldHeight) {
	        this.worldWidth = worldWidth;
	        this.worldHeight = worldHeight;
	        this.player = new Player(worldWidth / 2 - 20, worldHeight - 80);
	        spawnGrid();
	    }
	 
	    /** Advances the whole simulation by one tick. This is the game loop's heartbeat. */
	    public void update(double deltaTime) {
	        player.updateCooldown(deltaTime);
	        player.clampToBounds(0, worldWidth, 0, worldHeight);
	 
	        for (Bullet b : bullets) b.update(deltaTime);
	        // Enemies are stationary now, so there's nothing to update on them.
	 
	        checkCollisions();
	        removeInactive();
	 
	        if (enemies.isEmpty()) {
	            spawnGrid(); // last one just fell — refill the whole grid
	        }
	    }
	 
	    /** Fills the top of the world with a fresh grid of stationary enemies. */
	    private void spawnGrid() {
	        double marginX = 60;
	        double spacingX = (worldWidth - marginX * 2) / (ENEMY_COLS - 1);
	        double startY = 60;
	        double spacingY = 50;
	 
	        for (int row = 0; row < ENEMY_ROWS; row++) {
	            for (int col = 0; col < ENEMY_COLS; col++) {
	                double x = marginX + col * spacingX;
	                double y = startY + row * spacingY;
	                enemies.add(new Enemy(x, y, ENEMY_HEALTH));
	            }
	        }
	    }
	 
	    private void checkCollisions() {
	        // Player bullets vs enemies — this is the only interaction left in the game
	        for (Bullet b : bullets) {
	            if (b.getOwner() != Bullet.Owner.PLAYER || !b.isActive()) continue;
	            for (Enemy e : enemies) {
	                if (!e.isActive()) continue;
	                if (b.collidesWith(e)) {
	                    e.takeDamage(b.getDamage());
	                    b.setActive(false);
	                    break; // this bullet is spent, stop checking more enemies
	                }
	            }
	        }
	    }
	 
	    private void removeInactive() {
	        bullets.removeIf(b -> !b.isActive() || b.getY() < -20);
	        enemies.removeIf(e -> !e.isActive());
	    }
	 
	    // ---- Actions a frontend calls in response to input ----
	 
	    public void playerMoveLeft(double deltaTime)  { player.moveLeft(deltaTime); }
	    public void playerMoveRight(double deltaTime) { player.moveRight(deltaTime); }
	 
	    public void playerFire() {
	        if (player.canFire()) {
	            bullets.add(player.fire());
	        }
	    }
	 
	    // ---- State a frontend reads in order to render ----
	 
	    public Player getPlayer() { return player; }
	    public List<Bullet> getBullets() { return bullets; }
	    public List<Enemy> getEnemies() { return enemies; }
	}
}
