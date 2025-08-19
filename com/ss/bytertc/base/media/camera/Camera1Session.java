package com.ss.bytertc.base.media.camera;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.video.NV21Buffer;
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.VideoFrame;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.base.media.Size;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.VideoSink;
import com.ss.bytertc.base.media.camera.CameraEnumerationAndroid;
import com.ss.bytertc.base.media.camera.CameraSession;
import com.ss.bytertc.base.media.camera.CameraVideoCapturer;
import com.xiaomi.push.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes30.dex */
public class Camera1Session implements CameraSession, Camera.FaceDetectionListener {
    public static int sMinFramerate;
    public final Context applicationContext;
    public final Camera camera;
    public final int cameraId;
    public final Handler cameraThreadHandler;
    public final CameraEnumerationAndroid.CaptureFormat captureFormat;
    public final boolean captureToTexture;
    public final long constructionTimeNs;
    public final CameraSession.Events events;
    public boolean firstFrameReported;
    public int gravityOrientation;
    public final Sensor gravitySensor;
    public final Camera.CameraInfo info;
    public boolean isDesktopMode;
    public int mDisplayRotationCheckCounter;
    public boolean mEnableFaceAE;
    public boolean mEnableFollowGravity;
    public boolean mFaceDetectStarted;
    public int mLastDisplayRotation;
    public int mLastValidDisplayRotation;
    public final int scaleHeight;
    public final int scaleWidth;
    public final SensorManager sensorManager;
    public SessionState state;
    public final SurfaceTextureHelper surfaceTextureHelper;
    public final SensorEventListener gravityEventListener = new SensorEventListener() { // from class: com.ss.bytertc.base.media.camera.Camera1Session.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float fAbs = Math.abs(f);
            float fAbs2 = Math.abs(f2);
            if (Math.abs(fAbs - fAbs2) < 4.0d) {
                return;
            }
            if (fAbs >= fAbs2) {
                if (f >= 0.0f) {
                    Camera1Session.this.gravityOrientation = CameraSession.UIDeviceOrientation.LandscapeRight.value();
                    return;
                } else {
                    Camera1Session.this.gravityOrientation = CameraSession.UIDeviceOrientation.LandscapeLeft.value();
                    return;
                }
            }
            if (f2 >= 0.0f) {
                Camera1Session.this.gravityOrientation = CameraSession.UIDeviceOrientation.Portrait.value();
            } else {
                Camera1Session.this.gravityOrientation = CameraSession.UIDeviceOrientation.PortraitUpsideDown.value();
            }
        }
    };
    public CameraVideoCapturer.ORIENTATION_MODE mOrientation = CameraVideoCapturer.ORIENTATION_MODE.ORIENTATION_MODE_ADAPTIVE;

    public enum SessionState {
        RUNNING,
        STOPPED
    }

    /* renamed from: com_ss_bytertc_base_media_camera_Camera1Session_-1232041862_android_hardware_Camera_open, reason: not valid java name */
    public static Camera m1018xa4016605(int i) {
        if (HeliosOptimize.shouldSkip(100100, Camera.class)) {
            return Camera.open(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
            return Camera.open(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
        extraInfo.setHashTokenValue(-1232041862);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Camera) resultPreInvoke.getReturnValue();
        }
        Camera cameraOpen = Camera.open(i);
        heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
        return cameraOpen;
    }

    /* renamed from: com_ss_bytertc_base_media_camera_Camera1Session_-1232041862_android_hardware_Camera_release, reason: not valid java name */
    public static void m1019xb0c8a6c(Camera camera) {
        if (HeliosOptimize.shouldSkip(100101, camera)) {
            camera.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100101, camera, objArr)) {
            camera.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1232041862);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            camera.release();
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, null, extraInfo, true);
        }
    }

    /* renamed from: com_ss_bytertc_base_media_camera_Camera1Session_-1816681938_android_hardware_SensorManager_registerListener, reason: not valid java name */
    public static boolean m1020x7d9bea96(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-1816681938);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public static int com_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(1728870443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    public static List com_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1728870443);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static void com_ss_bytertc_base_media_camera_Camera1Session_1894644726_android_hardware_Camera_release(Camera camera) {
        if (HeliosOptimize.shouldSkip(100101, camera)) {
            camera.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100101, camera, objArr)) {
            camera.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1894644726);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            camera.release();
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, null, extraInfo, true);
        }
    }

    @Override // android.hardware.Camera.FaceDetectionListener
    public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
    }

    private void listenForBytebufferFrames() {
        this.camera.setPreviewCallbackWithBuffer(new AnonymousClass3());
    }

    private void listenForTextureFrames() {
        this.surfaceTextureHelper.startListening(new VideoSink() { // from class: X.0wB3
            @Override // com.ss.bytertc.base.media.VideoSink
            public final void onFrame(VideoFrame videoFrame) {
                this.a.lambda$listenForTextureFrames$0(videoFrame);
            }
        });
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public int getDeviceOrientation() {
        if (!this.mEnableFollowGravity) {
            return CameraSession.CC.getDeviceUIOrientation(ContextUtils.getApplicationContext());
        }
        return this.gravityOrientation;
    }

    public void checkIsOnCameraThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.cameraThreadHandler.getLooper())) {
        } else {
            throw new IllegalStateException("Wrong thread");
        }
    }

    public int getGravityOrientation() {
        int i = this.gravityOrientation;
        Camera.CameraInfo cameraInfo = this.info;
        if (cameraInfo.facing == 1) {
            i = 360 - i;
        }
        return (cameraInfo.orientation + i) % 360;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public boolean isCameraTorchSupported() {
        checkIsOnCameraThread();
        Context context = this.applicationContext;
        if (context != null) {
            return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        }
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public float getCameraZoomMaxRatio() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("turn on flash light camera1, cameraId:");
        sb.append(this.cameraId);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        if (this.state != SessionState.STOPPED && isCameraZoomSupported()) {
            return this.camera.getParameters().getMaxZoom();
        }
        return 1.0f;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public boolean isCameraZoomSupported() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("turn on flash light camera1, cameraId:");
        sb.append(this.cameraId);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        if (this.state == SessionState.STOPPED) {
            return false;
        }
        Camera.Parameters parameters = this.camera.getParameters();
        if (!parameters.isZoomSupported() && !parameters.isSmoothZoomSupported()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void stop() throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stop camera1 session on camera ");
        sb.append(this.cameraId);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        if (this.state != SessionState.STOPPED) {
            long jNanoTime = System.nanoTime();
            stopInternal();
            TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
        }
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void turnOffFlashLight() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("turn on flash light camera1, cameraId:");
        sb.append(this.cameraId);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        if (this.info.facing == 1) {
            RXLogging.w("Camera1Session", "front camera not support flash light");
        } else if (this.state != SessionState.STOPPED) {
            Camera.Parameters parameters = this.camera.getParameters();
            parameters.setFlashMode("off");
            this.camera.setParameters(parameters);
        }
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void turnOnFlashLight() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("turn on flash light camera1, cameraId:");
        sb.append(this.cameraId);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        if (this.info.facing == 1) {
            RXLogging.w("Camera1Session", "front camera not support flash light");
        } else if (this.state != SessionState.STOPPED) {
            Camera.Parameters parameters = this.camera.getParameters();
            parameters.setFlashMode("torch");
            this.camera.setParameters(parameters);
        }
    }

    public int getFrameOrientation() {
        int deviceUIOrientation = CameraSession.CC.getDeviceUIOrientation(this.applicationContext);
        int i = this.mLastValidDisplayRotation;
        int i2 = this.mDisplayRotationCheckCounter;
        if (i2 > 0) {
            this.mDisplayRotationCheckCounter = i2 - 1;
        } else if (i2 == 0) {
            if (!isInForeground(this.applicationContext)) {
                i = this.mLastValidDisplayRotation;
            } else {
                i = deviceUIOrientation;
            }
            this.mDisplayRotationCheckCounter = -1;
        } else if (deviceUIOrientation != this.mLastDisplayRotation) {
            int i3 = sMinFramerate;
            if (i3 > 0) {
                this.mDisplayRotationCheckCounter = i3;
            } else {
                this.mDisplayRotationCheckCounter = 5;
            }
        }
        this.mLastDisplayRotation = deviceUIOrientation;
        this.mLastValidDisplayRotation = i;
        Camera.CameraInfo cameraInfo = this.info;
        if (cameraInfo.facing != 0) {
            i = 360 - i;
        }
        return (cameraInfo.orientation + i) % 360;
    }

    public void stopInternal() throws IOException {
        RXLogging.w("Camera1Session", "Stop internal");
        checkIsOnCameraThread();
        SessionState sessionState = this.state;
        SessionState sessionState2 = SessionState.STOPPED;
        if (sessionState == sessionState2) {
            RXLogging.w("Camera1Session", "Camera is already stopped");
            return;
        }
        this.state = sessionState2;
        this.surfaceTextureHelper.stopListening();
        try {
            if (this.mFaceDetectStarted) {
                this.camera.stopFaceDetection();
            }
            this.camera.stopPreview();
            if (this.mEnableFollowGravity) {
                enableFollowGravity(false);
            }
            if (this.captureToTexture) {
                this.camera.setPreviewTexture(null);
            }
            com_ss_bytertc_base_media_camera_Camera1Session_1894644726_android_hardware_Camera_release(this.camera);
            this.events.onCameraClosed(this);
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam3", "stoint1", "java/lang/Error", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.cam1.cam3", "stoint1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        RXLogging.w("Camera1Session", "Stop done");
    }

    private void startCapturing() throws IOException {
        boolean z;
        RXLogging.w("Camera1Session", "Start capturing");
        checkIsOnCameraThread();
        this.state = SessionState.RUNNING;
        this.camera.setErrorCallback(new Camera.ErrorCallback() { // from class: com.ss.bytertc.base.media.camera.Camera1Session.2
            @Override // android.hardware.Camera.ErrorCallback
            public void onError(int i, Camera camera) throws IOException {
                String strRelease;
                if (i == 100) {
                    strRelease = "CAMERA_ERROR_SERVER_DIED";
                } else if (i == 2) {
                    strRelease = "CAMERA_ERROR_EVICTED";
                } else if (i == 1) {
                    strRelease = "CAMERA_ERROR_UNKNOWN";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Camera error: ");
                    sb.append(i);
                    strRelease = StringBuilderCache.release(sb);
                }
                RXLogging.e("Camera1Session", strRelease);
                Camera1Session.this.stopInternal();
                Camera1Session camera1Session = Camera1Session.this;
                camera1Session.events.onCameraError(camera1Session, strRelease);
            }
        });
        if (this.captureToTexture) {
            listenForTextureFrames();
        } else {
            listenForBytebufferFrames();
        }
        try {
            this.camera.startPreview();
            int maxNumDetectedFaces = this.camera.getParameters().getMaxNumDetectedFaces();
            RXLogging.i("Camera1Session", "supportedFaces is " + maxNumDetectedFaces);
            if (maxNumDetectedFaces > 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.mEnableFaceAE && z) {
                this.camera.setFaceDetectionListener(this);
                this.camera.startFaceDetection();
                this.mFaceDetectStarted = true;
            }
            if (this.mEnableFaceAE && !z) {
                RXLogging.w("Camera1Session", "mEnableFaceAE is ture but camera not support faceae");
            }
            if (this.mEnableFollowGravity) {
                enableFollowGravity(true);
            }
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam3", "stcap7", "java/lang/RuntimeException", ProfileManager.VERSION);
            stopInternal();
            this.events.onCameraError(this, e.getMessage());
        }
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void setOrientationMode(CameraVideoCapturer.ORIENTATION_MODE orientation_mode) {
        this.mOrientation = orientation_mode;
    }

    /* renamed from: com.ss.bytertc.base.media.camera.Camera1Session$3, reason: invalid class name */
    public class AnonymousClass3 implements Camera.PreviewCallback {
        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreviewFrame$0(byte[] bArr) {
            Camera1Session camera1Session = Camera1Session.this;
            if (camera1Session.state == SessionState.RUNNING) {
                camera1Session.camera.addCallbackBuffer(bArr);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreviewFrame$1(final byte[] bArr) {
            Camera1Session.this.cameraThreadHandler.post(new Runnable() { // from class: X.0wB2
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onPreviewFrame$0(bArr);
                }
            });
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(final byte[] bArr, Camera camera) {
            int frameOrientation;
            boolean z;
            Camera1Session.this.checkIsOnCameraThread();
            Camera1Session camera1Session = Camera1Session.this;
            if (camera != camera1Session.camera) {
                RXLogging.e("Camera1Session", "Callback from a different camera. This should never happen.");
                return;
            }
            if (camera1Session.state != SessionState.RUNNING) {
                RXLogging.w("Camera1Session", "Bytebuffer frame captured but camera is no longer running.");
                return;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
            if (!Camera1Session.this.firstFrameReported) {
                TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera1Session.this.constructionTimeNs);
                Camera1Session.this.firstFrameReported = true;
            }
            CameraEnumerationAndroid.CaptureFormat captureFormat = Camera1Session.this.captureFormat;
            NV21Buffer nV21Buffer = new NV21Buffer(bArr, captureFormat.width, captureFormat.height, new Runnable() { // from class: X.0wB1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onPreviewFrame$1(bArr);
                }
            });
            Camera1Session camera1Session2 = Camera1Session.this;
            if (camera1Session2.mEnableFollowGravity) {
                frameOrientation = camera1Session2.getGravityOrientation();
            } else {
                frameOrientation = camera1Session2.getFrameOrientation();
                Camera1Session camera1Session3 = Camera1Session.this;
                camera1Session3.gravityOrientation = CameraSession.CC.getDeviceUIOrientation(camera1Session3.applicationContext);
            }
            if (Camera1Session.this.info.facing == 1) {
                z = true;
            } else {
                z = false;
            }
            VideoFrame videoFrame = new VideoFrame(nV21Buffer, frameOrientation, nanos, z);
            Camera1Session camera1Session4 = Camera1Session.this;
            camera1Session4.events.onFrameCaptured(camera1Session4, videoFrame);
            videoFrame.release();
        }
    }

    public static boolean isInForeground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String packageName = context.getPackageName();
        List<ActivityManager.RunningAppProcessInfo> listCom_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager_getRunningAppProcesses = com_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager_getRunningAppProcesses(activityManager);
        if (listCom_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager_getRunningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listCom_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager_getRunningAppProcesses) {
            if ((runningAppProcessInfo.processName.equals(packageName) && com_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 100) || com_ss_bytertc_base_media_camera_Camera1Session_1728870443_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 125) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public int enableFollowGravity(boolean z) {
        SensorManager sensorManager;
        Sensor sensor = this.gravitySensor;
        if (sensor != null && (sensorManager = this.sensorManager) != null) {
            try {
                if (z) {
                    m1020x7d9bea96(sensorManager, this.gravityEventListener, sensor, 2);
                    this.mEnableFollowGravity = true;
                    return 0;
                }
                sensorManager.unregisterListener(this.gravityEventListener);
                this.mEnableFollowGravity = false;
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam3", "enafolgra3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0;
            }
        }
        return -1;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public int setCameraZoomRatio(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("turn on flash light camera1, cameraId:");
        sb.append(this.cameraId);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        if (this.state != SessionState.STOPPED) {
            Camera.Parameters parameters = this.camera.getParameters();
            if (isCameraZoomSupported()) {
                int iMin = (int) Math.min(parameters.getMaxZoom(), f);
                if (parameters.isSmoothZoomSupported()) {
                    this.camera.startSmoothZoom(iMin);
                    return 0;
                }
                parameters.setZoom(iMin);
                this.camera.setParameters(parameters);
                return 0;
            }
            return -1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listenForTextureFrames$0(VideoFrame videoFrame) {
        VideoFrame.Buffer bufferCropAndScale;
        int frameOrientation;
        int i;
        CameraEnumerationAndroid.CaptureFormat captureFormat;
        int i2;
        checkIsOnCameraThread();
        if (this.state != SessionState.RUNNING) {
            RXLogging.w("Camera1Session", "Texture frame captured but camera is no longer running.");
            return;
        }
        if (!this.firstFrameReported) {
            TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.constructionTimeNs);
            this.firstFrameReported = true;
        }
        int i3 = this.scaleWidth;
        if (i3 != 0 && (i = this.scaleHeight) != 0 && ((i2 = (captureFormat = this.captureFormat).width) != i3 || captureFormat.height != i)) {
            if (i2 / captureFormat.height > i3 / i) {
                VideoFrame.Buffer buffer = videoFrame.getBuffer();
                CameraEnumerationAndroid.CaptureFormat captureFormat2 = this.captureFormat;
                float f = captureFormat2.width;
                int i4 = this.scaleWidth;
                int i5 = this.scaleHeight;
                int i6 = captureFormat2.height;
                bufferCropAndScale = buffer.cropAndScale(((int) (f - ((i4 / i5) * i6))) / 2, 0, (int) ((i4 / i5) * i6), i6, i4, i5);
            } else {
                VideoFrame.Buffer buffer2 = videoFrame.getBuffer();
                CameraEnumerationAndroid.CaptureFormat captureFormat3 = this.captureFormat;
                float f2 = captureFormat3.height;
                int i7 = this.scaleHeight;
                int i8 = this.scaleWidth;
                int i9 = captureFormat3.width;
                bufferCropAndScale = buffer2.cropAndScale(0, ((int) (f2 - ((i7 / i8) * i9))) / 2, i9, (int) ((i7 / i8) * i9), i8, i7);
            }
        } else if (this.scaleHeight != 0) {
            VideoFrame.Buffer buffer3 = videoFrame.getBuffer();
            int i10 = this.scaleWidth;
            int i11 = this.scaleHeight;
            int i12 = this.captureFormat.height;
            bufferCropAndScale = buffer3.cropAndScale(0, 0, (int) ((i10 / i11) * i12), i12, i10, i11);
        } else {
            RXLogging.e("Camera1Session", "scaleHeight is 0");
            return;
        }
        if (bufferCropAndScale == null) {
            RXLogging.e("Camera1Session", "cropandscale return null buffer");
            return;
        }
        if (this.mEnableFollowGravity) {
            frameOrientation = getGravityOrientation();
        } else {
            frameOrientation = getFrameOrientation();
            this.gravityOrientation = CameraSession.CC.getDeviceUIOrientation(this.applicationContext);
        }
        VideoFrame videoFrame2 = new VideoFrame((VideoFrame.Buffer) CameraSession.CC.createTextureBufferWithModifiedTransformMatrix((TextureBufferImpl) bufferCropAndScale, false, 0), frameOrientation, videoFrame.getTimestampNs(), false);
        bufferCropAndScale.release();
        this.events.onFrameCaptured(this, videoFrame2);
        videoFrame2.release();
    }

    public static Size findClosestPictureSize(Camera.Parameters parameters, int i, int i2) {
        if (parameters != null && parameters.getSupportedPictureSizes() != null) {
            return CameraEnumerationAndroid.getUpClosestSupportedSize(Camera1Enumerator.convertSizes(parameters.getSupportedPictureSizes()), i, i2);
        }
        RXLogging.e("Camera1Session", "camera parameters is null!");
        return null;
    }

    public static CameraEnumerationAndroid.CaptureFormat findClosestCaptureFormat(Camera.Parameters parameters, int i, int i2, int i3) {
        CameraEnumerationAndroid.CaptureFormat.FramerateRange closestSupportedFramerateRange;
        if (parameters.getSupportedPreviewFpsRange() == null) {
            RXLogging.e("Camera1Session", "camera parameters is null!");
            return null;
        }
        List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> listConvertFramerates = Camera1Enumerator.convertFramerates(parameters.getSupportedPreviewFpsRange());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Available fps ranges: ");
        sb.append(listConvertFramerates);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        if (Build.MODEL.equalsIgnoreCase("PEGM00") && i3 == 15) {
            closestSupportedFramerateRange = new CameraEnumerationAndroid.CaptureFormat.FramerateRange(15000, 20000);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unsupported framerate for special device found, hardcode framerange to:");
            sb2.append(closestSupportedFramerateRange.toString());
            RXLogging.w("Camera1Session", StringBuilderCache.release(sb2));
        } else {
            closestSupportedFramerateRange = CameraEnumerationAndroid.getClosestSupportedFramerateRange(listConvertFramerates, i3);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("selected fps range :");
        sb3.append(closestSupportedFramerateRange.toString());
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb3));
        List<Size> listConvertSizes = Camera1Enumerator.convertSizes(parameters.getSupportedPreviewSizes());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Available supportedPreviewSizes : ");
        sb4.append(listConvertSizes.toString());
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb4));
        Size upClosestSupportedSize = CameraEnumerationAndroid.getUpClosestSupportedSize(listConvertSizes, i, i2);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("selected preview size");
        sb5.append(upClosestSupportedSize.toString());
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb5));
        return new CameraEnumerationAndroid.CaptureFormat(upClosestSupportedSize.width, upClosestSupportedSize.height, closestSupportedFramerateRange);
    }

    public static void updateCameraParameters(Camera camera, Camera.Parameters parameters, CameraEnumerationAndroid.CaptureFormat captureFormat, Size size, boolean z) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        CameraEnumerationAndroid.CaptureFormat.FramerateRange framerateRange = captureFormat.framerate;
        parameters.setPreviewFpsRange(framerateRange.min, framerateRange.max);
        parameters.setPreviewSize(captureFormat.width, captureFormat.height);
        String str = Build.MODEL;
        if (!str.equalsIgnoreCase("PEGM00") && !str.equalsIgnoreCase("PEGT00")) {
            parameters.setPictureSize(size.width, size.height);
        }
        if (!z) {
            parameters.setPreviewFormat(17);
        }
        if (parameters.isVideoStabilizationSupported()) {
            parameters.setVideoStabilization(true);
        }
        RXLogging.w("Camera1Session", "support FOCUS_MODE list: ");
        for (int i = 0; i < supportedFocusModes.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" : ");
            sb.append(supportedFocusModes.get(i));
            RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        }
        RXLogging.w("Camera1Session", "start set FOCUS_MODE_CONTINUOUS_VIDEO");
        if (supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
            RXLogging.w("Camera1Session", "FOCUS_MODE_CONTINUOUS_VIDEO support and set success");
        }
        camera.setParameters(parameters);
    }

    public static void create(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, boolean z, boolean z2, Context context, SurfaceTextureHelper surfaceTextureHelper, int i, int i2, int i3, int i4, boolean z3, boolean z4) {
        long jNanoTime = System.nanoTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Open camera ");
        sb.append(i);
        sb.append(" brand:");
        sb.append(Build.BRAND);
        sb.append(", modle:");
        sb.append(Build.MODEL);
        sb.append(", width:");
        sb.append(i2);
        sb.append(", height:");
        sb.append(i3);
        sb.append(", framerate:");
        sb.append(i4);
        sb.append(", faceae:");
        sb.append(z3);
        sb.append(", followGravity:");
        sb.append(z4);
        sb.append(", captureToTexture:");
        sb.append(z);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        events.onCameraOpening();
        try {
            Camera cameraM1018xa4016605 = m1018xa4016605(i);
            if (cameraM1018xa4016605 == null) {
                CameraSession.FailureType failureType = CameraSession.FailureType.ERROR;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("android.hardware.Camera.open returned null for camera id = ");
                sb2.append(i);
                createSessionCallback.onFailure(failureType, StringBuilderCache.release(sb2));
                return;
            }
            try {
                cameraM1018xa4016605.setPreviewTexture(surfaceTextureHelper.getSurfaceTexture());
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                try {
                    Camera.Parameters parameters = cameraM1018xa4016605.getParameters();
                    CameraEnumerationAndroid.CaptureFormat captureFormatFindClosestCaptureFormat = findClosestCaptureFormat(parameters, i2, i3, i4);
                    Size sizeFindClosestPictureSize = findClosestPictureSize(parameters, i2, i3);
                    events.onCameraConfig(sizeFindClosestPictureSize.width, sizeFindClosestPictureSize.height, captureFormatFindClosestCaptureFormat.framerate);
                    sMinFramerate = captureFormatFindClosestCaptureFormat.framerate.min / 1000;
                    updateCameraParameters(cameraM1018xa4016605, parameters, captureFormatFindClosestCaptureFormat, sizeFindClosestPictureSize, z);
                    if (!z) {
                        int iFrameSize = captureFormatFindClosestCaptureFormat.frameSize();
                        int i5 = 0;
                        do {
                            cameraM1018xa4016605.addCallbackBuffer(ByteBuffer.allocateDirect(iFrameSize).array());
                            i5++;
                        } while (i5 < 3);
                    }
                    try {
                        cameraM1018xa4016605.setDisplayOrientation(0);
                    } catch (RuntimeException e) {
                        CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam3", "c", "java/lang/RuntimeException", ProfileManager.VERSION);
                    }
                    createSessionCallback.onDone(new Camera1Session(events, z, z2, context, surfaceTextureHelper, i, cameraM1018xa4016605, cameraInfo, captureFormatFindClosestCaptureFormat, jNanoTime, i2, i3, z3, z4));
                } catch (RuntimeException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.cam1.cam3", "c", "java/lang/RuntimeException", ProfileManager.VERSION);
                    m1019xb0c8a6c(cameraM1018xa4016605);
                    createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e2.getMessage());
                }
            } catch (IOException | RuntimeException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.ba.med.cam1.cam3", "c", "java/io/IOException", ProfileManager.VERSION);
                m1019xb0c8a6c(cameraM1018xa4016605);
                createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e3.getMessage());
            }
        } catch (RuntimeException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.byt.ba.med.cam1.cam3", "c", "java/lang/RuntimeException", ProfileManager.VERSION);
            createSessionCallback.onFailure(CameraSession.FailureType.ERROR, e4.getMessage());
        }
    }

    public Camera1Session(CameraSession.Events events, boolean z, boolean z2, Context context, SurfaceTextureHelper surfaceTextureHelper, int i, Camera camera, Camera.CameraInfo cameraInfo, CameraEnumerationAndroid.CaptureFormat captureFormat, long j, int i2, int i3, boolean z3, boolean z4) throws IOException {
        this.mEnableFollowGravity = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create new camera1 session on camera ");
        sb.append(i);
        RXLogging.w("Camera1Session", StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "Camera1Session_<init>_cameraThreadHandler");
        this.cameraThreadHandler = transmitHandler;
        this.events = events;
        this.captureToTexture = z;
        this.isDesktopMode = z2;
        this.applicationContext = context;
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.cameraId = i;
        this.camera = camera;
        this.info = cameraInfo;
        this.captureFormat = captureFormat;
        this.constructionTimeNs = j;
        this.scaleWidth = i2;
        this.scaleHeight = i3;
        this.mEnableFaceAE = z3;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.sensorManager = sensorManager;
        this.gravitySensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 9);
        this.mEnableFollowGravity = z4;
        surfaceTextureHelper.setTextureSize(captureFormat.width, captureFormat.height);
        startCapturing();
    }
}
