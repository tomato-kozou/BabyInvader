package com.tomato_kozou.babyinvader;

import android.util.Log;

public class L {
    // ★定数化：本番環境ではログを出さない設定にするためのフラグ
    private static final boolean IS_DEBUG = true;
    private static final String DEFAULT_TAG = "MY_LOG";

    public static void d(String message) {
        if (!IS_DEBUG) return; // デバッグモードでなければ即終了

        // スタックトレースから呼び出し情報を取得
        StackTraceElement[] elements = Thread.currentThread().getStackTrace();

        // 0: getStackTrace, 1: d(L.java), 2: 呼び出し元(GameView.javaなど)
        // ※Android Studioのバージョン等により深度が変わる場合があるので、念のためチェック
        if (elements.length < 4) return;
        StackTraceElement e = elements[3];

        String className = e.getFileName().replace(".java", "");
        String methodName = e.getMethodName();
        int lineNumber = e.getLineNumber();

        String logMessage = String.format("[%s.%s():%d] %s", className, methodName, lineNumber, message);

        Log.d(DEFAULT_TAG, logMessage);
    }
}