package com.tt.miniapp;

/* loaded from: classes4.dex */
public interface ISizeDetect {

    public interface WindowSizeChangeListener {
        void onWindowSizeChange(int i, int i2);
    }

    void setWindowSizeListener(WindowSizeChangeListener windowSizeChangeListener);
}
