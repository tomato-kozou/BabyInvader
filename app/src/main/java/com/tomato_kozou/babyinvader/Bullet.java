package com.tomato_kozou.babyinvader;

import android.widget.FrameLayout;
import android.widget.ImageView;

public class Bullet extends GameObject {
    // --- 定数化（マジックナンバーの排除） ---
    private static final int BULLET_SIZE = 50;         // 弾のサイズ
    private static final int PLAYER_SPEED = 20;        // 味方の弾の速度
    private static final int ENEMY_SPEED = 10;         // 敵の弾の速度

    private float x;
    private float y;
    private boolean isEnemyBullet;

    public Bullet(ImageView imageView, float startX, float startY) {
        super(imageView);
        this.x = startX;
        this.y = startY;

        // 初期画像の設定（デフォルトは味方の弾）
        this.imageView.setImageResource(R.drawable.bullet);

        // サイズ設定を定数で管理
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(BULLET_SIZE, BULLET_SIZE);
        this.imageView.setLayoutParams(params);

        // 初期位置の適用
        this.imageView.setTranslationX(this.x);
        this.imageView.setTranslationY(this.y);
    }

    @Override
    public void move() {
        // 定数を使った速度計算
        if (this.isEnemyBullet) {
            this.y += ENEMY_SPEED;
        } else {
            this.y -= PLAYER_SPEED;
        }
        this.imageView.setTranslationY(this.y);
    }

    public boolean getEnemyBullet() {
        return this.isEnemyBullet;
    }

    public void setEnemyBullet(boolean isEnemyBullet) {
        this.isEnemyBullet = isEnemyBullet;
        // 敵の弾なら画像を切り替える
        if (this.isEnemyBullet) {
            this.imageView.setImageResource(R.drawable.enemy_bullet);
        }
    }
}