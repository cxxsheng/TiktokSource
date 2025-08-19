package com.ss.bytertc.base.media.camera;

import android.content.Intent;
import android.hardware.Camera;
import android.media.projection.MediaProjection;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.VideoFrame;
import com.ss.bytertc.base.media.CapturerObserver;
import com.ss.bytertc.base.media.RXNativeFunctions;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.VideoCapturer;
import com.ss.bytertc.base.media.camera.CameraVideoCapturer;
import com.ss.bytertc.base.media.screen.ScreenCapturerAndroid;

/* loaded from: classes30.dex */
public class RXVideoCaptureAndroid {
    public final int UIDeviceOrientationPortrait;
    public EglBase cameraEglBase;
    public CameraVideoCapturer.CameraEventsHandler mCameraEventsHandler;
    public int mCaptureBufferType;
    public Intent mCaptureScreenIntent;
    public int mHeight;
    public boolean mIsCaptureScreen;
    public boolean mIsVideoCaptureInited;
    public boolean mIsVideoCaptureWorking;
    public long mNativeCaptureObserver;
    public SurfaceTextureHelper mSurfaceTextureHelper;
    public VideoCapturer mVideoCapturer;
    public int mWidth;
    public EglBase.Context sharedEglGroup;
    public boolean mIsFrontCamera = true;
    public final int UIDeviceOrientationLandscapeLeft = 90;
    public final int UIDeviceOrientationPortraitUpsidedown = 180;
    public final int UIDeviceOrientationLandscapeRight = 270;
    public CapturerObserver localCapturerObserver = new CapturerObserver() { // from class: com.ss.bytertc.base.media.camera.RXVideoCaptureAndroid.1
        @Override // com.ss.bytertc.base.media.CapturerObserver
        public void onCapturerStopped() {
            RXLogging.w("RXVideoCaptureAndroid", "onCapturerStopped...");
            RXNativeFunctions.nativeOnCapturerStopped(RXVideoCaptureAndroid.this.mNativeCaptureObserver);
        }

        @Override // com.ss.bytertc.base.media.CapturerObserver
        public void onFrameCaptured(VideoFrame videoFrame) {
            RXNativeFunctions.nativeOnFrameCaptured(RXVideoCaptureAndroid.this.mNativeCaptureObserver, videoFrame);
        }

        @Override // com.ss.bytertc.base.media.CapturerObserver
        public void onCapturerStarted(boolean z) {
            if (z) {
                RXLogging.w("RXVideoCaptureAndroid", "onCapturerStarted...");
                RXNativeFunctions.nativeOnCapturerStarted(RXVideoCaptureAndroid.this.mNativeCaptureObserver, z);
            } else {
                RXNativeFunctions.nativeOnCapturerError(RXVideoCaptureAndroid.this.mNativeCaptureObserver, 0);
            }
        }

        @Override // com.ss.bytertc.base.media.CapturerObserver
        public void onCapturerError(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCapturerError: ");
            sb.append(str);
            RXLogging.e("RXVideoCaptureAndroid", StringBuilderCache.release(sb));
            if (str.equals("CAMERA_ERROR_SERVER_DIED")) {
                RXNativeFunctions.nativeOnCapturerError(RXVideoCaptureAndroid.this.mNativeCaptureObserver, -1005);
            } else if (!str.equals("CAMERA_ERROR_EVICTED") && !str.equals("CAMERA_ERROR_UNKNOWN")) {
                RXNativeFunctions.nativeOnCapturerError(RXVideoCaptureAndroid.this.mNativeCaptureObserver, -1005);
            } else {
                RXNativeFunctions.nativeOnCapturerError(RXVideoCaptureAndroid.this.mNativeCaptureObserver, -1004);
            }
        }

        @Override // com.ss.bytertc.base.media.CapturerObserver
        public void onCapturerFormatSelected(int i, int i2, int i3, int i4, int i5) {
            RXLogging.w("RXVideoCaptureAndroid", "onCapturerFormatSelected...");
            RXNativeFunctions.nativeOnCapturerFormatSelected(RXVideoCaptureAndroid.this.mNativeCaptureObserver, i, i2, i3, i4, i5);
        }
    };

    private boolean isCaptureToTextureSupported() {
        return true;
    }

    public int getCameraFace() {
        if (this.mIsFrontCamera) {
            return 1;
        }
        return 0;
    }

    public void turnOffFlashLight() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            videoCapturer.turnOffFlashLight();
        }
    }

    public void turnOnFlashLight() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            videoCapturer.turnOnFlashLight();
        }
    }

    public float getCameraZoomMaxRatio() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            return videoCapturer.getCameraZoomMaxRatio();
        }
        return -1.0f;
    }

    public int getDeviceOrientation() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            return videoCapturer.getDeviceOrientation();
        }
        return getUIOrientation();
    }

    public boolean isCameraTorchSupported() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            return videoCapturer.isCameraTorchSupported();
        }
        return false;
    }

    public boolean isCameraZoomSupported() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            return videoCapturer.isCameraZoomSupported();
        }
        return false;
    }

    public void switchCamera() {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && (videoCapturer instanceof CameraVideoCapturer)) {
            this.mIsFrontCamera = !this.mIsFrontCamera;
            ((CameraVideoCapturer) videoCapturer).switchCamera(new CameraVideoCapturer.CameraSwitchHandler() { // from class: com.ss.bytertc.base.media.camera.RXVideoCaptureAndroid.2
                @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraSwitchHandler
                public void onCameraSwitchError(String str) {
                }

                @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraSwitchHandler
                public void onCameraSwitchDone(boolean z) {
                    RXVideoCaptureAndroid.this.mIsFrontCamera = z;
                }
            });
        }
    }

    public int getUIOrientation() {
        int rotation = ((WindowManager) ContextUtils.getApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    return 0;
                }
                return 90;
            }
            return 180;
        }
        return 270;
    }

    public void release() {
        if (this.mVideoCapturer != null) {
            stopCapture();
            this.mVideoCapturer.dispose();
            this.mVideoCapturer = null;
        }
        EglBase eglBase = this.cameraEglBase;
        if (eglBase != null) {
            eglBase.release();
            this.cameraEglBase = null;
        }
        SurfaceTextureHelper surfaceTextureHelper = this.mSurfaceTextureHelper;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
            this.mSurfaceTextureHelper = null;
        }
        this.mIsVideoCaptureInited = false;
        this.mIsVideoCaptureWorking = false;
        this.sharedEglGroup = null;
        this.mCaptureScreenIntent = null;
    }

    public void stopCapture() {
        RXLogging.w("RXVideoCaptureAndroid", "stopCapture...");
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            try {
                videoCapturer.stopCapture();
                this.mIsVideoCaptureWorking = false;
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.RXVideoCaptureAndroid", "stocap", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static int[] getCameraSensorOrientations() {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras <= 0) {
            RXLogging.w("RXVideoCaptureAndroid", "getNumberOfCameras failed on count " + numberOfCameras);
            return null;
        }
        int[] iArr = new int[numberOfCameras];
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        while (i < numberOfCameras) {
            try {
                Camera.getCameraInfo(i, cameraInfo);
                iArr[i] = cameraInfo.orientation;
                i++;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.RXVideoCaptureAndroid", "getCameraSensorOrientations", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.w("RXVideoCaptureAndroid", "getCameraInfo failed on index " + i + ',' + e.getMessage());
                return null;
            }
        }
        return iArr;
    }

    public class BufferType {
        public BufferType() {
        }
    }

    public int enableFollowGravity(boolean z) {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            return videoCapturer.enableFollowGravity(z);
        }
        return 0;
    }

    public int setCameraZoomRatio(float f) {
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null && this.mIsVideoCaptureInited && this.mIsVideoCaptureWorking) {
            return videoCapturer.setCameraZoomRatio(f);
        }
        return -1;
    }

    public static boolean isFrontCamera(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.RXVideoCaptureAndroid", "isFrontCamera", "java/lang/Exception", ProfileManager.VERSION);
            RXLogging.w("RXVideoCaptureAndroid", "getCameraInfo failed on index " + i + ',' + e.getMessage());
            return false;
        }
    }

    public RXVideoCaptureAndroid(boolean z, long j, EglBase.Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RXVideoCaptureAndroid Created, CaptureScreen=");
        sb.append(z);
        RXLogging.w("RXVideoCaptureAndroid", StringBuilderCache.release(sb));
        this.mIsCaptureScreen = z;
        this.mNativeCaptureObserver = j;
        this.sharedEglGroup = context;
    }

    private void startVideoCapture(int i, int i2, int i3) {
        RXLogging.w("RXVideoCaptureAndroid", String.format("startVideoCapture: width: %d, height: &d, fps: &d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null) {
            try {
                videoCapturer.startCapture(i, i2, i3);
                this.mIsVideoCaptureWorking = true;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.RXVideoCaptureAndroid", "startVideoCapture", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoCapture startCapture fail : ");
                sb.append(e.getMessage());
                RXLogging.e("RXVideoCaptureAndroid", StringBuilderCache.release(sb));
            }
        }
    }

    private VideoCapturer createVideoCapturer(boolean z, Intent intent, int i) {
        CameraVideoCapturer cameraVideoCapturerCreateCapturer;
        try {
            if (z) {
                return new ScreenCapturerAndroid(intent, new MediaProjection.Callback() { // from class: com.ss.bytertc.base.media.camera.RXVideoCaptureAndroid.3
                    @Override // android.media.projection.MediaProjection.Callback
                    public void onStop() {
                        RXLogging.e("RXVideoCaptureAndroid", "User revoked permission to capture the screen.");
                    }
                });
            }
            boolean z2 = true;
            if (this.mCaptureBufferType == 1 || !isCaptureToTextureSupported()) {
                z2 = false;
            }
            Camera1Enumerator camera1Enumerator = new Camera1Enumerator(z2, false);
            String[] deviceNames = camera1Enumerator.getDeviceNames();
            if (deviceNames.length > i && i >= 0 && (cameraVideoCapturerCreateCapturer = camera1Enumerator.createCapturer(deviceNames[i], this.mCameraEventsHandler)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createVideoCapturer, deviceUniqueId: ");
                sb.append(i);
                RXLogging.i("RXVideoCaptureAndroid", StringBuilderCache.release(sb));
                return cameraVideoCapturerCreateCapturer;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enumerator camera but cannot find a match one, use default. deviceUniqueId: ");
            sb2.append(i);
            sb2.append(", deviceNames: ");
            sb2.append(deviceNames.length);
            RXLogging.w("RXVideoCaptureAndroid", StringBuilderCache.release(sb2));
            if (deviceNames.length > 0) {
                String str = deviceNames[0];
                CameraVideoCapturer cameraVideoCapturerCreateCapturer2 = camera1Enumerator.createCapturer(str, this.mCameraEventsHandler);
                if (cameraVideoCapturerCreateCapturer2 != null) {
                    return cameraVideoCapturerCreateCapturer2;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("VideoCapturer first camera create null, name:");
                sb3.append(str);
                RXLogging.e("RXVideoCaptureAndroid", StringBuilderCache.release(sb3));
            } else {
                RXLogging.e("RXVideoCaptureAndroid", "num of camera in device is zero");
            }
            RXLogging.e("RXVideoCaptureAndroid", "cannot init VideoCapture: ");
            return null;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.RXVideoCaptureAndroid", "cvicap5", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Create VideoCapture fail : ");
            sb4.append(e.getMessage());
            RXLogging.e("RXVideoCaptureAndroid", StringBuilderCache.release(sb4));
            return null;
        }
    }

    public void startCapture(int i, int i2, int i3, int i4, Intent intent, boolean z, int i5) {
        RXLogging.w("RXVideoCaptureAndroid", "startCapture...");
        this.mWidth = i;
        this.mHeight = i2;
        this.mCaptureScreenIntent = intent;
        this.mCaptureBufferType = i4;
        if (ContextCompat.checkSelfPermission(ContextUtils.getApplicationContext(), "android.permission.CAMERA") != 0) {
            RXNativeFunctions.nativeOnCapturerError(this.mNativeCaptureObserver, -100);
            return;
        }
        VideoCapturer videoCapturer = this.mVideoCapturer;
        if (videoCapturer != null) {
            videoCapturer.dispose();
            this.mVideoCapturer = null;
            this.mIsVideoCaptureInited = false;
            this.mIsVideoCaptureWorking = false;
        }
        this.mVideoCapturer = createVideoCapturer(this.mIsCaptureScreen, this.mCaptureScreenIntent, i5);
        if (this.cameraEglBase == null) {
            this.cameraEglBase = EglBase.CC.create(this.sharedEglGroup);
        }
        if (this.mVideoCapturer == null) {
            RXLogging.e("RXVideoCaptureAndroid", "mVideoCapturer is null...");
        }
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("RXLocalCapturer", this.cameraEglBase.getEglBaseContext());
        this.mSurfaceTextureHelper = surfaceTextureHelperCreate;
        if (this.mVideoCapturer != null && surfaceTextureHelperCreate != null) {
            surfaceTextureHelperCreate.setUsedByCamera(true);
            this.mVideoCapturer.initialize(this.mSurfaceTextureHelper, ContextUtils.getApplicationContext(), this.localCapturerObserver);
            this.mIsVideoCaptureInited = true;
            VideoCapturer videoCapturer2 = this.mVideoCapturer;
            if (videoCapturer2 instanceof Camera1Capturer) {
                ((Camera1Capturer) videoCapturer2).enableFaceAE(z);
            }
            startVideoCapture(i, i2, i3);
            return;
        }
        this.mIsVideoCaptureInited = false;
        this.mIsVideoCaptureWorking = false;
    }
}
