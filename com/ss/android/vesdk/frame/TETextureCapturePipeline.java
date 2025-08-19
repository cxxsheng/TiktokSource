package com.ss.android.vesdk.frame;

import X.C1764030vte;
import X.InterfaceC1765820vwX;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;

/* loaded from: classes30.dex */
public final class TETextureCapturePipeline extends C1764030vte {
    public int LJI;
    public SurfaceTexture LJII;
    public final Surface LJIIIIZZ;
    public final SURFACE_OPERATION LJIIIZ;

    public enum SURFACE_OPERATION {
        NONE,
        ADD_SURFACE,
        CHANGE_SURFACE,
        REMOVE_SURFACE,
        ADD_SURFACE_TEXTURE,
        REMOVE_SURFACE_TEXTURE,
        SURFACETEXTUREID
    }

    @Override // X.C1764030vte
    public final SurfaceTexture LIZ() {
        return this.LJII;
    }

    @Override // X.C1764030vte
    public final boolean LIZIZ() {
        return super.LIZIZ();
    }

    @Override // X.C1764030vte
    public final void LIZJ(SurfaceTexture surfaceTexture) {
        this.LJII = surfaceTexture;
    }

    public TETextureCapturePipeline(int i, SurfaceTexture surfaceTexture, Surface surface, SURFACE_OPERATION surface_operation) {
        super(TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES, surfaceTexture);
        this.LJIIIZ = SURFACE_OPERATION.NONE;
        this.LJI = i;
        this.LJII = surfaceTexture;
        this.LJIIIIZZ = surface;
        this.LJIIIZ = surface_operation;
    }

    public TETextureCapturePipeline(int i, SurfaceTexture surfaceTexture, TEFrameSizei tEFrameSizei, InterfaceC1765820vwX interfaceC1765820vwX, boolean z) {
        super(TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES, tEFrameSizei, interfaceC1765820vwX, z, surfaceTexture);
        this.LJIIIZ = SURFACE_OPERATION.NONE;
        this.LJI = i;
        this.LJII = surfaceTexture;
    }
}
