package team5;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class ShootingGame extends JPanel implements Runnable {

    private Thread th;
    private Player player;
    private Shot[] shots;
    private ArrayList<Enemy> enemies;
    private final int shotSpeed = -2;
    private final int playerLeftSpeed = -2;
    private final int playerRightSpeed = 2;
    private int width;
    private int height;
    private final int playerMargin = 10;
    private final int enemyMaxDownSpeed = 1;
    private final int enemyMaxHorizonSpeed = 1;
    private final int enemyTimeGap = 2000; // unit: msec
    private final float enemyDownSpeedInc = 0.3f;
    private final int maxEnemySize = 10;
    private int enemySize;
    private javax.swing.Timer enemyTimer;
    private boolean playerMoveLeft;
    private boolean playerMoveRight;
    private boolean running = true;
    private Image dbImage;
    private Graphics dbg;
    private Random rand;
    private int maxShotNum = 20;
    

    // Item
    private ArrayList<Item> items;
    private final int itemMaxDownSpeed = 3;
    private final int itemMaxHorizonSpeed = 3;
    private final int itemTimeGap = 4500;
    private final float itemDownSpeedInc = 0.3f;
    private final int maxItemSize = 10;
    private int itemSize;
    private javax.swing.Timer itemTimer;

    // Score
    private int Score = 0;
    

    public ShootingGame(int width, int height) {
        this.width = width;
        this.height = height;
        initializeGame();
    }
    

    public ShootingGame() {
        this(800, 600);
    }
    

    public void start() {
        th = new Thread(this);
        th.start();
    }
    

    void initializeGame() { // 게임 초기화
        setBackground(Color.black);
        setPreferredSize(new Dimension(width, height));
        Score = 0;
        player = new Player(width / 2, (int) (height * 0.9), playerMargin, width - playerMargin);
        shots = new Shot[maxShotNum];
        enemies = new ArrayList<>();
        items = new ArrayList<>(); // items 초기화 추가
        enemySize = 0;
        itemSize = 0; // itemSize 초기화 추가
        rand = new Random(1);

        enemyTimer = new javax.swing.Timer(enemyTimeGap, new addANewEnemy());
        enemyTimer.start();

        itemTimer = new javax.swing.Timer(itemTimeGap, new addANewItem()); // itemTimer 초기화 추가
        itemTimer.start();

        addKeyListener(new ShipControl());
        setFocusable(true);
    }

    

    private class addANewEnemy implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (++enemySize <= maxEnemySize + 2) {
                float downspeed;
                do {
                    downspeed = rand.nextFloat() * enemyMaxDownSpeed;
                } while (downspeed == 0);

                float horspeed = rand.nextFloat() * 2 * enemyMaxHorizonSpeed - enemyMaxHorizonSpeed;

                Enemy newEnemy = new Enemy((int) (rand.nextFloat() * width), 0, horspeed, downspeed, width, height, enemyDownSpeedInc);
                enemies.add(newEnemy);
            } else {
                enemyTimer.stop();
            }
        }
    }
    

    private class addANewItem implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            int currentItemCount = 0;
            for (Item item : items) {
                if (item.getY() < height) {
                    currentItemCount++;
                }
            }
            if (currentItemCount >= 3) {
                return;
            }
            if (itemSize < maxItemSize) {
                float downspeed;
                do {
                    downspeed = rand.nextFloat() * itemMaxDownSpeed;
                } while (downspeed == 0);

                float horspeed = rand.nextFloat() * 2 * itemMaxHorizonSpeed - itemMaxHorizonSpeed;
                int itemType = rand.nextBoolean() ? Item.COLOR_CHANGE : Item.SPEED_UP;
                Item newItem = new Item((int) (rand.nextFloat() * width), 0, horspeed, downspeed, width, height, itemDownSpeedInc, itemType);
                items.add(newItem);
                itemSize++;
            } else {
                itemTimer.stop();
            }
        }
    }

    

    class ShipControl implements KeyListener {
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    playerMoveLeft = true;
                    break;
                case KeyEvent.VK_RIGHT:
                    playerMoveRight = true;
                    break;
                case KeyEvent.VK_UP:
                    // generate new shot and add it to shots array
                    for (int i = 0; i < shots.length; i++) {
                        if (shots[i] == null) {
                            shots = player.generateShots();
                            break;
                        }
                    }
                    break;
            }
        }
        

        public void keyReleased(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    playerMoveLeft = false;
                    break;
                case KeyEvent.VK_RIGHT:
                    playerMoveRight = false;
                    break;
            }
        }

        public void keyTyped(KeyEvent e) {
        }
    }
    

    public void run() {
        Thread.currentThread().setPriority(Thread.MIN_PRIORITY);

        while (running) {
            for (int i = 0; i < shots.length; i++) {
                if (shots[i] != null) {
                    shots[i].moveShot();
                    if (shots[i].getY() < 0) {
                        shots[i] = null;
                    }
                }
            }

            if (playerMoveLeft) {
                player.moveX(playerLeftSpeed);
            } else if (playerMoveRight) {
                player.moveX(playerRightSpeed);
            }

            Iterator<Enemy> enemyList = enemies.iterator();
            while (enemyList.hasNext()) {
                Enemy enemy = enemyList.next();
                enemy.move();
            }

            Iterator<Item> itemList = items.iterator();
            while (itemList.hasNext()) {
                Item item = itemList.next();
                item.move();
            }

            repaint();

            
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                // do nothing
            }

            Thread.currentThread().setPriority(Thread.MAX_PRIORITY);
        }
    }

    public void stopGame() {
        running = false;
    }

    public void restartGame() {
        running = true;
        initializeGame();
        start();
    }

    public void continueGame() {
        running = true;
        start();
    }
    
    public void resetGame() {
    	running = true;
    	initializeGame();
    }

    public void initImage(Graphics g) {
        if (dbImage == null) {
            dbImage = createImage(this.getSize().width, this.getSize().height);
            dbg = dbImage.getGraphics();
        }

        dbg.setColor(getBackground());
        dbg.fillRect(0, 0, this.getSize().width, this.getSize().height);

        dbg.setColor(getForeground());

        g.drawImage(dbImage, 0, 0, this);
    }

    public void paintComponent(Graphics g) {
        initImage(g);

        // draw player
        player.drawPlayer(g);

        Iterator<Enemy> enemyList = enemies.iterator();
        while (enemyList.hasNext()) {
            Enemy enemy = enemyList.next();
            enemy.draw(g);
            if (enemy.isCollidedWithShot(shots)) {
                enemyList.remove();
                Score += 10;
            }
            if (enemy.isCollidedWithPlayer(player)) {
                enemyList.remove();
                Window w = new Window();
                w.showEndC();
            }
            
            if (enemy.isShotCollidedWithPlayer(player)) {
                Window w = new Window();
                w.showEndC();
            }
        }
        

        

        Iterator<Item> itemList = items.iterator();
        while (itemList.hasNext()) {
            Item item = itemList.next();
            item.draw(g);
            if (item.isCollidedWithPlayer(player)) {
                if (item.getType() == Item.COLOR_CHANGE) {
                    player.setColor(new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256)));
                } else if (item.getType() == Item.SPEED_UP) {
                    player.increaseSpeedBoost();
                }
                itemList.remove();
            }
        }
        

        // draw shots
        for (int i = 0; i < shots.length; i++) {
            if (shots[i] != null) {
                shots[i].drawShot(g);
            }
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + Score, 30, 40);
        
        if(Score == 100) {
        	Score = 0;
        	stopGame();
        	int result = JOptionPane.showConfirmDialog(null, "100점을 달성했습니다 !! "
        			+ "재시작하시겠습니까?", "restart", JOptionPane.YES_NO_OPTION);
        	if(result == JOptionPane.YES_OPTION) {
        		resetGame();
        		start();
        	}else {
        		Window window = new Window();
        		window.showEndC();
        	}
        }
    }
    
    public int getScore() {
    	return Score;
    }


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Window window = new Window();
		window.setLocationRelativeTo(null);
    }
}
