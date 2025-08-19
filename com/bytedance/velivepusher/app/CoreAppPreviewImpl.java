package com.bytedance.velivepusher.app;

import X.C1IM7;
import X.C2268691DkG;
import Y.ACallableS422S0100000_35;
import android.content.res.AssetManager;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.Matrix;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.view.Surface;
import com.bytedance.velivepusher.app.CoreAppPreview;
import com.bytedance.velivepusher.app.CoreAppPreviewImpl;
import com.bytedance.velivepusher.app.LiveCoreApp;
import com.bytedance.velivepusher.core.CoreExternalProcessor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes49.dex */
public class CoreAppPreviewImpl implements CoreAppPreview, C1IM7 {
    public Surface LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public VeLiveVideoEffectManagerExt LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public SurfaceTexture LJIIJ;
    public final EGLContext LJIIJJI;
    public Handler LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public final boolean LJIILL;
    public CoreAppPreview.CoreAppPreviewExternalProcessor LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public final int LJIL;
    public final int LJJ;
    public RectF LJJI;
    public RectF LJJIFFI;
    public boolean LJJIIJ;
    public int LJJIIJZLJL;
    public final long LIZ = nativeCreate();
    public final float[] LJJII = new float[16];
    public final float[] LJJIII = new float[16];

    public static native long nativeCreate();

    public static native long nativeCreateGLEffectElement(long j, Object obj, Object obj2, AssetManager assetManager, String str, String str2, String str3, int i, int i2, boolean z);

    public static native long nativeCreateGLSurfaceRenderElement(long j, Surface surface, int i, int i2, boolean z);

    public static native long nativeCreateGLSurfaceTextureHolder(long j, int i, int i2, EGLContext eGLContext, long j2);

    public static native long nativeCreateTextureConverterElement(long j, int i, int i2);

    public static native void nativeDestroy(long j);

    public static native long nativeLinkElement(long j, long j2, long j3);

    public static native void nativeSetRenderSurface(long j, long j2, Surface surface, int i, int i2);

    public static native void nativeStart(long j);

    public static native void nativeStop(long j);

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public final int getOesTex() {
        return this.LJJIIJZLJL;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void pause() {
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        nativeStop(this.LIZ);
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void resume() {
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        nativeStart(this.LIZ);
    }

    public void LIZJ() {
        nativeLinkElement(this.LIZ, this.LJI, this.LJII);
        nativeLinkElement(this.LIZ, this.LJII, this.LJIIIIZZ);
        nativeLinkElement(this.LIZ, this.LJIIIIZZ, this.LJIIIZ);
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public final float getPreviewFps() {
        if (this.LJI > 0) {
            return LiveCoreApp.nativeGetIntProp(r3, "FPS");
        }
        return -1.0f;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public VeLiveVideoEffectManagerExt getVideoEffectManager() {
        if (this.LJFF == null) {
            getOffScreenSurface();
            this.LJFF = new VeLiveVideoEffectManagerImpl(this, this.LIZ);
        }
        return this.LJFF;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public SurfaceTexture getOffScreenSurface() {
        if (this.LJI <= 0) {
            long j = this.LIZ;
            int i = this.LJIL;
            int i2 = this.LJJ;
            EGLContext eGLContext = this.LJIIJJI;
            long jNativeCreateGLSurfaceTextureHolder = nativeCreateGLSurfaceTextureHolder(j, i, i2, eGLContext, eGLContext.getNativeHandle());
            Object objNativeGetObjectProp = LiveCoreApp.nativeGetObjectProp(jNativeCreateGLSurfaceTextureHolder, "SURFACE_TEXTURE");
            if (objNativeGetObjectProp instanceof SurfaceTexture) {
                this.LJIIJ = (SurfaceTexture) objNativeGetObjectProp;
            }
            Object objNativeGetObjectProp2 = LiveCoreApp.nativeGetObjectProp(jNativeCreateGLSurfaceTextureHolder, "GL_HANDLER");
            if (objNativeGetObjectProp2 instanceof Handler) {
                this.LJIIL = (Handler) objNativeGetObjectProp2;
            }
            this.LJJIIJZLJL = LiveCoreApp.nativeGetIntProp(jNativeCreateGLSurfaceTextureHolder, "OES_TEX");
            this.LJI = jNativeCreateGLSurfaceTextureHolder;
        }
        return this.LJIIJ;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public synchronized void release() {
        this.LIZJ = false;
        this.LJIILLIIL = null;
        long j = this.LJI;
        if (j > 0) {
            LiveCoreApp.nativeReleaseObject(j);
            this.LJI = 0L;
        }
        long j2 = this.LJII;
        if (j2 > 0) {
            LiveCoreApp.nativeReleaseObject(j2);
            this.LJII = 0L;
        }
        long j3 = this.LJIIIIZZ;
        if (j3 > 0) {
            LiveCoreApp.nativeReleaseObject(j3);
            this.LJIIIIZZ = 0L;
            this.LJFF.release();
            this.LJFF = null;
        }
        long j4 = this.LJIIIZ;
        if (j4 > 0) {
            nativeSetRenderSurface(this.LIZ, j4, null, 0, 0);
            LiveCoreApp.nativeReleaseObject(this.LJIIIZ);
            this.LJIIIZ = 0L;
        }
        nativeDestroy(this.LIZ);
    }

    public final void LIZIZ() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        if (this.LJJIIJ) {
            this.LJJIIJ = false;
            RectF rectF = this.LJJIFFI;
            float f12 = 1.0f;
            if (rectF == null && this.LJJI == null) {
                int i = this.LJIIZILJ;
                int i2 = this.LJIJ;
                Matrix.setIdentityM(this.LJJII, 0);
                Matrix.setIdentityM(this.LJJIII, 0);
                boolean z = this.LIZLLL;
                boolean z2 = !this.LJ;
                int i3 = this.LJIJJ;
                int i4 = this.LJIJJLI;
                float[] fArr = this.LJJIII;
                float f13 = i / i2;
                float f14 = i3 / i4;
                if (f13 < f14) {
                    f10 = f14 / f13;
                    f9 = 1.0f;
                } else {
                    f9 = f13 / f14;
                    f10 = 1.0f;
                }
                float f15 = -1.0f;
                if (z) {
                    f11 = -1.0f;
                } else {
                    f11 = 1.0f;
                }
                Matrix.scaleM(fArr, 0, f9 * f11, 1.0f, 1.0f);
                if (!z2) {
                    f15 = 1.0f;
                }
                Matrix.scaleM(fArr, 0, 1.0f, f10 * f15, 1.0f);
            } else {
                int i5 = this.LJIIZILJ;
                int i6 = this.LJIJ;
                if (rectF != null) {
                    f = rectF.left;
                    f2 = rectF.right;
                    f3 = rectF.bottom;
                } else {
                    f = 0.0f;
                    f2 = 1.0f;
                    f3 = 1.0f;
                }
                float f16 = 1.0f - f3;
                if (rectF != null) {
                    f4 = rectF.top;
                } else {
                    f4 = 0.0f;
                }
                float f17 = 1.0f - f4;
                float f18 = f2 - f;
                float f19 = f17 - f16;
                float f20 = i5;
                int i7 = ((((int) (f18 * f20)) + 1) / 2) * 2;
                float f21 = i6;
                int i8 = ((((int) (f19 * f21)) + 1) / 2) * 2;
                RectF rectF2 = this.LJJI;
                if (rectF2 != null) {
                    f5 = rectF2.left;
                    f12 = rectF2.right;
                    f6 = rectF2.top;
                    f7 = rectF2.bottom;
                } else {
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 1.0f;
                }
                float f22 = f12 - f5;
                float f23 = f7 - f6;
                float f24 = i7;
                float f25 = i8;
                if ((((((int) (this.LJIJJ * f22)) + 1) / 2) * 2) / (((((int) (this.LJIJJLI * f23)) + 1) / 2) * 2) < f24 / f25) {
                    float f26 = ((f24 - (((((i8 * r13) / r12) + 1) / 2) * 2)) / 2.0f) / f20;
                    f += f26;
                    f8 = (f2 - f26) - f;
                } else {
                    float f27 = ((f25 - (((((i7 * r12) / r13) + 1) / 2) * 2)) / 2.0f) / f21;
                    f16 += f27;
                    f19 = (f17 - f27) - f16;
                    f8 = f18;
                }
                Matrix.setIdentityM(this.LJJII, 0);
                Matrix.translateM(this.LJJII, 0, f, f16, 0.0f);
                Matrix.scaleM(this.LJJII, 0, f8, f19, 1.0f);
                if (this.LIZLLL) {
                    f22 = -f22;
                }
                if (!this.LJ) {
                    f23 = -f23;
                }
                Matrix.setIdentityM(this.LJJIII, 0);
                Matrix.scaleM(this.LJJIII, 0, f22, f23, 1.0f);
                Matrix.translateM(this.LJJIII, 0, ((f12 + f5) - 1.0f) / f22, ((1.0f - f7) - f6) / f23, 0.0f);
            }
            long j = this.LJIIIIZZ;
            if (j > 0) {
                LiveCoreApp.nativeSetIntProp(j, "OUTPUT_WIDTH", this.LJIIZILJ);
                LiveCoreApp.nativeSetIntProp(this.LJIIIIZZ, "OUTPUT_HEIGHT", this.LJIJ);
            }
            long j2 = this.LJIIIZ;
            if (j2 > 0) {
                LiveCoreApp.nativeSetIntProp(j2, "OUTPUT_WIDTH", this.LJIJJ);
                LiveCoreApp.nativeSetIntProp(this.LJIIIZ, "OUTPUT_HEIGHT", this.LJIJJLI);
                LiveCoreApp.nativeSetFloatArrayProp(this.LJIIIZ, "TEX_MATRIX", this.LJJII, 16);
                LiveCoreApp.nativeSetFloatArrayProp(this.LJIIIZ, "PRJ_MATRIX", this.LJJIII, 16);
            }
        }
    }

    public CoreAppPreviewImpl(CoreAppPreview.Builder builder) {
        this.LJIL = builder.LIZIZ;
        this.LJJ = builder.LIZJ;
        this.LJIIJJI = builder.LIZ;
        this.LJIILL = builder.LJ;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void setExternalProcessor(CoreAppPreview.CoreAppPreviewExternalProcessor coreAppPreviewExternalProcessor) {
        if (coreAppPreviewExternalProcessor != null) {
            Object objNativeGetObjectProp = LiveCoreApp.nativeGetObjectProp(this.LJII, "EXTERNAL_PROCESSOR");
            if (objNativeGetObjectProp instanceof CoreExternalProcessor) {
                ((CoreExternalProcessor) objNativeGetObjectProp).setGLTextureExternalProcessor(this);
                this.LJIILLIIL = coreAppPreviewExternalProcessor;
                LiveCoreApp.nativeSetIntProp(this.LJII, "USE_EXTERNAL_PROCESS", 1);
                return;
            }
            return;
        }
        this.LJIILLIIL = null;
        LiveCoreApp.nativeSetIntProp(this.LJII, "USE_EXTERNAL_PROCESS", 0);
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public final void enableMirror(boolean z, boolean z2) {
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJJIIJ = true;
        LIZIZ();
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        this.LJJIFFI = rectF;
        this.LJJI = rectF2;
        this.LJJIIJ = true;
        LIZIZ();
    }

    @Override // X.C1IM7
    public final int LIZ(int i, float[] fArr, boolean z) {
        CoreAppPreview.CoreAppPreviewExternalProcessor coreAppPreviewExternalProcessor = this.LJIILLIIL;
        if (coreAppPreviewExternalProcessor != null) {
            return coreAppPreviewExternalProcessor.LIZ(i, fArr);
        }
        return -1;
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void updateSurfaceResolution(SurfaceTexture surfaceTexture, final int i, final int i2) {
        if (this.LJIILIIL != i || this.LJIILJJIL != i2) {
            long j = this.LJI;
            if (j > 0 && surfaceTexture == this.LJIIJ) {
                C2268691DkG.LIZ(this.LJIIL, new ACallableS422S0100000_35(new Runnable() { // from class: X.1ILx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CoreAppPreviewImpl coreAppPreviewImpl = this.c;
                        int i3 = i;
                        int i4 = i2;
                        coreAppPreviewImpl.LJIILIIL = i3;
                        coreAppPreviewImpl.LJIILJJIL = i4;
                        LiveCoreApp.nativeSetIntProp(coreAppPreviewImpl.LJI, "OUTPUT_WIDTH", i3);
                        LiveCoreApp.nativeSetIntProp(coreAppPreviewImpl.LJI, "OUTPUT_HEIGHT", i4);
                    }
                }, 17));
                return;
            }
            this.LJIILIIL = i;
            this.LJIILJJIL = i2;
            LiveCoreApp.nativeSetIntProp(j, "OUTPUT_WIDTH", i);
            LiveCoreApp.nativeSetIntProp(this.LJI, "OUTPUT_HEIGHT", i2);
        }
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void setDisplay(Surface surface, int i, int i2) {
        if (surface != null && this.LJIIIZ <= 0) {
            this.LJIIIZ = nativeCreateGLSurfaceRenderElement(this.LIZ, surface, i, i2, this.LJIILL);
            if (this.LJIIIIZZ == 0) {
                throw new AndroidRuntimeException("BUG");
            }
        }
        if (this.LIZIZ != surface || this.LJIJJ != i || this.LJIJJLI != i2) {
            this.LJIJJ = i;
            this.LJIJJLI = i2;
            this.LJJIIJ = true;
            this.LIZIZ = surface;
            long j = this.LJIIIZ;
            if (j != 0) {
                nativeSetRenderSurface(this.LIZ, j, surface, i, i2);
            }
        }
        LIZIZ();
        LIZJ();
        resume();
    }

    @Override // com.bytedance.velivepusher.app.CoreAppPreview
    public void setOutputs(int i, int i2, int i3) {
        if (i > 0 && i2 > 0) {
            if (this.LJII <= 0) {
                this.LJII = nativeCreateTextureConverterElement(this.LIZ, i, i2);
                this.LJIIZILJ = i;
                this.LJIJ = i2;
                this.LJJIIJ = true;
            }
            int i4 = this.LJIIZILJ;
            if (i4 != i || this.LJIJ != i2) {
                this.LJJIIJ = true;
            }
            if (i4 != i) {
                this.LJIIZILJ = i;
                LiveCoreApp.nativeSetIntProp(this.LJII, "OUTPUT_WIDTH", i);
            }
            if (this.LJIJ != i2) {
                this.LJIJ = i2;
                LiveCoreApp.nativeSetIntProp(this.LJII, "OUTPUT_HEIGHT", i2);
            }
            long j = this.LJI;
            if (j >= 0 && this.LJIJI != i3) {
                this.LJIJI = i3;
                LiveCoreApp.nativeSetIntProp(j, "INPUT_ROTATION", i3);
            }
            LIZIZ();
        }
    }
}
