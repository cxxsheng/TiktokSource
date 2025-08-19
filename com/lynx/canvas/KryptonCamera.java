package com.lynx.canvas;

import X.C1765450vvw;
import android.graphics.SurfaceTexture;

/* loaded from: classes30.dex */
public interface KryptonCamera {

    public static class Config {
        public String LIZ;
        public C1765450vvw LIZIZ;
        public boolean LIZJ;
        public String faceMode;
        public String resolution;
    }

    void focus();

    int getHeight();

    int getWidth();

    void pause();

    void play();

    void release();

    boolean requestWithConfig(Config config);

    void setupPreviewTexture(SurfaceTexture surfaceTexture);
}
