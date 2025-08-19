package com.ss.bytertc.media;

import X.C1766350vxO;
import X.C1767280vyt;
import X.C632030Oju;
import X.InterfaceC1766140vx3;
import X.InterfaceC1767590vzO;
import X.InterfaceC1768100w0D;
import X.InterfaceC1768770w1I;
import X.InterfaceC628420Oe5;
import X.InterfaceC629670Og6;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.GlUtil;
import com.bytedance.realx.video.NV21Buffer;
import com.bytedance.realx.video.RXPixelFormat;
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.TimestampAligner;
import com.bytedance.realx.video.VideoFrame;
import com.bytedance.realx.video.YuvConverter;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes30.dex */
public class VECameraWrapper {
    public static volatile LogCallback mLogger = new LogCallback();
    public C1767280vyt mCamera;
    public Context mContext;
    public long mNativeObj;
    public CamParam mParam;
    public EglBase.Context mSharedCtx;
    public Object mCameraLock = new Object();
    public TECameraSettings mVESettings = null;
    public EventObserver mEventObserver = null;
    public FrameListener mFrameListener = null;
    public int mActWidth = 0;
    public int mActHeight = 0;
    public final int STA_STOPPED = 0;
    public final int STA_STARTING = 1;
    public final int STA_STARTED = 2;
    public AtomicInteger mCamState = new AtomicInteger(0);
    public final int CAMERA_BLOCK_THRESHOLD_MS = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public boolean mIsExposurePointSupported = true;
    public boolean mIsFocusPointSupported = true;
    public Camera.CameraInfo mCamInfo = null;
    public Camera.CameraInfo[] mCamInfoList = null;

    public static native void nativeOnCaptureError(long j, int i, String str);

    public static native void nativeOnCaptureFormatSelected(long j, int i, int i2, int i3, int i4, int i5, String str);

    public static native void nativeOnCaptureLog(int i, String str, boolean z);

    public static native void nativeOnCaptureStarted(long j);

    public static native void nativeOnCaptureStopped(long j);

    public static native void nativeOnFrameCaptured(long j, VideoFrame videoFrame);

    public int camera1FaceingToCamera2(int i) {
        return i == 0 ? 1 : 0;
    }

    public int getCameraSensorOrientation() {
        return 0;
    }

    public static class CamDevInfo {
        public String id;
        public String name;
        public int pos;

        public String getID() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public int getPosition() {
            return this.pos;
        }

        public CamDevInfo(String str, String str2, int i) {
            this.id = str;
            this.name = str2;
            this.pos = i;
        }
    }

    public class FrameListener implements InterfaceC1767590vzO {
        public EglBase mEglBase;
        public Handler mHandler;
        public boolean mStopped;
        public SurfaceTexture mSurfaceTexture;
        public Matrix mTexMat;
        public HandlerThread mThread;
        public YuvConverter mYuvConverter;
        public boolean mIsFirstFrame = true;
        public int mTexId = -1;
        public TimestampAligner mTimestampAligner = new TimestampAligner();
        public Semaphore mFreeTexSema = null;
        public long mSendTexFrameStart = 0;
        public long frameCountReturned = 0;
        public long frameCountSent = 0;
        public final AtomicInteger mISO = new AtomicInteger(-1);
        public final int mISOPeriodMillis = 1500;
        public Runnable updateISO = new AnonymousClass6();

        public void returnRawFrame() {
            this.frameCountReturned++;
        }

        public void returnTextureFrame() {
            this.frameCountReturned++;
            this.mFreeTexSema.release();
        }

        /* renamed from: com.ss.bytertc.media.VECameraWrapper$FrameListener$6, reason: invalid class name */
        public class AnonymousClass6 implements Runnable {
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (VECameraWrapper.this.mCameraLock) {
                    FrameListener frameListener = FrameListener.this;
                    C1767280vyt c1767280vyt = VECameraWrapper.this.mCamera;
                    if (c1767280vyt != null) {
                        final AtomicInteger atomicInteger = frameListener.mISO;
                        Objects.requireNonNull(atomicInteger);
                        c1767280vyt.LJ(new InterfaceC629670Og6() { // from class: X.0w2I
                            @Override // X.InterfaceC629670Og6
                            public final void getCurrentISO(int i) {
                                atomicInteger.set(i);
                            }
                        });
                    }
                }
                FrameListener.this.mHandler.postDelayed(this, 1500L);
            }

            public AnonymousClass6() {
            }
        }

        public void doCleanup() {
            YuvConverter yuvConverter = this.mYuvConverter;
            if (yuvConverter != null) {
                yuvConverter.release();
            }
            int i = this.mTexId;
            if (i > 0) {
                GLES20.glDeleteTextures(1, new int[]{i}, 0);
            }
            SurfaceTexture surfaceTexture = this.mSurfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            EglBase eglBase = this.mEglBase;
            if (eglBase != null) {
                eglBase.release();
            }
            this.mYuvConverter = null;
            this.mTexId = 0;
            this.mSurfaceTexture = null;
            this.mEglBase = null;
        }

        public void shutdown() throws InterruptedException {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            QmiHandler.removeCallbacks2(this.mHandler, this.updateISO);
            this.mHandler.post(new Runnable() { // from class: com.ss.bytertc.media.VECameraWrapper.FrameListener.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws InterruptedException {
                    FrameListener frameListener = FrameListener.this;
                    if (VECameraWrapper.this.mParam.useTexture) {
                        if (frameListener.mFreeTexSema.availablePermits() == 0) {
                            try {
                                FrameListener.this.mFreeTexSema.acquire();
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper$FrameListener$5", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        FrameListener.this.doCleanup();
                    }
                    countDownLatch.countDown();
                    FrameListener.this.mStopped = true;
                }
            });
            try {
                countDownLatch.await();
                ThreadMethodProxy.quit(this.mHandler.getLooper());
                ThreadMethodProxy.join(this.mThread);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.med.vec2", "shu", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public void startup() throws InterruptedException {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("vecam_handler");
            this.mThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(this.mThread.getLooper());
            QmiHandler.setName2(transmitHandler, "VECameraWrapper$FrameListener_startup_mHandler");
            this.mHandler = transmitHandler;
            this.mFreeTexSema = new Semaphore(1);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.mHandler.post(new Runnable() { // from class: com.ss.bytertc.media.VECameraWrapper.FrameListener.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FrameListener frameListener = FrameListener.this;
                    VECameraWrapper vECameraWrapper = VECameraWrapper.this;
                    if (vECameraWrapper.mParam.useTexture) {
                        try {
                            frameListener.mEglBase = EglBase.CC.create(vECameraWrapper.mSharedCtx, EglBase.CONFIG_PIXEL_BUFFER);
                            FrameListener.this.mEglBase.createDummyPbufferSurface();
                            FrameListener.this.mEglBase.makeCurrent();
                            FrameListener.this.mTexId = GlUtil.generateTexture(36197);
                            FrameListener.this.mSurfaceTexture = new SurfaceTexture(FrameListener.this.mTexId);
                            FrameListener.this.mYuvConverter = new YuvConverter();
                        } catch (RuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper$FrameListener$4", "ru", "java/lang/RuntimeException", ProfileManager.VERSION);
                            FrameListener.this.doCleanup();
                            VECameraWrapper.this.mParam.useTexture = false;
                        }
                    }
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.med.vec2", "sta13", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mHandler.postDelayed(this.updateISO, 1500L);
        }

        public FrameListener() {
        }

        private void sendRawFrame(TECameraFrame tECameraFrame) {
            int defaultFrameOrientation = VECameraWrapper.this.getDefaultFrameOrientation();
            byte[] bArrLIZ = tECameraFrame.LIZ();
            TEFrameSizei tEFrameSizei = tECameraFrame.LJII.LIZ;
            VideoFrame videoFrame = new VideoFrame((VideoFrame.Buffer) new NV21Buffer(bArrLIZ, tEFrameSizei.a, tEFrameSizei.b, new Runnable() { // from class: com.ss.bytertc.media.VECameraWrapper.FrameListener.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FrameListener.this.returnRawFrame();
                }
            }), defaultFrameOrientation, System.nanoTime(), false);
            videoFrame.setIso(this.mISO.get());
            VECameraWrapper.this.safeNativeOnFrameCaptured(videoFrame);
            this.frameCountSent++;
            videoFrame.release();
        }

        @Override // X.InterfaceC1767590vzO
        public void onFrameCaptured(final TECameraFrame tECameraFrame) {
            VECameraWrapper vECameraWrapper = VECameraWrapper.this;
            TEFrameSizei tEFrameSizei = tECameraFrame.LJII.LIZ;
            vECameraWrapper.mActWidth = tEFrameSizei.a;
            vECameraWrapper.mActHeight = tEFrameSizei.b;
            if (this.mIsFirstFrame) {
                vECameraWrapper.safeNativeOnCaptureStarted();
                this.mIsFirstFrame = false;
            }
            if (VECameraWrapper.this.mParam.useTexture) {
                this.mHandler.post(new Runnable() { // from class: com.ss.bytertc.media.VECameraWrapper.FrameListener.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        FrameListener.this.lambda$sendTexFrame$0(tECameraFrame);
                    }
                });
            } else {
                sendRawFrame(tECameraFrame);
            }
        }

        @Override // X.InterfaceC1767590vzO
        public void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
            LogCallback logCallback = VECameraWrapper.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camid: ");
            sb.append(VECameraWrapper.this.mParam.camid);
            sb.append(", nativeobj: ");
            sb.append(VECameraWrapper.this.mNativeObj);
            sb.append("IFrameListener.onNewSurfaceTexture");
            logCallback.Log((byte) 8, "", StringBuilderCache.release(sb));
        }

        /* renamed from: sendTexFrame, reason: merged with bridge method [inline-methods] */
        public void lambda$sendTexFrame$0(final TECameraFrame tECameraFrame) {
            if (this.mStopped) {
                return;
            }
            if (this.mSendTexFrameStart != 0 && SystemClock.elapsedRealtime() - this.mSendTexFrameStart > 2000) {
                LogCallback logCallback = VECameraWrapper.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("camid: ");
                sb.append(VECameraWrapper.this.mParam.camid);
                sb.append(", nativeobj: ");
                sb.append(VECameraWrapper.this.mNativeObj);
                sb.append("block by other node");
                logCallback.Log((byte) 1, "toSvr", StringBuilderCache.release(sb));
            }
            if (this.mSendTexFrameStart == 0) {
                this.mSendTexFrameStart = SystemClock.elapsedRealtime();
            }
            try {
                if (this.mFreeTexSema.tryAcquire(1, 2000L, TimeUnit.MILLISECONDS)) {
                    this.mSendTexFrameStart = 0L;
                    synchronized (EglBase.lock) {
                        try {
                            this.mSurfaceTexture.updateTexImage();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.byt.med.vec2", "sentex2fra", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            LogCallback logCallback2 = VECameraWrapper.mLogger;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("camid: ");
                            sb2.append(VECameraWrapper.this.mParam.camid);
                            sb2.append(", nativeobj: ");
                            sb2.append(VECameraWrapper.this.mNativeObj);
                            sb2.append("updateTexImage failed(could be caused by fd leak)");
                            logCallback2.Log((byte) 1, "", StringBuilderCache.release(sb2));
                        }
                    }
                    Matrix matrix = new Matrix();
                    matrix.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f});
                    int defaultFrameOrientation = VECameraWrapper.this.getDefaultFrameOrientation();
                    long jTranslateTimestamp = this.mTimestampAligner.translateTimestamp(this.mSurfaceTexture.getTimestamp());
                    TEFrameSizei tEFrameSizei = tECameraFrame.LJII.LIZ;
                    VideoFrame videoFrame = new VideoFrame(new TextureBufferImpl(tEFrameSizei.a, tEFrameSizei.b, VideoFrame.TextureBuffer.Type.OES, tECameraFrame.LIZLLL(), matrix, this.mHandler, this.mYuvConverter, new Runnable() { // from class: com.ss.bytertc.media.VECameraWrapper.FrameListener.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            FrameListener.this.returnTextureFrame();
                        }
                    }), defaultFrameOrientation, jTranslateTimestamp);
                    videoFrame.setIso(this.mISO.get());
                    VECameraWrapper.this.safeNativeOnFrameCaptured(videoFrame);
                    this.frameCountSent++;
                    videoFrame.release();
                    return;
                }
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.med.vec2", "sentex2fra", "java/lang/InterruptedException", ProfileManager.VERSION);
                LogCallback logCallback3 = VECameraWrapper.mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("camid: ");
                sb3.append(VECameraWrapper.this.mParam.camid);
                sb3.append(", nativeobj: ");
                sb3.append(VECameraWrapper.this.mNativeObj);
                sb3.append("semaphore interrupted");
                logCallback3.Log((byte) 1, "toSvr", StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            this.mHandler.post(new Runnable() { // from class: X.0w2N
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$sendTexFrame$0(tECameraFrame);
                }
            });
        }
    }

    public static class LogCallback implements InterfaceC1766140vx3 {
        public LogCallback() {
        }

        @Override // X.InterfaceC1766140vx3
        public void Log(byte b, String str, String str2) {
            byte[] bArr = {1, 2, 4, 8, 16};
            int[] iArr = {4, 3, 2, 1, 0};
            int i = 0;
            int i2 = 0;
            while (true) {
                if (b == bArr[i2]) {
                    i = iArr[i2];
                    break;
                } else {
                    i2++;
                    if (i2 >= 5) {
                        break;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VECAM-");
            sb.append(str2);
            VECameraWrapper.nativeOnCaptureLog(i, StringBuilderCache.release(sb), str.endsWith("toSvr"));
        }
    }

    public int getDefaultFrameOrientation() {
        return this.mCamInfo.orientation % 360;
    }

    public static boolean DeviceSupportCamera2() {
        if (Build.MANUFACTURER == null) {
            return true;
        }
        return !r1.equals("CVTE");
    }

    public boolean isCameraExposurePointSupported() {
        if (this.mCamState.get() != 2) {
            return false;
        }
        return this.mIsExposurePointSupported;
    }

    public boolean isCameraFocusPointSupported() {
        if (this.mCamState.get() != 2) {
            return false;
        }
        return this.mIsFocusPointSupported;
    }

    public static boolean isMTKandAndroid12() {
        if (Build.HARDWARE.toLowerCase().matches("mt[0-9]*") && Build.VERSION.SDK_INT == 31) {
            return true;
        }
        return false;
    }

    public float getCameraZoomMaxRatio() {
        if (this.mCamState.get() != 2) {
            return 1.0f;
        }
        return queryZoomAbility().mMaxZoom;
    }

    public boolean isCameraTorchSupported() {
        if (this.mCamState.get() != 2) {
            return false;
        }
        C1767280vyt c1767280vyt = this.mCamera;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.isTorchSupported(c1767280vyt);
    }

    public boolean isCameraZoomSupported() {
        if (this.mCamState.get() != 2) {
            return false;
        }
        return queryZoomAbility().mSupportZoom;
    }

    public void safeNativeOnCaptureStarted() {
        synchronized (this) {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeOnCaptureStarted(j);
            }
        }
    }

    public void safeNativeOnCaptureStopped() {
        synchronized (this) {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeOnCaptureStopped(j);
            }
        }
    }

    private ZoomCallback queryZoomAbility() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ZoomCallback zoomCallback = new ZoomCallback(countDownLatch);
        C1767280vyt c1767280vyt = this.mCamera;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.queryZoomAbility(c1767280vyt, zoomCallback, false);
        try {
            countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
            return zoomCallback;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper", "qzoabi1", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zoomCallback;
        }
    }

    private void updateCameraCharacteristics() throws CameraAccessException {
        boolean z;
        int iCamera1FaceingToCamera2 = camera1FaceingToCamera2(this.mParam.pos);
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
        try {
            boolean z2 = false;
            for (String str : cameraManager.getCameraIdList()) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                if (((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == iCamera1FaceingToCamera2) {
                    int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue();
                    int iIntValue2 = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue();
                    if (iIntValue > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.mIsExposurePointSupported = z;
                    if (iIntValue2 > 0) {
                        z2 = true;
                    }
                    this.mIsFocusPointSupported = z2;
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper", "updateCameraCharacteristics", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public int uninitVideoCapture() {
        if (this.mCamera != null) {
            this.mVESettings = null;
            C1767280vyt.LJFF((byte) 31, null);
            synchronized (this.mCameraLock) {
                this.mCamera = null;
            }
        }
        this.mEventObserver = null;
        LogCallback logCallback = mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camid: ");
        sb.append(this.mParam.camid);
        sb.append(", nativeobj: ");
        sb.append(this.mNativeObj);
        sb.append("uninitVideoCapture done.");
        logCallback.Log((byte) 2, "toSvr", StringBuilderCache.release(sb));
        synchronized (this) {
            this.mNativeObj = 0L;
        }
        return 0;
    }

    private String formatParams() {
        return String.format("[w:%d h:%d fr:%d pos:%d tex:%b cam2:%b faceae:%b wideangle:%b antishake:%b vp_dyfps:%b minfps:%d]", Integer.valueOf(this.mParam.width), Integer.valueOf(this.mParam.height), Integer.valueOf(this.mParam.fps), Integer.valueOf(this.mParam.pos), Boolean.valueOf(this.mParam.useTexture), Boolean.valueOf(this.mParam.camera2), Boolean.valueOf(this.mParam.faceAE), Boolean.valueOf(this.mParam.wideAngle), Boolean.valueOf(this.mParam.antiShake), Boolean.valueOf(this.mParam.enable_dynamic_fps), Integer.valueOf(this.mParam.min_dynamic_fps));
    }

    public static CamDevInfo[] getCameraList() {
        int i;
        if (DeviceSupportCamera2()) {
            return getCameraListByCamera2();
        }
        int numberOfCameras = Camera.getNumberOfCameras();
        CamDevInfo[] camDevInfoArr = new CamDevInfo[numberOfCameras];
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            try {
                Camera.getCameraInfo(i2, cameraInfo);
                String str = "back";
                if (cameraInfo.facing == 1) {
                    str = "front";
                    i = 0;
                } else {
                    i = 1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Camera ");
                sb.append(i2);
                sb.append(", Facing ");
                sb.append(str);
                sb.append(", Orientation ");
                sb.append(cameraInfo.orientation);
                String strRelease = StringBuilderCache.release(sb);
                camDevInfoArr[i2] = new CamDevInfo(Integer.toString(i2), strRelease, i);
                LogCallback logCallback = mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VECAM-camera name: ");
                sb2.append(strRelease);
                sb2.append(", camera id: ");
                sb2.append(i2);
                logCallback.Log((byte) 2, "toSvr", StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper", "getCameraList", "java/lang/Exception", ProfileManager.VERSION);
                LogCallback logCallback2 = mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("VECAM-exception: ");
                sb3.append(e.toString());
                logCallback2.Log((byte) 1, "toSvr", StringBuilderCache.release(sb3));
                return null;
            }
        }
        return camDevInfoArr;
    }

    public static CamDevInfo[] getCameraListByCamera2() throws CameraAccessException {
        int iIntValue;
        CameraManager cameraManager = (CameraManager) ContextUtils.getApplicationContext().getSystemService("camera");
        CamDevInfo[] camDevInfoArr = null;
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            camDevInfoArr = new CamDevInfo[cameraIdList.length];
            for (int i = 0; i < cameraIdList.length; i++) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(cameraIdList[i]);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                if (num == null) {
                    mLogger.Log((byte) 1, "toSvr", "VECAM-facing is null");
                } else {
                    if (num2 == null) {
                        mLogger.Log((byte) 1, "toSvr", "VECAM-orientation is null");
                        iIntValue = 0;
                    } else {
                        iIntValue = num2.intValue();
                    }
                    int iIntValue2 = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Camera ");
                    sb.append(i);
                    sb.append(", Facing ");
                    sb.append(iIntValue2);
                    sb.append(", Orientation ");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    camDevInfoArr[i] = new CamDevInfo(cameraIdList[i], strRelease, iIntValue2);
                    LogCallback logCallback = mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("VECAM-camera name: ");
                    sb2.append(strRelease);
                    sb2.append(", camera id: ");
                    sb2.append(cameraIdList[i]);
                    sb2.append(",Facing: ");
                    sb2.append(num);
                    logCallback.Log((byte) 2, "toSvr", StringBuilderCache.release(sb2));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper", "getCameraListByCamera2", "java/lang/Exception", ProfileManager.VERSION);
            LogCallback logCallback2 = mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VECAM-exception: ");
            sb3.append(e.toString());
            logCallback2.Log((byte) 1, "toSvr", StringBuilderCache.release(sb3));
        }
        return camDevInfoArr;
    }

    public void stopCapture() throws InterruptedException {
        LogCallback logCallback = mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camid: ");
        sb.append(this.mParam.camid);
        sb.append(", nativeobj: ");
        sb.append(this.mNativeObj);
        sb.append("stopCapture...");
        logCallback.Log((byte) 2, "toSvr", StringBuilderCache.release(sb));
        if (this.mCamState.get() == 0) {
            LogCallback logCallback2 = mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("camid: ");
            sb2.append(this.mParam.camid);
            sb2.append(", nativeobj: ");
            sb2.append(this.mNativeObj);
            sb2.append("stopCapture have stopped.");
            logCallback2.Log((byte) 2, "toSvr", StringBuilderCache.release(sb2));
            return;
        }
        C1767280vyt c1767280vyt = this.mCamera;
        if (c1767280vyt != null) {
            c1767280vyt.LJIIIZ();
            C1767280vyt c1767280vyt2 = this.mCamera;
            c1767280vyt2.getClass();
            TECameraServer tECameraServer = TECameraServer.INSTANCE;
            tECameraServer.registerFpsConfigListener(null);
            tECameraServer.disConnect(c1767280vyt2, null);
        }
        FrameListener frameListener = this.mFrameListener;
        if (frameListener != null) {
            frameListener.shutdown();
            this.mFrameListener = null;
        }
        this.mCamState.set(0);
        LogCallback logCallback3 = mLogger;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("camid: ");
        sb3.append(this.mParam.camid);
        sb3.append(", nativeobj: ");
        sb3.append(this.mNativeObj);
        sb3.append("stopCapture done.");
        logCallback3.Log((byte) 2, "toSvr", StringBuilderCache.release(sb3));
    }

    public class EventObserver implements InterfaceC1768100w0D {
        @Override // X.InterfaceC1768100w0D
        public /* bridge */ /* synthetic */ void onInfoForTrack(int i, int i2, String str, long j) {
        }

        public EventObserver() {
        }

        @Override // X.InterfaceC1768100w0D
        public void onCaptureStopped(int i) {
            LogCallback logCallback = VECameraWrapper.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camid: ");
            sb.append(VECameraWrapper.this.mParam.camid);
            sb.append(", nativeobj: ");
            sb.append(VECameraWrapper.this.mNativeObj);
            sb.append("CameraObserver.onCaptureStopped");
            logCallback.Log((byte) 2, "toSvr", StringBuilderCache.release(sb));
            VECameraWrapper.this.safeNativeOnCaptureStopped();
        }

        @Override // X.InterfaceC1768100w0D
        public void onError(int i, String str) {
            LogCallback logCallback = VECameraWrapper.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camid: ");
            sb.append(VECameraWrapper.this.mParam.camid);
            sb.append(", nativeobj: ");
            sb.append(VECameraWrapper.this.mNativeObj);
            sb.append("CameraObserver.onError, err=");
            sb.append(Integer.toString(i));
            sb.append(" msg=");
            sb.append(str);
            logCallback.Log((byte) 2, "toSvr", StringBuilderCache.release(sb));
            VECameraWrapper.this.safeNativeOnCaptureError(i, str);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00b6  */
        @Override // X.InterfaceC1768100w0D
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onCaptureStarted(int r14, int r15) {
            /*
                r13 = this;
                com.ss.bytertc.media.VECameraWrapper$LogCallback r5 = com.ss.bytertc.media.VECameraWrapper.mLogger
                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r6 = "camid: "
                r2.append(r6)
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                com.ss.bytertc.media.VECameraWrapper$CamParam r0 = r0.mParam
                java.lang.String r0 = r0.camid
                r2.append(r0)
                java.lang.String r4 = ", nativeobj: "
                r2.append(r4)
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                long r0 = r0.mNativeObj
                r2.append(r0)
                java.lang.String r0 = "CameraObserver.onCaptureStarted ret = "
                r2.append(r0)
                r2.append(r15)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                java.lang.String r0 = "toSvr"
                r3 = 2
                r5.Log(r3, r0, r1)
                if (r15 != 0) goto La3
                com.ss.android.ttvecamera.TEFrameSizei r8 = new com.ss.android.ttvecamera.TEFrameSizei
                com.ss.bytertc.media.VECameraWrapper r5 = com.ss.bytertc.media.VECameraWrapper.this
                com.ss.bytertc.media.VECameraWrapper$CamParam r2 = r5.mParam
                int r1 = r2.width
                int r0 = r2.height
                r8.<init>(r1, r0)
                boolean r0 = r2.useTexture
                if (r0 == 0) goto La4
                com.ss.bytertc.media.VECameraWrapper$FrameListener r9 = r5.mFrameListener
                if (r9 == 0) goto Lb6
                android.graphics.SurfaceTexture r11 = r9.mSurfaceTexture
                if (r11 == 0) goto Lb6
                X.0vzZ r7 = new X.0vzZ
                r10 = 1
                int r12 = r9.mTexId
                r7.<init>(r8, r9, r10, r11, r12)
            L56:
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                X.0vyt r0 = r0.mCamera
                if (r0 == 0) goto La3
                if (r7 == 0) goto La3
                int r7 = r0.LIZIZ(r7)
                com.ss.bytertc.media.VECameraWrapper$LogCallback r5 = com.ss.bytertc.media.VECameraWrapper.mLogger
                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                r2.append(r6)
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                com.ss.bytertc.media.VECameraWrapper$CamParam r0 = r0.mParam
                java.lang.String r0 = r0.camid
                r2.append(r0)
                r2.append(r4)
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                long r0 = r0.mNativeObj
                r2.append(r0)
                java.lang.String r0 = "addCameraProvider rst ="
                r2.append(r0)
                java.lang.String r0 = java.lang.String.valueOf(r7)
                r2.append(r0)
                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                r1 = 8
                java.lang.String r0 = ""
                r5.Log(r1, r0, r2)
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                X.0vyt r0 = r0.mCamera
                r0.LJIIIIZZ()
                com.ss.bytertc.media.VECameraWrapper r0 = com.ss.bytertc.media.VECameraWrapper.this
                java.util.concurrent.atomic.AtomicInteger r0 = r0.mCamState
                r0.set(r3)
            La3:
                return
            La4:
                com.ss.bytertc.media.VECameraWrapper$FrameListener r2 = r5.mFrameListener
                if (r2 == 0) goto Lb6
                X.0vzZ r7 = new X.0vzZ
                android.graphics.SurfaceTexture r1 = new android.graphics.SurfaceTexture
                r0 = 0
                r1.<init>(r0)
                com.ss.android.ttvecamera.TECameraFrame$ETEPixelFormat r0 = com.ss.android.ttvecamera.TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21
                r7.<init>(r8, r2, r1, r0)
                goto L56
            Lb6:
                r7 = 0
                goto L56
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.media.VECameraWrapper.EventObserver.onCaptureStarted(int, int):void");
        }

        @Override // X.InterfaceC1768100w0D
        public void onInfo(int i, int i2, String str) {
            LogCallback logCallback = VECameraWrapper.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camid: ");
            sb.append(VECameraWrapper.this.mParam.camid);
            sb.append(", nativeobj: ");
            sb.append(VECameraWrapper.this.mNativeObj);
            sb.append("CameraObserver.onInfo, type=");
            sb.append(Integer.toString(i));
            sb.append(" msg=");
            sb.append(str);
            logCallback.Log((byte) 2, "", StringBuilderCache.release(sb));
            if (i == 1 && VECameraWrapper.this.mCamera != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("camera_support_fps_range", null);
                TECameraSettings tECameraSettings = VECameraWrapper.this.mCamera.LIZ;
                if (tECameraSettings == null) {
                    C1766350vxO.LIZIZ("TECameraCapture", "query features failed, maybe not connet");
                } else {
                    TECameraServer.INSTANCE.queryFeatures(tECameraSettings.K, bundle);
                }
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("camera_support_fps_range");
                if (parcelableArrayList != null) {
                    LogCallback logCallback2 = VECameraWrapper.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("camid: ");
                    sb2.append(VECameraWrapper.this.mParam.camid);
                    sb2.append(", nativeobj: ");
                    sb2.append(VECameraWrapper.this.mNativeObj);
                    sb2.append(parcelableArrayList.toString());
                    logCallback2.Log((byte) 2, "toSvr", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public int enableCameraTorch(boolean z) {
        if (this.mCamState.get() != 2) {
            return 0;
        }
        C1767280vyt c1767280vyt = this.mCamera;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.toggleTorch(c1767280vyt, z);
        return 0;
    }

    public void safeNativeOnFrameCaptured(VideoFrame videoFrame) {
        synchronized (this) {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeOnFrameCaptured(j, videoFrame);
            }
        }
    }

    public int setCameraZoomRatio(float f) {
        if (this.mCamState.get() != 2) {
            return -1;
        }
        ZoomCallback zoomCallback = new ZoomCallback(null);
        C1767280vyt c1767280vyt = this.mCamera;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.startZoom(c1767280vyt, f, zoomCallback);
        return 0;
    }

    public int getCameraSensorOrientations(boolean z) {
        int i;
        if (z) {
            i = 270;
        } else {
            i = 90;
        }
        Camera.CameraInfo[] cameraInfoArr = this.mCamInfoList;
        if (cameraInfoArr == null) {
            return i;
        }
        for (Camera.CameraInfo cameraInfo : cameraInfoArr) {
            int i2 = cameraInfo.facing;
            if (i2 == 1) {
                if (z) {
                    return cameraInfo.orientation;
                }
            } else {
                if (i2 == 0 && !z) {
                    return cameraInfo.orientation;
                }
            }
        }
        return i;
    }

    public int setExposureCompensation(float f) {
        int iFloor;
        if (f < -1.0f || f > 1.0f || this.mCamState.get() != 2) {
            return -1;
        }
        C1767280vyt c1767280vyt = this.mCamera;
        c1767280vyt.getClass();
        TECameraServer tECameraServer = TECameraServer.INSTANCE;
        if (!tECameraServer.isSupportedExposureCompensation(c1767280vyt)) {
            return -1;
        }
        C1767280vyt c1767280vyt2 = this.mCamera;
        c1767280vyt2.getClass();
        C632030Oju cameraECInfo = tECameraServer.getCameraECInfo(c1767280vyt2);
        if (f < 0.0f) {
            iFloor = (int) Math.ceil(-Math.abs(cameraECInfo.LIZJ * f));
        } else {
            iFloor = 0;
        }
        if (f > 0.0f) {
            iFloor = (int) Math.floor(Math.abs(f * cameraECInfo.LIZ));
        }
        C1767280vyt c1767280vyt3 = this.mCamera;
        c1767280vyt3.getClass();
        tECameraServer.setExposureCompensation(c1767280vyt3, iFloor);
        return 0;
    }

    public void startCapture(CamParam camParam) throws InterruptedException, CameraAccessException {
        int i;
        int iMin;
        Camera.CameraInfo cameraInfo;
        boolean z = false;
        if (isMTKandAndroid12()) {
            camParam.useTexture = false;
        }
        if (this.mCamState.get() != 0) {
            return;
        }
        this.mCamState.set(1);
        this.mParam = camParam;
        Context applicationContext = ContextUtils.getApplicationContext();
        this.mContext = applicationContext;
        if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.CAMERA") != 0) {
            safeNativeOnCaptureError(-408, "camera disabled");
            return;
        }
        LogCallback logCallback = mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("camid: ");
        sb.append(this.mParam.camid);
        sb.append(", nativeobj: ");
        sb.append(this.mNativeObj);
        sb.append("startCapture - input params ");
        sb.append(formatParams());
        logCallback.Log((byte) 8, "toSvr", StringBuilderCache.release(sb));
        LogCallback logCallback2 = mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("camid: ");
        sb2.append(this.mParam.camid);
        sb2.append(", nativeobj: ");
        sb2.append(this.mNativeObj);
        sb2.append("VECAM-mParam width: ");
        sb2.append(this.mParam.width);
        sb2.append(", height: ");
        sb2.append(this.mParam.height);
        sb2.append(", fps: ");
        sb2.append(this.mParam.fps);
        sb2.append(", camid: ");
        sb2.append(this.mParam.camid);
        sb2.append(", useTexture: ");
        sb2.append(this.mParam.useTexture);
        sb2.append(", pos: ");
        sb2.append(this.mParam.pos);
        sb2.append(", camera2: ");
        sb2.append(this.mParam.camera2);
        sb2.append(", faceAE: ");
        sb2.append(this.mParam.faceAE);
        sb2.append(", wideAngle: ");
        sb2.append(this.mParam.wideAngle);
        sb2.append(", antiShake: ");
        sb2.append(this.mParam.antiShake);
        sb2.append(", enable_dynamic_fps: ");
        sb2.append(this.mParam.enable_dynamic_fps);
        sb2.append(", min_dynamic_fps: ");
        sb2.append(this.mParam.min_dynamic_fps);
        logCallback2.Log((byte) 2, "toSvr", StringBuilderCache.release(sb2));
        this.mCamInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        this.mCamInfoList = new Camera.CameraInfo[numberOfCameras];
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            try {
                this.mCamInfoList[i2] = new Camera.CameraInfo();
                Camera.getCameraInfo(i2, this.mCamInfoList[i2]);
                LogCallback logCallback3 = mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("camid: ");
                sb3.append(this.mParam.camid);
                sb3.append(", nativeobj: ");
                sb3.append(this.mNativeObj);
                sb3.append("VECAM-CamInfoList ");
                sb3.append(i2);
                sb3.append(" = facing: ");
                sb3.append(this.mCamInfoList[i2].facing);
                sb3.append(", orientation: ");
                sb3.append(this.mCamInfoList[i2].orientation);
                logCallback3.Log((byte) 2, "toSvr", StringBuilderCache.release(sb3));
                cameraInfo = this.mCamInfoList[i2];
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.med.VECameraWrapper", "stcap", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (cameraInfo.facing == this.mParam.pos) {
                this.mCamInfo = cameraInfo;
                LogCallback logCallback4 = mLogger;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("camid: ");
                sb4.append(this.mParam.camid);
                sb4.append(", nativeobj: ");
                sb4.append(this.mNativeObj);
                sb4.append("VECAM-update mCamInfo is ");
                sb4.append(i2);
                logCallback4.Log((byte) 2, "toSvr", StringBuilderCache.release(sb4));
                break;
            }
            continue;
        }
        LogCallback logCallback5 = mLogger;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("camid: ");
        sb5.append(this.mParam.camid);
        sb5.append(", nativeobj: ");
        sb5.append(this.mNativeObj);
        sb5.append("VECAM-current select mCamInfo facing: ");
        sb5.append(this.mCamInfo.facing);
        sb5.append(", orientation: ");
        sb5.append(this.mCamInfo.orientation);
        logCallback5.Log((byte) 2, "toSvr", StringBuilderCache.release(sb5));
        updateCameraCharacteristics();
        this.mFrameListener = new FrameListener();
        this.mEventObserver = new EventObserver();
        this.mFrameListener.startup();
        CamParam camParam2 = this.mParam;
        if (!camParam2.useTexture) {
            camParam2.camera2 = false;
        }
        LogCallback logCallback6 = mLogger;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("camid: ");
        sb6.append(this.mParam.camid);
        sb6.append(", nativeobj: ");
        sb6.append(this.mNativeObj);
        sb6.append("VECAM-current select mParam.camera2: ");
        sb6.append(this.mParam.camera2);
        logCallback6.Log((byte) 2, "toSvr", StringBuilderCache.release(sb6));
        LogCallback logCallback7 = mLogger;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("camid: ");
        sb7.append(this.mParam.camid);
        sb7.append(", nativeobj: ");
        sb7.append(this.mNativeObj);
        sb7.append("startCapture - actual params ");
        sb7.append(formatParams());
        logCallback7.Log((byte) 8, "toSvr", StringBuilderCache.release(sb7));
        if (this.mParam.camera2) {
            i = 2;
        } else {
            i = 1;
        }
        Context context = this.mContext;
        CamParam camParam3 = this.mParam;
        TECameraSettings tECameraSettings = new TECameraSettings(context, i, camParam3.width, camParam3.height);
        this.mVESettings = tECameraSettings;
        CamParam camParam4 = this.mParam;
        tECameraSettings.d = camParam4.pos;
        tECameraSettings.y = 30;
        tECameraSettings.x1 = true;
        int i3 = camParam4.min_dynamic_fps;
        if (i3 <= 0) {
            i3 = 7;
        }
        if (camParam4.enable_dynamic_fps) {
            iMin = Math.min(i3, camParam4.fps);
        } else {
            iMin = camParam4.fps;
        }
        TECameraSettings tECameraSettings2 = this.mVESettings;
        tECameraSettings2.L = this.mParam.camid;
        tECameraSettings2.c = new TEFrameRateRange(iMin, this.mParam.fps);
        LogCallback logCallback8 = mLogger;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("camid: ");
        sb8.append(this.mParam.camid);
        sb8.append(", nativeobj: ");
        sb8.append(this.mNativeObj);
        sb8.append("enable_dynamic_fps:");
        sb8.append(this.mParam.enable_dynamic_fps);
        sb8.append(" fpsRange min:");
        sb8.append(iMin);
        sb8.append(" max:");
        sb8.append(this.mParam.fps);
        logCallback8.Log((byte) 2, "toSvr", StringBuilderCache.release(sb8));
        TECameraSettings tECameraSettings3 = this.mVESettings;
        tECameraSettings3.f8350m = false;
        if (this.mParam.faceAE) {
            tECameraSettings3.f8346J.putInt("useCameraFaceDetect", 3);
        }
        TECameraSettings tECameraSettings4 = this.mVESettings;
        tECameraSettings4.q = true;
        tECameraSettings4.T = true;
        Bundle bundle = tECameraSettings4.f8346J;
        if (this.mParam.template_type == 1) {
            z = true;
        }
        bundle.putBoolean("enablePreviewTemplate", z);
        this.mCamera = new C1767280vyt(this.mEventObserver, null);
        C1767280vyt.LJFF((byte) 31, mLogger);
        this.mCamera.LIZLLL = new InterfaceC628420Oe5() { // from class: com.ss.bytertc.media.VECameraWrapper.1
            @Override // X.InterfaceC628420Oe5
            public TEFrameSizei getPreviewSize(List<TEFrameSizei> list) {
                RXPixelFormat rXPixelFormat;
                if (list.size() == 0) {
                    return null;
                }
                LogCallback logCallback9 = VECameraWrapper.mLogger;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("camid: ");
                sb9.append(VECameraWrapper.this.mParam.camid);
                sb9.append(", nativeobj: ");
                sb9.append(VECameraWrapper.this.mNativeObj);
                sb9.append("supportPreviewSizes:");
                sb9.append(list.toString());
                logCallback9.Log((byte) 8, "toSvr", StringBuilderCache.release(sb9));
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < list.size(); i4++) {
                    TEFrameSizei tEFrameSizei = list.get(i4);
                    if (tEFrameSizei.a >= VECameraWrapper.this.mParam.width) {
                        arrayList.add(tEFrameSizei);
                    }
                }
                int size = arrayList.size();
                List<TEFrameSizei> list2 = arrayList;
                if (size == 0) {
                    list2 = list;
                }
                TEFrameSizei tEFrameSizei2 = list2.get(0);
                int iAbs = Math.abs(VECameraWrapper.this.mParam.width - tEFrameSizei2.a) + Math.abs(VECameraWrapper.this.mParam.height - tEFrameSizei2.b);
                for (int i5 = 1; i5 < list2.size(); i5++) {
                    TEFrameSizei tEFrameSizei3 = list2.get(i5);
                    int iAbs2 = Math.abs(VECameraWrapper.this.mParam.width - tEFrameSizei3.a) + Math.abs(VECameraWrapper.this.mParam.height - tEFrameSizei3.b);
                    if (iAbs2 < iAbs) {
                        tEFrameSizei2 = tEFrameSizei3;
                        iAbs = iAbs2;
                    }
                }
                VECameraWrapper vECameraWrapper = VECameraWrapper.this;
                int i6 = tEFrameSizei2.a;
                int i7 = tEFrameSizei2.b;
                TEFrameRateRange tEFrameRateRange = vECameraWrapper.mVESettings.c;
                int i8 = tEFrameRateRange.a;
                int i9 = tEFrameRateRange.b;
                if (vECameraWrapper.mParam.useTexture) {
                    rXPixelFormat = RXPixelFormat.kTextureOES;
                } else {
                    rXPixelFormat = RXPixelFormat.kNv21;
                }
                vECameraWrapper.safeNativeOnCaptureFormatSelected(i6, i7, i8, i9, rXPixelFormat.value(), list.toString());
                return tEFrameSizei2;
            }
        };
        this.mCamera.LIZJ(this.mVESettings, null);
    }

    public class ZoomCallback implements InterfaceC1768770w1I {
        public float mMaxZoom = 1.0f;
        public CountDownLatch mSigFinish;
        public boolean mSupportZoom;

        @Override // X.InterfaceC1768770w1I
        public boolean enableSmooth() {
            return true;
        }

        @Override // X.InterfaceC1768770w1I
        public void onChange(int i, float f, boolean z) {
        }

        public ZoomCallback(CountDownLatch countDownLatch) {
            this.mSigFinish = countDownLatch;
        }

        @Override // X.InterfaceC1768770w1I
        public void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
            this.mSupportZoom = z;
            this.mMaxZoom = f;
            CountDownLatch countDownLatch = this.mSigFinish;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public void safeNativeOnCaptureError(int i, String str) {
        synchronized (this) {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeOnCaptureError(j, i, str);
            }
        }
    }

    public int setExposurePoint(float f, float f2) {
        if (this.mCamState.get() == 2 && this.mIsExposurePointSupported) {
            return focusAtPointImpl(f, f2, false, true);
        }
        return -1;
    }

    public int setFocusPoint(float f, float f2) {
        if (this.mCamState.get() == 2 && this.mIsFocusPointSupported) {
            return focusAtPointImpl(f, f2, true, true);
        }
        return -1;
    }

    public VECameraWrapper(long j, EglBase.Context context) {
        this.mSharedCtx = null;
        this.mNativeObj = j;
        this.mSharedCtx = context;
    }

    private int focusAtPointImpl(float f, float f2, boolean z, boolean z2) {
        int i;
        int i2;
        if (this.mCamState.get() != 2 || (i = this.mActWidth) == 0 || (i2 = this.mActHeight) == 0) {
            return -1;
        }
        TEFocusSettings tEFocusSettings = new TEFocusSettings(i, i2, (int) (i * f), (int) (i2 * f2), 1.0f);
        tEFocusSettings.LJIIJ = TEFocusSettings.CoordinatesMode.ORIGINAL_FRAME;
        tEFocusSettings.LJI = z;
        tEFocusSettings.LJII = z2;
        C1767280vyt c1767280vyt = this.mCamera;
        c1767280vyt.getClass();
        tEFocusSettings.LJFF = System.currentTimeMillis();
        TECameraServer.INSTANCE.focusAtPoint(c1767280vyt, tEFocusSettings);
        return 0;
    }

    public void safeNativeOnCaptureFormatSelected(int i, int i2, int i3, int i4, int i5, String str) {
        synchronized (this) {
            long j = this.mNativeObj;
            if (j != 0) {
                nativeOnCaptureFormatSelected(j, i, i2, i3, i4, i5, str);
            }
        }
    }

    public static class CamParam {
        public boolean antiShake;
        public boolean camera2;
        public String camid;
        public boolean enable_dynamic_fps;
        public boolean faceAE;
        public int fps;
        public int height;
        public int min_dynamic_fps;
        public int pos;
        public int template_type;
        public boolean useTexture;
        public boolean wideAngle;
        public int width;

        public CamParam(int i, int i2, int i3, int i4, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i5, int i6) {
            this.width = i;
            this.height = i2;
            this.fps = i3;
            this.pos = i4;
            this.camid = str;
            this.useTexture = z;
            this.camera2 = z2;
            this.template_type = i6;
            this.faceAE = z3;
            this.wideAngle = z4;
            this.antiShake = z5;
            this.enable_dynamic_fps = z6;
            this.min_dynamic_fps = i5;
        }
    }
}
