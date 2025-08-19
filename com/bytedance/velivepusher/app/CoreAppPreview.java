package com.bytedance.velivepusher.app;

import X.C2386051ILw;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.view.Surface;

/* loaded from: classes25.dex */
public interface CoreAppPreview {

    public interface CoreAppPreviewExternalProcessor {
        int LIZ(int i, float[] fArr);
    }

    void enableMirror(boolean z, boolean z2);

    int getOesTex();

    SurfaceTexture getOffScreenSurface();

    float getPreviewFps();

    VeLiveVideoEffectManagerExt getVideoEffectManager();

    void pause();

    void release();

    void resume();

    void setCropAndDisplayRect(RectF rectF, RectF rectF2);

    void setDisplay(Surface surface, int i, int i2);

    void setExternalProcessor(CoreAppPreviewExternalProcessor coreAppPreviewExternalProcessor);

    void setOutputs(int i, int i2, int i3);

    void updateSurfaceResolution(SurfaceTexture surfaceTexture, int i, int i2);

    public static class Builder {
        public EGLContext LIZ;
        public final int LIZIZ = 1080;
        public final int LIZJ = 1920;
        public final boolean LIZLLL = true;
        public final boolean LJ = true;

        public Builder setContext(Context context) {
            return this;
        }

        public CoreAppPreview build() {
            if (this.LIZLLL) {
                return new C2386051ILw(this);
            }
            return new CoreAppPreviewImpl(this);
        }

        public Builder setGLContext(EGLContext eGLContext) {
            this.LIZ = eGLContext;
            return this;
        }
    }
}
