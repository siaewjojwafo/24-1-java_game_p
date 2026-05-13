package team5;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Item extends Enemy {

    private final int collision_distance = 10;
    private float x_pos;
    private float y_pos;
    private int type;
    public static final int COLOR_CHANGE = 1;
    public static final int SPEED_UP = 2;
    
    private Image colorImage;
    private Image speedupImage;
    
    public Item(int x, int y, float delta_x, float delta_y, int max_x, int max_y, float delta_y_inc, int type) {
        super(x, y, delta_x, delta_y, max_x, max_y, delta_y_inc);
        this.delta_y_inc = 0;
        this.type = type;

        colorImage = new ImageIcon("src/images/item_co.png").getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        speedupImage = new ImageIcon("src/images/item.scc.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
    } 

    public void move() {
        x_pos += this.delta_x;
        y_pos += this.delta_y;

        if (x_pos < 0 || x_pos > max_x) {
            this.delta_x = -this.delta_x;
        }
        if (y_pos > max_y) {
            this.y_pos = 0;
            this.x_pos = (int) (Math.random() * max_x);
        }
    }

    @Override
    public boolean isCollidedWithPlayer(Player player) {
        if (-collision_distance <= (y_pos - player.getY()) && (y_pos - player.getY() <= collision_distance)) {
            if (-collision_distance <= (x_pos - player.getX()) && (x_pos - player.getX() <= collision_distance)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void draw(Graphics g) {
        if (type == COLOR_CHANGE && colorImage != null) {
            g.drawImage(colorImage, (int) getX(), (int) getY(), null);
        } else if (type == SPEED_UP && speedupImage != null) {
            g.drawImage(speedupImage, (int) getX(), (int) getY(), null);
        }
    }

    public float getX() {
        return this.x_pos;
    }

    public float getY() {
        return this.y_pos;
    }
    
    public int getType() {
        return this.type;
    }
}
