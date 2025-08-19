package com.lynx.canvas;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;

/* loaded from: classes8.dex */
public class SurfaceTextureWrapper {
    public Surface mSurface;
    public SurfaceTexture mSurfaceTexture;

    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTexture;
    }

    public Surface getSurface() {
        if (this.mSurface == null) {
            this.mSurface = new Surface(this.mSurfaceTexture);
        }
        return this.mSurface;
    }

    public void release() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
        }
    }

    public double getTimestamp() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            long timestamp = surfaceTexture.getTimestamp();
            long jAbs = Math.abs(System.nanoTime() - timestamp);
            long jAbs2 = Math.abs(SystemClock.elapsedRealtimeNanos() - timestamp);
            return r4 - Math.min(Math.min(jAbs, jAbs2), Math.abs((SystemClock.uptimeMillis() * 1000000) - timestamp));
        }
        return 0.0d;
    }

    public float[] updateTexture() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
            float[] fArr = new float[16];
            this.mSurfaceTexture.getTransformMatrix(fArr);
            return fArr;
        }
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static SurfaceTextureWrapper create(int i, int i2, int i3) {
        return new SurfaceTextureWrapper(i, i2, i3);
    }

    public SurfaceTextureWrapper(int i, int i2, int i3) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(i);
        this.mSurfaceTexture = surfaceTexture;
        if (i2 > 0 && i3 > 0) {
            surfaceTexture.setDefaultBufferSize(i2, i3);
        }
    }
}
