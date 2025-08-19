package com.ss.android.vesdk.video;

import O.O;
import X.C1763750vtC;
import X.C1764030vte;
import X.C1764060vth;
import X.C1765120vvP;
import X.C1783840wPb;
import X.InterfaceC1764050vtg;
import android.graphics.SurfaceTexture;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraFrameSetting;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.TextureHolder;
import com.ss.android.vesdk.frame.TETextureCapturePipeline;
import com.ss.android.vesdk.video.TEVideoDataInterface;

/* loaded from: classes30.dex */
public class TEVideoDataInterface {
    public TECameraFrameSetting mCameraFrameSetting;
    public C1764030vte mCapturePipeline;
    public C1763750vtC<C1764030vte> mCapturePipelines;
    public long mHandler;
    public SurfaceTexture mSurfaceTexture;
    public TextureHolder mTextureHolder;

    private native void nativeCameraParam(long j, TECameraFrameSetting tECameraFrameSetting);

    private native long nativeCreateVideoDataInterface();

    private native void nativeInit(long j);

    private native void nativeReleaseVideoDataInterface(long j);

    public native void nativeNotifyFrameAvailable(long j);

    static {
        TENativeLibsLoader.loadLibrary();
    }

    public TEVideoDataInterface() {
        this.mTextureHolder = new TextureHolder();
        this.mCapturePipelines = new C1763750vtC<>();
        this.mHandler = nativeCreateVideoDataInterface();
    }

    public long getTexImageTimeDelay() {
        return (long) (((System.nanoTime() / 1000000.0d) - this.mTextureHolder.LJ()) * 1000.0d);
    }

    public void destroy() {
        try {
            this.mTextureHolder.LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vi.TEVideoDataInterface", "des", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ("TEVideoDataInterface", O.C("detachFromGLContext error: ", e.getMessage()));
        }
        this.mTextureHolder.LJFF(true);
        long j = this.mHandler;
        if (j != 0) {
            nativeReleaseVideoDataInterface(j);
            this.mHandler = 0L;
        }
    }

    public void onGLEnvInited() {
        TextureHolder textureHolder = this.mTextureHolder;
        textureHolder.getClass();
        textureHolder.LIZ = C1783840wPb.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createOESTexture mSurfaceTextureID = ");
        sb.append(textureHolder.LIZ);
        C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
    }

    public void getNextFrame() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        TextureHolder textureHolder = this.mTextureHolder;
        SurfaceTexture surfaceTexture2 = textureHolder.LIZIZ;
        if (surfaceTexture != surfaceTexture2) {
            if (surfaceTexture2 != null) {
                try {
                    textureHolder.LIZLLL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.vi.TEVideoDataInterface", "getNextFrame", "java/lang/Exception", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("TEVideoDataInterface", "detachFromGLContext error: " + e.getMessage());
                }
            }
            this.mTextureHolder.LIZIZ = this.mSurfaceTexture;
        }
        try {
            TETextureCapturePipeline tETextureCapturePipeline = (TETextureCapturePipeline) this.mCapturePipeline;
            TextureHolder textureHolder2 = this.mTextureHolder;
            tETextureCapturePipeline.LJI = textureHolder2.LIZ;
            textureHolder2.LIZ();
            this.mTextureHolder.LJI();
            C1765120vvP.LIZ("TEVideoDataInterface", "timestamp = " + this.mTextureHolder.LJ());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.vi.TEVideoDataInterface", "getNextFrame", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZJ("TEVideoDataInterface", "updateTexImage error: " + e2.getMessage());
        }
    }

    public void setCapturePipeline(C1764030vte c1764030vte) {
        this.mCapturePipeline = c1764030vte;
        c1764030vte.LIZJ = new InterfaceC1764050vtg() { // from class: X.0vtd
            @Override // X.InterfaceC1764050vtg
            public final void LJII(TEFrameSizei tEFrameSizei) {
            }

            @Override // X.InterfaceC1767590vzO
            public final void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
                this.a.mSurfaceTexture = surfaceTexture;
            }

            @Override // X.InterfaceC1764050vtg, X.InterfaceC1767590vzO
            public final void onFrameCaptured(TECameraFrame tECameraFrame) {
                tECameraFrame.LJFF(this.a.mTextureHolder.LIZ, 0, null, TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES, 0);
                this.a.setCameraParams(tECameraFrame);
                TEVideoDataInterface tEVideoDataInterface = this.a;
                tEVideoDataInterface.nativeNotifyFrameAvailable(tEVideoDataInterface.mHandler);
            }
        };
    }

    public TEVideoDataInterface(long j) {
        this.mTextureHolder = new TextureHolder();
        this.mCapturePipelines = new C1763750vtC<>();
        this.mHandler = j;
        nativeInit(j);
    }

    public void setCameraParams(TECameraFrame tECameraFrame) {
        C1764060vth c1764060vth = tECameraFrame.LJII;
        int i = c1764060vth.LIZLLL;
        if (c1764060vth.LIZIZ == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES) {
            int i2 = this.mTextureHolder.LIZ;
            TEFrameSizei tEFrameSizei = c1764060vth.LIZ;
            this.mCameraFrameSetting = new TECameraFrameSetting(i2, 0, tEFrameSizei.a, tEFrameSizei.b, i, tECameraFrame.LIZIZ(), 0, tECameraFrame.LJII.LIZIZ.ordinal(), 0);
        }
        long j = this.mHandler;
        if (j != 0) {
            nativeCameraParam(j, this.mCameraFrameSetting);
        }
    }
}
