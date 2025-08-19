package com.lynx.canvas;

import X.InterfaceC1757340vir;
import X.InterfaceC1769490w2S;
import X.TextureViewSurfaceTextureListenerC1778620wHB;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class SurfaceHolder implements InterfaceC1757340vir {
    public final FirstFrameAwareSurfaceTexture LIZ;
    public final Surface LIZIZ;
    public InterfaceC1769490w2S LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;

    public static native long nativeCreateGLSurface(Surface surface, SurfaceTexture surfaceTexture);

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstFrameAvailable mFirstFrameListener ");
        sb.append(this.LIZJ);
        KryptonLLog.i("KryptonSurfaceHolder", StringBuilderCache.release(sb));
        InterfaceC1769490w2S interfaceC1769490w2S = this.LIZJ;
        if (interfaceC1769490w2S != null) {
            ((TextureViewSurfaceTextureListenerC1778620wHB) interfaceC1769490w2S).LIZIZ();
        }
    }

    public SurfaceHolder(InterfaceC1769490w2S interfaceC1769490w2S) {
        FirstFrameAwareSurfaceTexture firstFrameAwareSurfaceTexture = new FirstFrameAwareSurfaceTexture();
        this.LIZ = firstFrameAwareSurfaceTexture;
        firstFrameAwareSurfaceTexture.detachFromGLContext();
        firstFrameAwareSurfaceTexture.a = this;
        if (firstFrameAwareSurfaceTexture.c) {
            LIZIZ();
        }
        Surface surface = new Surface(firstFrameAwareSurfaceTexture);
        this.LIZIZ = surface;
        this.LIZJ = interfaceC1769490w2S;
        this.LIZLLL = 1;
        this.LJ = 1;
        this.LJFF = nativeCreateGLSurface(surface, firstFrameAwareSurfaceTexture);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Created with surface texture ");
        sb.append(firstFrameAwareSurfaceTexture);
        KryptonLLog.i("KryptonSurfaceHolder", StringBuilderCache.release(sb));
    }

    public final void LIZ(TextureView textureView) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initTextureView with ");
        sb.append(textureView);
        KryptonLLog.i("KryptonSurfaceHolder", StringBuilderCache.release(sb));
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (this.LIZ.equals(surfaceTexture)) {
            return;
        }
        if (surfaceTexture != null) {
            KryptonLLog.i("KryptonSurfaceHolder", "Init TextureView but it has already another st.");
        }
        textureView.setSurfaceTexture(this.LIZ);
    }

    public final void LIZJ(int i, int i2) {
        if (this.LIZLLL == i && this.LJ == i2) {
            return;
        }
        if (i != 0 && i2 != 0) {
            this.LIZLLL = i;
            this.LJ = i2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureSizeChanged with invalid size ");
        sb.append(i);
        sb.append(" / ");
        sb.append(i2);
        KryptonLLog.w("KryptonSurfaceHolder", StringBuilderCache.release(sb));
    }
}
