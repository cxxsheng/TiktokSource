package com.ss.android.vesdk;

import X.C1764860vuz;
import X.C1765120vvP;
import X.C1783840wPb;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TELogcat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class TextureHolder {
    public int LIZ;
    public SurfaceTexture LIZIZ;
    public boolean LIZJ;
    public int LIZLLL = -1;

    public final void LIZLLL() {
        if (this.LIZLLL == 0) {
            this.LIZLLL = 1;
            if (Build.VERSION.SDK_INT >= 26 && this.LIZIZ.isReleased()) {
                return;
            }
            this.LIZIZ.detachFromGLContext();
        }
    }

    public final void LIZ() {
        if (1 == this.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachToGLContext, texture id = ");
            sb.append(this.LIZ);
            C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
            this.LIZIZ.attachToGLContext(this.LIZ);
            this.LIZLLL = 0;
        }
    }

    public final boolean LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createOESTextureIfNeed, mSurfaceTextureStatus = ");
        sb.append(this.LIZLLL);
        sb.append(", mSurfaceTextureID = ");
        sb.append(this.LIZ);
        C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
        if (this.LIZLLL == 1 && this.LIZ == 0) {
            this.LIZ = C1783840wPb.LIZ();
            return true;
        }
        return false;
    }

    public final double LJ() {
        if (this.LIZIZ == null) {
            return -1.0d;
        }
        long jAbs = Math.abs(System.nanoTime() - this.LIZIZ.getTimestamp());
        long jAbs2 = Math.abs(SystemClock.elapsedRealtimeNanos() - this.LIZIZ.getTimestamp());
        return (r4 - Math.min(Math.min(jAbs, jAbs2), Math.abs((SystemClock.uptimeMillis() * 1000000) - this.LIZIZ.getTimestamp()))) / 1000000.0d;
    }

    public final void LJI() {
        if (this.LIZJ || this.LIZLLL == 1) {
            try {
                try {
                    LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.TextureHolder", "utex2im", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL = 0;
                    if ((C1765120vvP.LIZIZ & 2) != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C1765120vvP.LIZ);
                        sb.append("TextureHolder");
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("attachToGLContext, exception occurred.");
                        sb2.append("\n***StackTrace***\n");
                        sb2.append(Log.getStackTraceString(e));
                        TELogcat.Log((byte) 2, strRelease, StringBuilderCache.release(sb2));
                    }
                    if (this.LIZJ) {
                    }
                }
            } finally {
                if (this.LIZJ) {
                    this.LIZJ = false;
                }
            }
        }
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    public final synchronized void LIZJ(boolean z) {
        if (!z) {
            this.LIZ = C1783840wPb.LIZ();
            this.LIZIZ = new C1764860vuz(this.LIZ);
            this.LIZLLL = 0;
        } else {
            this.LIZ = 0;
            if (Build.VERSION.SDK_INT >= 26) {
                this.LIZIZ = new C1764860vuz();
            } else {
                C1764860vuz c1764860vuz = new C1764860vuz(0);
                this.LIZIZ = c1764860vuz;
                c1764860vuz.detachFromGLContext();
            }
            this.LIZLLL = 1;
        }
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this.LIZIZ, new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0vuy
            public DelegateOnFrameAvailableListener _d_p;

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                this.a.getClass();
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createSurfaceTexture SurfaceTextureID = ");
        sb.append(this.LIZ);
        sb.append(", detachSurfaceTexture = ");
        sb.append(z);
        C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
    }

    public final void LJFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy, canRelease = ");
        sb.append(z);
        C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
        if (this.LIZIZ != null) {
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDestroy, release SurfaceTexture, mSurfaceTexture = ");
                sb2.append(this.LIZIZ);
                C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb2));
                this.LIZIZ.release();
            }
            this.LIZIZ = null;
            this.LIZLLL = -1;
        }
        int i = this.LIZ;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.LIZ = 0;
        }
    }
}
