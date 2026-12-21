package com.tomato_kozou.babyinvader;

import android.widget.ImageView;

public abstract class GameObject {
    protected ImageView imageView;
    protected float x, y;

    public GameObject(ImageView imageView) {
        this.imageView = imageView;
        // 初期座標をImageViewの現在位置から取得して同期させる
        this.x = imageView.getTranslationX();
        this.y = imageView.getTranslationY();
    }

    // 抽象メソッド（引数なしで呼ぶのがきれい）
    public abstract void move();

    // ★追加：外から位置を取得するためのGetter（カプセル化）
    public float getX() { return x; }
    public float getY() { return y; }

    // ★追加：ImageViewへのアクセスを制限するなら、ここで公開するか検討する
    public ImageView getImageView() { return imageView; }
}