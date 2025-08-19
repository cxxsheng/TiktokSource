package com.lynx.animax.ui;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.lynx.animax.FirstFrameAwareSurfaceTexture;

/* loaded from: classes48.dex */
public class AnimaXSurfaceDrawable {
    public final Surface LIZ;
    public final SurfaceTexture LIZIZ;
    public final DrawableType LIZJ = DrawableType.TextureView;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    /* loaded from: classes36.dex */
    public enum DrawableType {
        TextureView,
        SurfaceView,
        Invalid
    }

    public int getHeight() {
        return this.LJ;
    }

    public Surface getSurface() {
        return this.LIZ;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.LIZIZ;
    }

    public int getWidth() {
        return this.LIZLLL;
    }

    public boolean isAntiAliasingEnabled() {
        return this.LJFF;
    }

    public boolean isAutoDestroyEGLContextEnabled() {
        return this.LJIIIZ;
    }

    public boolean isDynamicPipelineEnabled() {
        return this.LJII;
    }

    public boolean isPlatformSurfaceInitiallyInvalid() {
        return this.LJIIIIZZ;
    }

    public boolean isSoftwareRenderEnabled() {
        return this.LJI;
    }

    private long getTypeIndex() {
        return this.LIZJ.ordinal();
    }

    public boolean isTextureFirstFrameAware() {
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture == null) {
            return false;
        }
        return surfaceTexture instanceof FirstFrameAwareSurfaceTexture;
    }

    public AnimaXSurfaceDrawable(Surface surface, FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture, int i, int i2) {
        this.LIZ = surface;
        this.LIZIZ = firstFrameAwareSurfaceTexture;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
