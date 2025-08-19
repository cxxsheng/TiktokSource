package com.ss.android.vesdk.camera;

import X.C1762650vrQ;
import X.C1763750vtC;
import X.C1764030vte;
import X.C1764040vtf;
import X.C1764060vth;
import X.C1764070vti;
import X.C1764120vtn;
import X.C1765120vvP;
import X.C705560RfD;
import X.InterfaceC1763450vsi;
import X.InterfaceC1765820vwX;
import android.graphics.SurfaceTexture;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.medialib.camera.ImageFrame;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraFrameSetting;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.TextureHolder;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.camera.TECamera;
import com.ss.android.vesdk.frame.TETextureCapturePipeline;
import com.ss.android.vesdk.utils.TEFrameUtils;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes30.dex */
public class TECamera {
    public boolean isFirstOpen;
    public TECameraFrame mCameraFrame;
    public int mCameraFrameCount;
    public long mCameraFrameCurrentTime;
    public float mCameraFrameRate;
    public TECameraFrameSetting mCameraFrameSetting;
    public long mCameraFrameStartTime;
    public ICameraPreview mCameraPreview;
    public VECameraSettings mCameraSetting;
    public boolean mCanDropFrame;
    public InterfaceC1765820vwX mCaptureListener;
    public C1764030vte mCapturePipeline;
    public final C1763750vtC<C1764030vte> mCapturePipelines;
    public int mDropFrame;
    public boolean mEnableNotify;
    public volatile long mHandle;
    public boolean mHasFirstFrameCaptured;
    public InterfaceC1763450vsi mOnCameraInfoListener;
    public final TextureHolder mPicTextureHolder;
    public C1764030vte mPicturePipeline;
    public boolean mPreventTextureRender;
    public SurfaceTexture mSurfaceTexture;
    public final TextureHolder mTextureHolder;
    public int mUseFront;
    public boolean mbCanReleaseSurfaceTexture;
    public int originFacing;
    public int originFrameHeight;
    public int originFrameWidth;

    public enum DropFrameFlag {
        NoDrop,
        DropAndNotify,
        DropOnly
    }

    private native long nativeCameraCreate();

    private native void nativeCameraDestroy(long j);

    private native int nativeCameraParam(long j, TECameraFrameSetting tECameraFrameSetting);

    private native int nativeInit(long j);

    public native void nativeExtFrameDataAttached(long j, Object obj);

    public native int nativeNotifyCameraFrameAvailable(long j, int i);

    public native int nativeNotifyMockFixedFrameAvailable(long j, int i);

    static {
        TENativeLibsLoader.loadLibrary();
    }

    public C1763750vtC<C1764030vte> getCapturePipelines() {
        return this.mCapturePipelines;
    }

    private boolean isEnableCamera2ZslV2() {
        if (this.mCameraSetting.getCameraType() == VECameraSettings.CAMERA_TYPE.TYPE2 && this.mCameraSetting.getCameraZslStrategy() == 4) {
            return true;
        }
        return false;
    }

    public float getCameraFrameRate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCameraFrameRate, frameRate: ");
        sb.append(this.mCameraFrameRate);
        C1765120vvP.LIZ("TECamera", StringBuilderCache.release(sb));
        return this.mCameraFrameRate;
    }

    public void createOESTextureIfNeed() {
        if (this.mTextureHolder.LIZIZ()) {
            updatePipelineTextureId(this.mCapturePipeline, this.mTextureHolder.LIZ);
        }
        TextureHolder textureHolder = this.mPicTextureHolder;
        if (textureHolder != null && textureHolder.LIZIZ()) {
            updatePipelineTextureId(this.mPicturePipeline, this.mPicTextureHolder.LIZ);
        }
    }

    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, mHandle=");
        sb.append(this.mHandle);
        C1765120vvP.LJI("TECamera", StringBuilderCache.release(sb));
        if (this.mHandle != 0) {
            nativeCameraDestroy(this.mHandle);
            this.mHandle = 0L;
            this.mCaptureListener = null;
            this.mOnCameraInfoListener = null;
        }
    }

    public long getTexImageTimeDelay() {
        TECameraFrameSetting tECameraFrameSetting = this.mCameraFrameSetting;
        if (tECameraFrameSetting != null && !tECameraFrameSetting.isDependSurfaceTimestamp()) {
            return (System.nanoTime() - this.mCameraFrameSetting.getTimestampInNS()) / 1000;
        }
        return (long) (((System.nanoTime() / 1000000.0d) - this.mTextureHolder.LJ()) * 1000.0d);
    }

    public void onCameraFrameAvailable() {
        if (this.mCameraFrameCount == -1) {
            this.mCameraFrameStartTime = System.currentTimeMillis();
        }
        this.mCameraFrameCount++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mCameraFrameCurrentTime = jCurrentTimeMillis;
        float f = (jCurrentTimeMillis - this.mCameraFrameStartTime) / 1000.0f;
        if (f >= 1.0f) {
            this.mCameraFrameRate = this.mCameraFrameCount / f;
            this.mCameraFrameStartTime = jCurrentTimeMillis;
            this.mCameraFrameCount = 0;
        }
    }

    public void release() {
        C1765120vvP.LJI("TECamera", "release...");
        ICameraPreview iCameraPreview = this.mCameraPreview;
        if ((iCameraPreview instanceof VECameraCapture) && !this.mbCanReleaseSurfaceTexture) {
            ((VECameraCapture) iCameraPreview).k.getClass();
            TECameraServer.INSTANCE.needToReleaseSurfaceTexture(true);
        }
        this.mTextureHolder.LJFF(this.mbCanReleaseSurfaceTexture);
        this.mCapturePipelines.LJ(this.mCapturePipeline);
        this.mPicTextureHolder.LJFF(true);
        this.mCapturePipelines.LJ(this.mPicturePipeline);
        this.mPicturePipeline = null;
        this.mCameraFrameCount = -1;
    }

    public TECamera() {
        this.mTextureHolder = new TextureHolder();
        this.mPicTextureHolder = new TextureHolder();
        this.mCapturePipelines = new C1763750vtC<>();
        this.mCameraPreview = null;
        this.isFirstOpen = true;
        this.mDropFrame = -1;
        this.mEnableNotify = true;
        this.mHasFirstFrameCaptured = false;
        this.mbCanReleaseSurfaceTexture = true;
        this.mCameraFrameCount = -1;
        this.mCameraFrameRate = 0.0f;
        this.mCameraFrameStartTime = 0L;
        this.mCameraFrameCurrentTime = 0L;
        this.mCanDropFrame = false;
        this.mCameraFrame = null;
        this.mCaptureListener = new InterfaceC1765820vwX() { // from class: X.0vtb
            @Override // X.InterfaceC1767590vzO
            public final void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
                TECamera tECamera = this.a;
                tECamera.mTextureHolder.LIZIZ = surfaceTexture;
                tECamera.mSurfaceTexture = surfaceTexture;
            }

            @Override // X.InterfaceC1765820vwX
            public final void LJ(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canReleaseSurfaceTexture, canRelease = ");
                sb.append(z);
                C1765120vvP.LJI("TECamera", StringBuilderCache.release(sb));
                this.a.mbCanReleaseSurfaceTexture = z;
            }

            @Override // X.InterfaceC1764050vtg
            public final void LJII(TEFrameSizei tEFrameSizei) {
                InterfaceC1763450vsi interfaceC1763450vsi = this.a.mOnCameraInfoListener;
                if (interfaceC1763450vsi != null) {
                    int i = tEFrameSizei.a;
                    int i2 = tEFrameSizei.b;
                    TERecorder tERecorder = (TERecorder) interfaceC1763450vsi;
                    VESize vESize = tERecorder.LJ.LJJIIZ;
                    int i3 = vESize.width;
                    int i4 = vESize.height;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onCameraPreviewSizeChanged], previewW = ");
                    sb.append(i);
                    sb.append(", previewH = ");
                    sb.append(i2);
                    sb.append(", renderW = ");
                    sb.append(i3);
                    sb.append(", renderH = ");
                    sb.append(i4);
                    C1766350vxO.LIZ("TERecorder", StringBuilderCache.release(sb));
                    if (i < i4 && i2 < i3) {
                        int i5 = i2 - (i2 & 3);
                        int i6 = (int) (((i4 * 1.0f) / i3) * i5);
                        int i7 = i6 - (3 & i6);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onCameraPreviewSizeChanged], will change render size, newRenderW = ");
                        sb2.append(i5);
                        sb2.append(", newRenderH ");
                        sb2.append(i7);
                        C1766350vxO.LIZ("TERecorder", StringBuilderCache.release(sb2));
                        tERecorder.changeRenderSize(new VESize(i5, i7));
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:58:0x012c  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x018a  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x01b7  */
            @Override // X.InterfaceC1767590vzO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFrameCaptured(com.ss.android.ttvecamera.TECameraFrame r8) {
                /*
                    Method dump skipped, instructions count: 465
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1764000vtb.onFrameCaptured(com.ss.android.ttvecamera.TECameraFrame):void");
            }

            @Override // X.InterfaceC1765820vwX, X.InterfaceC1767580vzN
            public final void LIZJ(SurfaceTexture surfaceTexture, boolean z) {
                onNewSurfaceTexture(surfaceTexture);
                TextureHolder textureHolder = this.a.mTextureHolder;
                textureHolder.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setNeedAttachToGLContext, needAttachToGLContext = ");
                sb.append(z);
                C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
                textureHolder.LIZJ = z;
                if (z) {
                    textureHolder.LIZLLL = 1;
                } else {
                    textureHolder.LIZLLL = 0;
                }
            }
        };
        this.mHandle = nativeCameraCreate();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x00ae, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x001d, B:8:0x0022, B:10:0x0027, B:12:0x002f, B:14:0x0039, B:16:0x0047, B:22:0x007a, B:24:0x007e, B:27:0x0097, B:29:0x009b, B:31:0x009f, B:33:0x00a3, B:26:0x0085, B:18:0x004e, B:19:0x0061, B:21:0x0068), top: B:46:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097 A[Catch: all -> 0x00ae, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x001d, B:8:0x0022, B:10:0x0027, B:12:0x002f, B:14:0x0039, B:16:0x0047, B:22:0x007a, B:24:0x007e, B:27:0x0097, B:29:0x009b, B:31:0x009f, B:33:0x00a3, B:26:0x0085, B:18:0x004e, B:19:0x0061, B:21:0x0068), top: B:46:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3 A[Catch: all -> 0x00ae, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000b, B:7:0x001d, B:8:0x0022, B:10:0x0027, B:12:0x002f, B:14:0x0039, B:16:0x0047, B:22:0x007a, B:24:0x007e, B:27:0x0097, B:29:0x009b, B:31:0x009f, B:33:0x00a3, B:26:0x0085, B:18:0x004e, B:19:0x0061, B:21:0x0068), top: B:46:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int getNextFrame() {
        /*
            r6 = this;
            monitor-enter(r6)
            android.graphics.SurfaceTexture r1 = r6.mSurfaceTexture     // Catch: java.lang.Throwable -> Lae
            X.0vte r0 = r6.mCapturePipeline     // Catch: java.lang.Throwable -> Lae
            android.graphics.SurfaceTexture r0 = r0.LIZ()     // Catch: java.lang.Throwable -> Lae
            if (r1 == r0) goto L22
            java.lang.String r1 = "TECamera"
            java.lang.String r0 = "getNextFrame, mSurfaceTexture is different from mCapturePipeline's surfaceTexture."
            X.C1765120vvP.LJI(r1, r0)     // Catch: java.lang.Throwable -> Lae
            X.0vte r1 = r6.mCapturePipeline     // Catch: java.lang.Throwable -> Lae
            android.graphics.SurfaceTexture r0 = r6.mSurfaceTexture     // Catch: java.lang.Throwable -> Lae
            r1.LIZJ(r0)     // Catch: java.lang.Throwable -> Lae
            com.ss.android.vesdk.camera.ICameraPreview r1 = r6.mCameraPreview     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto L22
            android.graphics.SurfaceTexture r0 = r6.mSurfaceTexture     // Catch: java.lang.Throwable -> Lae
            r1.LJIILL(r0)     // Catch: java.lang.Throwable -> Lae
        L22:
            com.ss.android.vesdk.VECameraSettings r0 = r6.mCameraSetting     // Catch: java.lang.Throwable -> Lae
            r5 = 0
            if (r0 == 0) goto L61
            com.ss.android.vesdk.VECameraSettings$CAMERA_OUTPUT_MODE r1 = r0.getOutputMode()     // Catch: java.lang.Throwable -> Lae
            com.ss.android.vesdk.VECameraSettings$CAMERA_OUTPUT_MODE r0 = com.ss.android.vesdk.VECameraSettings.CAMERA_OUTPUT_MODE.FRAME     // Catch: java.lang.Throwable -> Lae
            if (r1 != r0) goto L61
            com.ss.android.vesdk.VECameraSettings r0 = r6.mCameraSetting     // Catch: java.lang.Throwable -> Lae
            com.ss.android.vesdk.VECameraSettings$CAMERA_TYPE r1 = r0.getCameraType()     // Catch: java.lang.Throwable -> Lae
            com.ss.android.vesdk.VECameraSettings$CAMERA_TYPE r0 = com.ss.android.vesdk.VECameraSettings.CAMERA_TYPE.TYPE1     // Catch: java.lang.Throwable -> Lae
            if (r1 != r0) goto L7a
            com.ss.android.vesdk.VECameraSettings r0 = r6.mCameraSetting     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lae
            android.os.Bundle r1 = r0.getExtParameters()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lae
            java.lang.String r0 = "forceRunUpdateTexImg"
            boolean r0 = r1.getBoolean(r0, r5)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lae
            if (r0 == 0) goto L7a
            com.ss.android.vesdk.TextureHolder r0 = r6.mTextureHolder     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lae
            r0.LJI()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> Lae
            goto L7a
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ve.cam1.TECamera"
            java.lang.String r2 = "getNextFrame"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "TECamera"
            java.lang.String r0 = "CAMERA_COST updateTexImage error: "
            X.C1765120vvP.LIZLLL(r1, r0, r4)     // Catch: java.lang.Throwable -> Lae
            goto L7a
        L61:
            com.ss.android.vesdk.TextureHolder r0 = r6.mTextureHolder     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> Lae
            r0.LJI()     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> Lae
            goto L7a
        L67:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ve.cam1.TECamera"
            java.lang.String r2 = "getNextFrame"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "TECamera"
            java.lang.String r0 = "CAMERA_COST updateTexImage error: "
            X.C1765120vvP.LIZLLL(r1, r0, r4)     // Catch: java.lang.Throwable -> Lae
        L7a:
            X.0vte r0 = r6.mPicturePipeline     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L97
            com.ss.android.vesdk.TextureHolder r0 = r6.mPicTextureHolder     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            r0.LJI()     // Catch: java.lang.Exception -> L84 java.lang.Throwable -> Lae
            goto L97
        L84:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ve.cam1.TECamera"
            java.lang.String r2 = "getNextFrame"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "TECamera"
            java.lang.String r0 = "mPicTextureHolder updateTexImage error: "
            X.C1765120vvP.LIZLLL(r1, r0, r4)     // Catch: java.lang.Throwable -> Lae
        L97:
            boolean r0 = r6.mPreventTextureRender     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L9f
            boolean r0 = r6.mCanDropFrame     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lac
        L9f:
            boolean r0 = r6.mCanDropFrame     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Laa
            java.lang.String r1 = "TECamera"
            java.lang.String r0 = "can drop frame"
            X.C1765120vvP.LJIIIIZZ(r1, r0)     // Catch: java.lang.Throwable -> Lae
        Laa:
            r5 = -1000(0xfffffffffffffc18, float:NaN)
        Lac:
            monitor-exit(r6)
            return r5
        Lae:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.camera.TECamera.getNextFrame():int");
    }

    public void preventTextureRender(boolean z) {
        this.mPreventTextureRender = z;
    }

    public void setOnCameraInfoListener(InterfaceC1763450vsi interfaceC1763450vsi) {
        this.mOnCameraInfoListener = interfaceC1763450vsi;
    }

    public void setEnableCameraNotify(boolean z) {
        VEConfigCenter.getInstance().getValue("ve_titan_release_block_time_real", -1);
        this.mEnableNotify = z;
    }

    public int startCameraPreview(ICameraPreview iCameraPreview) {
        C1764030vte next;
        TEFrameSizei tEFrameSizei;
        if (iCameraPreview != null) {
            VESize vESizeLJIILJJIL = iCameraPreview.LJIILJJIL();
            Iterator<C1764030vte> it = this.mCapturePipelines.LIZJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next != null && next.LIZLLL) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (vESizeLJIILJJIL != null && next != null && (tEFrameSizei = next.LIZIZ) != null) {
                tEFrameSizei.a = vESizeLJIILJJIL.width;
                tEFrameSizei.b = vESizeLJIILJJIL.height;
            }
            return iCameraPreview.LJIJI(this.mCapturePipelines);
        }
        return 0;
    }

    public TECamera(long j) {
        this.mTextureHolder = new TextureHolder();
        this.mPicTextureHolder = new TextureHolder();
        this.mCapturePipelines = new C1763750vtC<>();
        this.mCameraPreview = null;
        this.isFirstOpen = true;
        this.mDropFrame = -1;
        this.mEnableNotify = true;
        this.mHasFirstFrameCaptured = false;
        this.mbCanReleaseSurfaceTexture = true;
        this.mCameraFrameCount = -1;
        this.mCameraFrameRate = 0.0f;
        this.mCameraFrameStartTime = 0L;
        this.mCameraFrameCurrentTime = 0L;
        this.mCanDropFrame = false;
        this.mCameraFrame = null;
        this.mCaptureListener = new InterfaceC1765820vwX() { // from class: X.0vtb
            @Override // X.InterfaceC1767590vzO
            public final void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
                TECamera tECamera = this.a;
                tECamera.mTextureHolder.LIZIZ = surfaceTexture;
                tECamera.mSurfaceTexture = surfaceTexture;
            }

            @Override // X.InterfaceC1765820vwX
            public final void LJ(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canReleaseSurfaceTexture, canRelease = ");
                sb.append(z);
                C1765120vvP.LJI("TECamera", StringBuilderCache.release(sb));
                this.a.mbCanReleaseSurfaceTexture = z;
            }

            @Override // X.InterfaceC1764050vtg
            public final void LJII(TEFrameSizei tEFrameSizei) {
                InterfaceC1763450vsi interfaceC1763450vsi = this.a.mOnCameraInfoListener;
                if (interfaceC1763450vsi != null) {
                    int i = tEFrameSizei.a;
                    int i2 = tEFrameSizei.b;
                    TERecorder tERecorder = (TERecorder) interfaceC1763450vsi;
                    VESize vESize = tERecorder.LJ.LJJIIZ;
                    int i3 = vESize.width;
                    int i4 = vESize.height;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onCameraPreviewSizeChanged], previewW = ");
                    sb.append(i);
                    sb.append(", previewH = ");
                    sb.append(i2);
                    sb.append(", renderW = ");
                    sb.append(i3);
                    sb.append(", renderH = ");
                    sb.append(i4);
                    C1766350vxO.LIZ("TERecorder", StringBuilderCache.release(sb));
                    if (i < i4 && i2 < i3) {
                        int i5 = i2 - (i2 & 3);
                        int i6 = (int) (((i4 * 1.0f) / i3) * i5);
                        int i7 = i6 - (3 & i6);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onCameraPreviewSizeChanged], will change render size, newRenderW = ");
                        sb2.append(i5);
                        sb2.append(", newRenderH ");
                        sb2.append(i7);
                        C1766350vxO.LIZ("TERecorder", StringBuilderCache.release(sb2));
                        tERecorder.changeRenderSize(new VESize(i5, i7));
                    }
                }
            }

            @Override // X.InterfaceC1767590vzO
            public final void onFrameCaptured(TECameraFrame v) {
                /*
                    Method dump skipped, instructions count: 465
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1764000vtb.onFrameCaptured(com.ss.android.ttvecamera.TECameraFrame):void");
            }

            @Override // X.InterfaceC1765820vwX, X.InterfaceC1767580vzN
            public final void LIZJ(SurfaceTexture surfaceTexture, boolean z) {
                onNewSurfaceTexture(surfaceTexture);
                TextureHolder textureHolder = this.a.mTextureHolder;
                textureHolder.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setNeedAttachToGLContext, needAttachToGLContext = ");
                sb.append(z);
                C1765120vvP.LJI("TextureHolder", StringBuilderCache.release(sb));
                textureHolder.LIZJ = z;
                if (z) {
                    textureHolder.LIZLLL = 1;
                } else {
                    textureHolder.LIZLLL = 0;
                }
            }
        };
        this.mHandle = j;
        if (nativeInit(this.mHandle) != 0) {
            this.mHandle = 0L;
        }
    }

    public void setCameraParams(TECameraFrame tECameraFrame) {
        boolean z;
        int length;
        int i;
        C1764060vth c1764060vth = tECameraFrame.LJII;
        int i2 = c1764060vth.LIZLLL;
        TECameraFrame.ETEPixelFormat eTEPixelFormat = c1764060vth.LIZIZ;
        if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES) {
            if (tECameraFrame.LIZLLL() == 0 && (i = this.mTextureHolder.LIZ) != 0) {
                updatePipelineTextureId(this.mCapturePipeline, i);
                int i3 = this.mTextureHolder.LIZ;
                C1764060vth c1764060vth2 = tECameraFrame.LJII;
                if (c1764060vth2 instanceof C1764070vti) {
                    ((C1764070vti) c1764060vth2).LJFF = i3;
                }
            }
            int iLIZLLL = tECameraFrame.LIZLLL();
            int iOrdinal = this.mCameraSetting.getOutputMode().ordinal();
            TEFrameSizei tEFrameSizei = tECameraFrame.LJII.LIZ;
            TECameraFrameSetting tECameraFrameSetting = new TECameraFrameSetting(iLIZLLL, iOrdinal, tEFrameSizei.a, tEFrameSizei.b, i2, tECameraFrame.LIZIZ(), this.mUseFront, tECameraFrame.LJII.LIZIZ.ordinal(), 0);
            this.mCameraFrameSetting = tECameraFrameSetting;
            tECameraFrameSetting.setDependSurfaceTimestamp(tECameraFrame.LJ);
            this.mCameraFrameSetting.setEnableMatchFrameHandleFps(tECameraFrame.LJFF);
            this.mCameraFrameSetting.setTimestampInNS(tECameraFrame.LIZJ);
            C1764120vtn c1764120vtn = tECameraFrame.LIZLLL;
            if (c1764120vtn != null) {
                this.mCameraFrameSetting.setMetadata(c1764120vtn.LIZ());
            }
            z = true;
        } else if (c1764060vth.LIZJ == 3) {
            ImageFrame imageFrameTEImageFrame2ImageFrame = TEFrameUtils.TEImageFrame2ImageFrame(tECameraFrame);
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 3, 3);
            ByteBuffer[] byteBufferArr = new ByteBuffer[3];
            new C1762650vrQ(imageFrameTEImageFrame2ImageFrame).LIZ(iArr, byteBufferArr);
            VECameraSettings vECameraSettings = this.mCameraSetting;
            if (vECameraSettings != null && vECameraSettings.getOutputMode() != VECameraSettings.CAMERA_OUTPUT_MODE.FRAME) {
                if (this.mCameraSetting.getOutputMode() == VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME) {
                    this.mCameraFrameSetting = new TECameraFrameSetting(this.mTextureHolder.LIZ, this.mCameraSetting.getOutputMode().ordinal(), imageFrameTEImageFrame2ImageFrame.getWidth(), imageFrameTEImageFrame2ImageFrame.getHeight(), i2, tECameraFrame.LIZIZ(), this.mUseFront, byteBufferArr[0], iArr[0], byteBufferArr[1], iArr[1], byteBufferArr[2], iArr[2], TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420P.ordinal());
                }
            } else {
                this.mCameraFrameSetting = new TECameraFrameSetting(this.mCameraSetting.getOutputMode().ordinal(), imageFrameTEImageFrame2ImageFrame.getWidth(), imageFrameTEImageFrame2ImageFrame.getHeight(), i2, this.mUseFront, byteBufferArr[0], iArr[0], byteBufferArr[1], iArr[1], byteBufferArr[2], iArr[2], TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_YUV420P.ordinal());
            }
            z = true;
        } else {
            z = true;
            if (eTEPixelFormat != TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21 && eTEPixelFormat != TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_JPEG) {
                if (eTEPixelFormat == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_ARGB8) {
                    VECameraSettings vECameraSettings2 = this.mCameraSetting;
                    if (vECameraSettings2 == null || vECameraSettings2.getOutputMode() == VECameraSettings.CAMERA_OUTPUT_MODE.FRAME) {
                        byte[] bArrLIZ = tECameraFrame.LIZ();
                        int iCapacity = ByteBuffer.wrap(tECameraFrame.LIZ()).capacity();
                        TEFrameSizei tEFrameSizei2 = tECameraFrame.LJII.LIZ;
                        TECameraFrameSetting tECameraFrameSetting2 = new TECameraFrameSetting(bArrLIZ, iCapacity, tEFrameSizei2.a, tEFrameSizei2.b, i2, VEFrame.ETEPixelFormat.TEPixFmt_ARGB8.ordinal());
                        this.mCameraFrameSetting = tECameraFrameSetting2;
                        tECameraFrameSetting2.setCameraOutPutMode(this.mCameraSetting.getOutputMode().ordinal());
                    }
                } else {
                    C1765120vvP.LIZJ("TECamera", "Not support now!!");
                }
            } else {
                VECameraSettings vECameraSettings3 = this.mCameraSetting;
                if (vECameraSettings3 != null && vECameraSettings3.getOutputMode() != VECameraSettings.CAMERA_OUTPUT_MODE.FRAME) {
                    if (this.mCameraSetting.getOutputMode() == VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME) {
                        int i4 = this.mTextureHolder.LIZ;
                        int iOrdinal2 = this.mCameraSetting.getOutputMode().ordinal();
                        TEFrameSizei tEFrameSizei3 = tECameraFrame.LJII.LIZ;
                        this.mCameraFrameSetting = new TECameraFrameSetting(i4, iOrdinal2, tEFrameSizei3.a, tEFrameSizei3.b, i2, tECameraFrame.LIZIZ(), this.mUseFront, tECameraFrame.LIZ(), tECameraFrame.LJII.LIZIZ.ordinal());
                    }
                } else {
                    int iOrdinal3 = this.mCameraSetting.getOutputMode().ordinal();
                    TEFrameSizei tEFrameSizei4 = tECameraFrame.LJII.LIZ;
                    int i5 = tEFrameSizei4.a;
                    int i6 = tEFrameSizei4.b;
                    int i7 = this.mUseFront;
                    byte[] bArrLIZ2 = tECameraFrame.LIZ();
                    int iOrdinal4 = tECameraFrame.LJII.LIZIZ.ordinal();
                    if (tECameraFrame.LIZ() != null) {
                        length = tECameraFrame.LIZ().length;
                    } else {
                        length = 0;
                    }
                    this.mCameraFrameSetting = new TECameraFrameSetting(iOrdinal3, i5, i6, i2, i7, bArrLIZ2, iOrdinal4, length);
                }
            }
        }
        if (this.mCameraPreview instanceof C705560RfD) {
            this.mCameraFrameSetting.setIsFromMockFixedFrameCapture(z);
        }
        if (this.mHandle != 0) {
            nativeCameraParam(this.mHandle, this.mCameraFrameSetting);
        }
    }

    public int start(ICameraPreview iCameraPreview, boolean z) {
        C1765120vvP.LJI("TECamera", "start");
        createCapturePipeline(iCameraPreview, z);
        if (this.mCameraSetting == null) {
            C1765120vvP.LIZJ("TECamera", "mCameraSetting is null.");
            return -100;
        }
        return startCameraPreview(iCameraPreview);
    }

    private void updatePipelineTextureId(C1764030vte c1764030vte, int i) {
        SurfaceTexture surfaceTextureLIZ;
        if (c1764030vte instanceof TETextureCapturePipeline) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePipelineTextureId, update texture id: ");
            sb.append(i);
            C1765120vvP.LJI("TECamera", StringBuilderCache.release(sb));
            ((TETextureCapturePipeline) c1764030vte).LJI = i;
            if (this.mCameraPreview != null) {
                if (this.mCapturePipeline == c1764030vte) {
                    surfaceTextureLIZ = null;
                } else {
                    surfaceTextureLIZ = c1764030vte.LIZ();
                }
                this.mCameraPreview.LJIJ(surfaceTextureLIZ, i);
            }
        }
    }

    public C1763750vtC<C1764030vte> createCapturePipeline(ICameraPreview iCameraPreview, boolean z) {
        C1764030vte c1764030vte;
        setEnableCameraNotify(true);
        VECameraSettings vECameraSettingsLIZ = iCameraPreview.LIZ();
        this.mCameraSetting = vECameraSettingsLIZ;
        if (vECameraSettingsLIZ == null) {
            C1765120vvP.LIZJ("TECamera", "mCameraSetting is null.");
            return null;
        }
        boolean zIsEnableCamera2ZslV2 = isEnableCamera2ZslV2();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCapturePipeline, enableDetach = ");
        sb.append(z);
        C1765120vvP.LJI("TECamera", StringBuilderCache.release(sb));
        this.mCameraPreview = iCameraPreview;
        if ((iCameraPreview instanceof C705560RfD) && this.mTextureHolder.LIZLLL == 0) {
            C1765120vvP.LJI("TECamera", "AIEffect: use camera capture's surfacetexture");
        } else {
            this.mTextureHolder.LIZJ(z);
        }
        if (zIsEnableCamera2ZslV2) {
            this.mPicTextureHolder.LIZJ(z);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Holder createSurfaceTexture surfaceTexture=");
            sb2.append(this.mPicTextureHolder.LIZIZ.hashCode());
            C1765120vvP.LJI("TECamera", StringBuilderCache.release(sb2));
        }
        this.mSurfaceTexture = this.mTextureHolder.LIZIZ;
        VECameraSettings.CAMERA_OUTPUT_MODE outputMode = this.mCameraSetting.getOutputMode();
        VECameraSettings.CAMERA_OUTPUT_MODE camera_output_mode = VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE;
        if (outputMode == camera_output_mode && this.mCameraSetting.isVESetCameraTwoOutputMode()) {
            C1765120vvP.LJI("TECamera", "VE Set Camera Two output mode.");
            this.mCameraSetting.setOutPutMode(VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME);
        }
        if (this.mCameraSetting.getOutputMode() == VECameraSettings.CAMERA_OUTPUT_MODE.FRAME) {
            if (this.mCameraSetting.getCameraType() == VECameraSettings.CAMERA_TYPE.TYPE1) {
                this.mCapturePipeline = new C1764040vtf(0, this.mTextureHolder.LIZIZ, new TEFrameSizei(iCameraPreview.LJIILJJIL().width, iCameraPreview.LJIILJJIL().height), this.mCaptureListener);
            } else {
                this.mCameraSetting.setOutPutMode(camera_output_mode);
            }
        }
        if (this.mCameraSetting.getOutputMode() == camera_output_mode) {
            TEFrameSizei tEFrameSizei = new TEFrameSizei(iCameraPreview.LJIILJJIL().width, iCameraPreview.LJIILJJIL().height);
            InterfaceC1765820vwX interfaceC1765820vwX = this.mCaptureListener;
            TextureHolder textureHolder = this.mTextureHolder;
            this.mCapturePipeline = new TETextureCapturePipeline(textureHolder.LIZ, textureHolder.LIZIZ, tEFrameSizei, interfaceC1765820vwX, true);
        } else if (this.mCameraSetting.getOutputMode() == VECameraSettings.CAMERA_OUTPUT_MODE.SURFACE_FRAME) {
            this.mCapturePipeline = new C1764040vtf(1, this.mTextureHolder.LIZIZ, new TEFrameSizei(iCameraPreview.LJIILJJIL().width, iCameraPreview.LJIILJJIL().height), this.mCaptureListener);
        }
        if (zIsEnableCamera2ZslV2) {
            TEFrameSizei tEFrameSizei2 = new TEFrameSizei(1, 1);
            InterfaceC1765820vwX interfaceC1765820vwX2 = this.mCaptureListener;
            TextureHolder textureHolder2 = this.mPicTextureHolder;
            TETextureCapturePipeline tETextureCapturePipeline = new TETextureCapturePipeline(textureHolder2.LIZ, textureHolder2.LIZIZ, tEFrameSizei2, interfaceC1765820vwX2, false);
            this.mPicturePipeline = tETextureCapturePipeline;
            tETextureCapturePipeline.LJFF = false;
        }
        this.mCapturePipelines.LIZIZ();
        this.mCapturePipelines.LIZ(this.mCapturePipeline);
        if (this.mCapturePipeline != null && (c1764030vte = this.mPicturePipeline) != null) {
            this.mCapturePipelines.LIZ(c1764030vte);
        }
        return this.mCapturePipelines;
    }
}
