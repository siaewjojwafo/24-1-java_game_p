package team5;

import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.ImageIcon;

public class Enemy {

    protected float x_pos; // 수정: private -> protected
    protected float y_pos; // 수정: private -> protected
    protected float delta_x;
    protected float delta_y;
    protected int max_x; // 수정: private -> protected
    protected int max_y; // 수정: private -> protected
    protected float delta_y_inc;
    private final int collision_distance = 10;
    private Shot shot;
    private ArrayList<Shot> enemyShots;
    private long lastShotTime;
    private long shotInterval;
    private Random random;
    private Image enemyImage;
    private Image shotImage;
    private int imageWidth; // 이미지 너비를 저장할 변수 추가
    private int imageHeight; // 이미지 높이를 저장할 변수 추가
    private int shotImageWidth; // 슛 이미지 너비를 저장할 변수 추가
    private int shotImageHeight;

    public Enemy(int x, int y, float delta_x, float delta_y, int max_x, int max_y, float delta_y_inc) {
        x_pos = x;
        y_pos = y;
        this.delta_x = delta_x;
        this.delta_y = delta_y;
        this.max_x = max_x;
        this.max_y = max_y;
        this.delta_y_inc = delta_y_inc;
        
        enemyShots = new ArrayList<>();
        random = new Random();
        lastShotTime = System.currentTimeMillis();
        shotInterval = getRandomShotInterval(); // 랜덤한 슛 발사 간격 설정
        
        String[] enemyImages = {
                "src/images/enemy.png",
                "src/images/enemy1.png",
                "src/images/enemy2.png",
                "src/images/enemy3.png",
                "src/images/enemy4.png"
        };
        
        int randomIndex = random.nextInt(enemyImages.length);
        enemyImage = new ImageIcon(enemyImages[randomIndex]).getImage();
        imageWidth = 50;  // 원하는 이미지 너비 설정
        imageHeight = 50;
        enemyImage = enemyImage.getScaledInstance(imageWidth, imageHeight, Image.SCALE_SMOOTH); // 이미지 크기 조절
        shotImage = new ImageIcon("src/images/shoot.PNG").getImage(); // 슛 이미지 로드
        shotImageWidth = 10;  // 원하는 슛 이미지 너비 설정
        shotImageHeight = 20; // 원하는 슛 이미지 높이 설정
        shotImage = shotImage.getScaledInstance(shotImageWidth, shotImageHeight, Image.SCALE_SMOOTH); // 슛 이미지 크기 조절
    }

    public void move() {
        x_pos += delta_x;
        y_pos += delta_y;

        if (x_pos < 0) {
            x_pos = 0;
            delta_x = -delta_x;
        } else if (x_pos > max_x) {
            x_pos = max_x;
            delta_x = -delta_x;
        }
        if (y_pos < 0) {
            y_pos = max_y;
            delta_y += delta_y_inc;
        }

        // 주기적으로 슛 발사
        if (System.currentTimeMillis() - lastShotTime > shotInterval) {
            shoot();
            lastShotTime = System.currentTimeMillis();
            shotInterval = getRandomShotInterval(); // 다음 슛 발사 간격 설정
        }

        // 생성된 슛이 있으면 이동
        for (Shot shot : enemyShots) {
            shot.moveShot();
            if (shot.getY() > max_y) {
                shot.collided(); // 화면을 벗어나면 슛 제거
            }
        }

        // 삭제된 슛 제거
        enemyShots.removeIf(shot -> !shot.isAlive());
    }

    // 에너미 위치에서 슛 생성
    private void shoot() {
        int shotX = (int) x_pos; // 에너미의 x 좌표
        int shotY = (int) y_pos; // 에너미의 y 좌표

        shot = new Shot(shotX, shotY, 0, 2);
        enemyShots.add(shot);
    }

    // 랜덤한 슛 발사 간격 설정
    private long getRandomShotInterval() {
        return random.nextInt(3000) + 1000; // 1초에서 4초 사이의 랜덤한 값 설정
    }

    public boolean isCollidedWithShot(Shot[] shots) {
        for (Shot shot : shots) {
            if (shot == null) {
                continue;
            }
            if (-collision_distance <= (y_pos - shot.getY()) && (y_pos - shot.getY() <= collision_distance)) {
                if (-collision_distance <= (x_pos - shot.getX()) && (x_pos - shot.getX() <= collision_distance)) {
                    // 충돌 발생
                    shot.collided();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isCollidedWithPlayer(Player player) {
        if (-collision_distance <= (y_pos - player.getY()) && (y_pos - player.getY() <= collision_distance)) {
            if (-collision_distance <= (x_pos - player.getX()) && (x_pos - player.getX() <= collision_distance)) {
                // 충돌 발생
                return true;
            }
        }
        return false;
    }

    public boolean isShotCollidedWithPlayer(Player player) {
        for (Shot shot : enemyShots) {
            if (shot == null) continue;
            if (-collision_distance <= (shot.getY() - player.getY()) && (shot.getY() - player.getY() <= collision_distance)) {
                if (-collision_distance <= (shot.getX() - player.getX()) && (shot.getX() - player.getX() <= collision_distance)) {
                    // 충돌 발생
                    shot.collided();
                    return true;
                }
            }
        }
        return false;
    }

    public void draw(Graphics g) {
        g.drawImage(enemyImage, (int) x_pos - imageWidth / 2, (int) y_pos - imageHeight / 2, null); // 조정된 크기의 이미지를 그리기

        if (shot != null) {
            g.drawImage(shotImage, shot.getX() - shotImageWidth / 2, shot.getY() - shotImageHeight / 2, null);
        }
    }
}

