package com.tomato_kozou.babyinvader;

import android.widget.FrameLayout;
import android.widget.ImageView;

public class Enemy extends GameObject {
    // --- 定数化（マジックナンバーの排除） ---
    private static final int BOSS_SPEED = 10;
    private static final float BOSS_Y_LIMIT_RATIO = 0.3f; // 画面高さの30%
    private static final int INITIAL_Y = -100;

    private float speed;
    private int hp = 1;
    private boolean isBoss = false;
    private int screenWidth;
    private int screenHeight;
    private int direction = 1; // 1: 右, -1: 左

    public Enemy(ImageView imageView) {
        super(imageView);
        this.y = INITIAL_Y;
        this.speed = 0;
    }

    public float getEnemyPositionY() {
        return this.y;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    @Override
    public void move() {
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) this.imageView.getLayoutParams();

        if (this.isBoss) {
            moveBoss(params);
        } else {
            moveNormal(params);
        }

        imageView.setLayoutParams(params);
    }

    private void moveBoss(FrameLayout.LayoutParams params) {
        // 横往復移動
        this.x += BOSS_SPEED * this.direction;

        // 画面端で反転
        float maxRight = screenWidth - imageView.getWidth();
        if (this.x < 0) {
            this.x = 0;
            this.direction = 1;
        } else if (this.x > maxRight) {
            this.x = maxRight;
            this.direction = -1;
        }
        params.leftMargin = (int) this.x;

        // 縦位置は固定（必要に応じて調整）
        params.topMargin = (int) this.y;
    }

    private void moveNormal(FrameLayout.LayoutParams params) {
        this.y += speed;
        params.topMargin = (int) this.y;
    }

    // --- Getter/Setter ---
    public boolean isBoss() { return this.isBoss; }
    public void setBoss(boolean isBoss) { this.isBoss = isBoss; }
    public int getHp() { return this.hp; }
    public void setHp(int hp) { this.hp = hp; }
    public void takeDamage(int damage) { this.hp = Math.max(0, this.hp - damage); }
    public boolean isDead() { return this.hp <= 0; }
    public void setScreenWidth(int screenWidth) { this.screenWidth = screenWidth; }
    public void setScreenHeight(int screenHeight) { this.screenHeight = screenHeight; }
}