package com.ss.bytertc.base.media.camera;

import O.O;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Range;
import android.view.Surface;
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
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.VideoFrame;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.base.media.Size;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.VideoSink;
import com.ss.bytertc.base.media.camera.CameraEnumerationAndroid;
import com.ss.bytertc.base.media.camera.CameraSession;
import com.ss.bytertc.base.media.camera.CameraVideoCapturer;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes30.dex */
public class Camera2Session implements CameraSession {
    public final Context applicationContext;
    public final CameraSession.CreateSessionCallback callback;
    public CameraCharacteristics cameraCharacteristics;
    public CameraDevice cameraDevice;
    public final String cameraId;
    public final CameraManager cameraManager;
    public int cameraOrientation;
    public final Handler cameraThreadHandler;
    public CameraEnumerationAndroid.CaptureFormat captureFormat;
    public CameraCaptureSession captureSession;
    public final long constructionTimeNs;
    public final CameraSession.Events events;
    public boolean firstFrameReported;
    public int fpsUnitFactor;
    public final int framerate;
    public final int height;
    public boolean isCameraFrontFacing;
    public SessionState state = SessionState.RUNNING;
    public Surface surface;
    public final SurfaceTextureHelper surfaceTextureHelper;
    public final int width;
    public static final Histogram camera2StartTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera2.StartTimeMs", 1, 10000, 50);
    public static final Histogram camera2StopTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera2.StopTimeMs", 1, 10000, 50);
    public static final Histogram camera2ResolutionHistogram = Histogram.createEnumeration("WebRTC.Android.Camera2.Resolution", CameraEnumerationAndroid.COMMON_RESOLUTIONS.size());

    public enum SessionState {
        RUNNING,
        STOPPED
    }

    public static void android_hardware_camera2_CameraManager_fork_by_transmit_openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (stateCallback != null) {
            CallbackContextCarrier.captureAndSet(stateCallback);
        }
        com_ss_bytertc_base_media_camera_Camera2Session_116224400_android_hardware_camera2_CameraManager_openCamera(cameraManager, str, stateCallback, handler);
    }

    /* renamed from: com_ss_bytertc_base_media_camera_Camera2Session_-657512235_android_hardware_camera2_CameraDevice_close, reason: not valid java name */
    public static void m1021xca4888b5(CameraDevice cameraDevice) {
        if (HeliosOptimize.shouldSkip(100201, cameraDevice)) {
            cameraDevice.close();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100201, cameraDevice, objArr)) {
            cameraDevice.close();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-657512235);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraDevice.close();
            heliosApiHook.postInvoke(100201, "android/hardware/camera2/CameraDevice", "close", cameraDevice, objArr, null, extraInfo, true);
        }
    }

    public static void com_ss_bytertc_base_media_camera_Camera2Session_116224400_android_hardware_camera2_CameraManager_openCamera(CameraManager cameraManager, String str, CameraDevice.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        if (HeliosOptimize.shouldSkip(100206, cameraManager)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        Object[] objArr = {str, stateCallback, handler};
        if (HeliosOptimize.shouldSkip(100206, cameraManager, objArr)) {
            cameraManager.openCamera(str, stateCallback, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(116224400);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            cameraManager.openCamera(str, stateCallback, handler);
            heliosApiHook.postInvoke(100206, "android/hardware/camera2/CameraManager", "openCamera", cameraManager, objArr, null, extraInfo, true);
        }
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public int enableFollowGravity(boolean z) {
        return z ? -1 : 0;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public float getCameraZoomMaxRatio() {
        return 1.0f;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public boolean isCameraTorchSupported() {
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public boolean isCameraZoomSupported() {
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public int setCameraZoomRatio(float f) {
        return 0;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void setOrientationMode(CameraVideoCapturer.ORIENTATION_MODE orientation_mode) {
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void turnOffFlashLight() {
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void turnOnFlashLight() {
    }

    public static class CameraCaptureCallback extends CameraCaptureSession.CaptureCallback {
        public CameraCaptureCallback() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Capture failed: ");
            sb.append(captureFailure);
            RXLogging.i("Camera2Session", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public int getDeviceOrientation() {
        return CameraSession.CC.getDeviceUIOrientation(ContextUtils.getApplicationContext());
    }

    public void checkIsOnCameraThread() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.cameraThreadHandler.getLooper())) {
        } else {
            throw new IllegalStateException("Wrong thread");
        }
    }

    public int getFrameOrientation() {
        int deviceUIOrientation = CameraSession.CC.getDeviceUIOrientation(this.applicationContext);
        if (!this.isCameraFrontFacing) {
            deviceUIOrientation = 360 - deviceUIOrientation;
        }
        return (this.cameraOrientation + deviceUIOrientation) % 360;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraSession
    public void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stop camera2 session on camera ");
        sb.append(this.cameraId);
        RXLogging.i("Camera2Session", StringBuilderCache.release(sb));
        checkIsOnCameraThread();
        SessionState sessionState = this.state;
        SessionState sessionState2 = SessionState.STOPPED;
        if (sessionState != sessionState2) {
            long jNanoTime = System.nanoTime();
            this.state = sessionState2;
            stopInternal();
            camera2StopTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime));
        }
    }

    public void stopInternal() {
        RXLogging.i("Camera2Session", "Stop internal");
        checkIsOnCameraThread();
        this.surfaceTextureHelper.stopListening();
        CameraCaptureSession cameraCaptureSession = this.captureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.captureSession = null;
        }
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
            this.surface = null;
        }
        CameraDevice cameraDevice = this.cameraDevice;
        if (cameraDevice != null) {
            m1021xca4888b5(cameraDevice);
            this.cameraDevice = null;
        }
        RXLogging.i("Camera2Session", "Stop done");
    }

    private void openCamera() {
        checkIsOnCameraThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Opening camera ");
        sb.append(this.cameraId);
        RXLogging.i("Camera2Session", StringBuilderCache.release(sb));
        this.events.onCameraOpening();
        try {
            android_hardware_camera2_CameraManager_fork_by_transmit_openCamera(this.cameraManager, this.cameraId, new CameraStateCallback(), this.cameraThreadHandler);
        } catch (CameraAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam12", "opcam", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to open camera: ");
            sb2.append(e);
            reportError(StringBuilderCache.release(sb2));
        }
    }

    private void start() throws CameraAccessException {
        boolean z;
        checkIsOnCameraThread();
        RXLogging.i("Camera2Session", "start");
        try {
            CameraCharacteristics cameraCharacteristics = this.cameraManager.getCameraCharacteristics(this.cameraId);
            this.cameraCharacteristics = cameraCharacteristics;
            this.cameraOrientation = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            if (((Integer) this.cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            this.isCameraFrontFacing = z;
            findCaptureFormat();
            openCamera();
        } catch (CameraAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam12", "st", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
            reportError(O.C("getCameraCharacteristics(): ", e.getMessage()));
        }
    }

    private void findCaptureFormat() {
        checkIsOnCameraThread();
        Range[] rangeArr = (Range[]) this.cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        int fpsUnitFactor = Camera2Enumerator.getFpsUnitFactor(rangeArr);
        this.fpsUnitFactor = fpsUnitFactor;
        List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> listConvertFramerates = Camera2Enumerator.convertFramerates(rangeArr, fpsUnitFactor);
        List<Size> supportedSizes = Camera2Enumerator.getSupportedSizes(this.cameraCharacteristics);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Available preview sizes: ");
        sb.append(supportedSizes);
        RXLogging.i("Camera2Session", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Available fps ranges: ");
        sb2.append(listConvertFramerates);
        RXLogging.i("Camera2Session", StringBuilderCache.release(sb2));
        if (!listConvertFramerates.isEmpty() && !supportedSizes.isEmpty()) {
            CameraEnumerationAndroid.CaptureFormat.FramerateRange closestSupportedFramerateRange = CameraEnumerationAndroid.getClosestSupportedFramerateRange(listConvertFramerates, this.framerate);
            Size closestSupportedSize = CameraEnumerationAndroid.getClosestSupportedSize(supportedSizes, this.width, this.height);
            CameraEnumerationAndroid.reportCameraResolution(camera2ResolutionHistogram, closestSupportedSize);
            this.captureFormat = new CameraEnumerationAndroid.CaptureFormat(closestSupportedSize.width, closestSupportedSize.height, closestSupportedFramerateRange);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Using capture format: ");
            sb3.append(this.captureFormat);
            RXLogging.i("Camera2Session", StringBuilderCache.release(sb3));
            return;
        }
        reportError("No supported capture formats.");
    }

    public class CameraStateCallback extends CameraDevice.StateCallback {
        public AsyncContext _async_context;

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_bytertc_base_media_camera_Camera2Session$CameraStateCallback_fork_by_transmit_onError(cameraDevice, i);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            Object[] objArr = {cameraDevice};
            if (!(HeliosOptimize.shouldSkip(100200, this, objArr) | HeliosOptimize.shouldSkip(100200, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/camera2/CameraDevice;)V");
                extraInfo.setHashTokenValue(401782622);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100200, "com/ss/bytertc/base/media/camera/Camera2Session$CameraStateCallback", "onOpened", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_bytertc_base_media_camera_Camera2Session$CameraStateCallback_fork_by_transmit_onOpened(cameraDevice);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public CameraStateCallback() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            Camera2Session.this.checkIsOnCameraThread();
            RXLogging.i("Camera2Session", "Camera device closed.");
            Camera2Session camera2Session = Camera2Session.this;
            camera2Session.events.onCameraClosed(camera2Session);
        }

        private String getErrorDescription(int i) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Unknown camera error: ");
                                sb.append(i);
                                return StringBuilderCache.release(sb);
                            }
                            return "Camera service has encountered a fatal error.";
                        }
                        return "Camera device has encountered a fatal error.";
                    }
                    return "Camera device could not be opened due to a device policy.";
                }
                return "Camera device could not be opened because there are too many other open camera devices.";
            }
            return "Camera device is in use already.";
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            boolean z;
            Camera2Session.this.checkIsOnCameraThread();
            Camera2Session camera2Session = Camera2Session.this;
            if (camera2Session.captureSession == null && camera2Session.state != SessionState.STOPPED) {
                z = true;
            } else {
                z = false;
            }
            camera2Session.state = SessionState.STOPPED;
            camera2Session.stopInternal();
            if (z) {
                Camera2Session.this.callback.onFailure(CameraSession.FailureType.DISCONNECTED, "Camera disconnected / evicted.");
            } else {
                Camera2Session camera2Session2 = Camera2Session.this;
                camera2Session2.events.onCameraDisconnected(camera2Session2);
            }
        }

        public void com_ss_bytertc_base_media_camera_Camera2Session$CameraStateCallback_fork_by_transmit_onOpened(CameraDevice cameraDevice) throws CameraAccessException {
            Camera2Session.this.checkIsOnCameraThread();
            RXLogging.i("Camera2Session", "Camera opened.");
            Camera2Session camera2Session = Camera2Session.this;
            camera2Session.cameraDevice = cameraDevice;
            SurfaceTextureHelper surfaceTextureHelper = camera2Session.surfaceTextureHelper;
            CameraEnumerationAndroid.CaptureFormat captureFormat = camera2Session.captureFormat;
            surfaceTextureHelper.setTextureSize(captureFormat.width, captureFormat.height);
            Camera2Session.this.surface = new Surface(Camera2Session.this.surfaceTextureHelper.getSurfaceTexture());
            try {
                cameraDevice.createCaptureSession(Arrays.asList(Camera2Session.this.surface), new CaptureSessionCallback(), Camera2Session.this.cameraThreadHandler);
            } catch (CameraAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.Camera2Session$CameraStateCallback", "com_ss_bytertc_base_media_camera_Camera2Session$CameraStateCallback_fork_by_transmit_onOpened", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                Camera2Session camera2Session2 = Camera2Session.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to create capture session. ");
                sb.append(e);
                camera2Session2.reportError(StringBuilderCache.release(sb));
            }
        }

        public void com_ss_bytertc_base_media_camera_Camera2Session$CameraStateCallback_fork_by_transmit_onError(CameraDevice cameraDevice, int i) {
            Camera2Session.this.checkIsOnCameraThread();
            Camera2Session.this.reportError(getErrorDescription(i));
        }
    }

    public class CaptureSessionCallback extends CameraCaptureSession.StateCallback {
        public CaptureSessionCallback() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Camera2Session.this.checkIsOnCameraThread();
            cameraCaptureSession.close();
            Camera2Session.this.reportError("Failed to configure capture session.");
        }

        private void chooseFocusMode(CaptureRequest.Builder builder) {
            for (int i : (int[]) Camera2Session.this.cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES)) {
                if (i == 3) {
                    builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                    RXLogging.i("Camera2Session", "Using continuous video auto-focus.");
                    return;
                }
            }
            RXLogging.i("Camera2Session", "Auto-focus is not available.");
        }

        private void chooseStabilizationMode(CaptureRequest.Builder builder) {
            int[] iArr = (int[]) Camera2Session.this.cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 1) {
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                        RXLogging.i("Camera2Session", "Using optical stabilization.");
                        return;
                    }
                }
            }
            for (int i2 : (int[]) Camera2Session.this.cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) {
                if (i2 == 1) {
                    builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                    builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                    RXLogging.i("Camera2Session", "Using video stabilization.");
                    return;
                }
            }
            RXLogging.i("Camera2Session", "Stabilization not available.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConfigured$0(VideoFrame videoFrame) {
            Camera2Session.this.checkIsOnCameraThread();
            Camera2Session camera2Session = Camera2Session.this;
            if (camera2Session.state != SessionState.RUNNING) {
                RXLogging.i("Camera2Session", "Texture frame captured but camera is no longer running.");
                return;
            }
            if (!camera2Session.firstFrameReported) {
                camera2Session.firstFrameReported = true;
                Camera2Session.camera2StartTimeMsHistogram.addSample((int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera2Session.this.constructionTimeNs));
            }
            TextureBufferImpl textureBufferImpl = (TextureBufferImpl) videoFrame.getBuffer();
            Camera2Session camera2Session2 = Camera2Session.this;
            VideoFrame videoFrame2 = new VideoFrame(CameraSession.CC.createTextureBufferWithModifiedTransformMatrix(textureBufferImpl, camera2Session2.isCameraFrontFacing, -camera2Session2.cameraOrientation), Camera2Session.this.getFrameOrientation(), videoFrame.getTimestampNs());
            Camera2Session camera2Session3 = Camera2Session.this;
            camera2Session3.events.onFrameCaptured(camera2Session3, videoFrame2);
            videoFrame2.release();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            Camera2Session.this.checkIsOnCameraThread();
            RXLogging.i("Camera2Session", "Camera capture session configured.");
            Camera2Session camera2Session = Camera2Session.this;
            camera2Session.captureSession = cameraCaptureSession;
            try {
                CaptureRequest.Builder builderCreateCaptureRequest = camera2Session.cameraDevice.createCaptureRequest(3);
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
                Camera2Session camera2Session2 = Camera2Session.this;
                Integer numValueOf = Integer.valueOf(camera2Session2.captureFormat.framerate.min / camera2Session2.fpsUnitFactor);
                Camera2Session camera2Session3 = Camera2Session.this;
                builderCreateCaptureRequest.set(key, new Range(numValueOf, Integer.valueOf(camera2Session3.captureFormat.framerate.max / camera2Session3.fpsUnitFactor)));
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
                chooseStabilizationMode(builderCreateCaptureRequest);
                chooseFocusMode(builderCreateCaptureRequest);
                Camera2Session camera2Session4 = Camera2Session.this;
                CameraSession.Events events = camera2Session4.events;
                CameraEnumerationAndroid.CaptureFormat captureFormat = camera2Session4.captureFormat;
                events.onCameraConfig(captureFormat.width, captureFormat.height, captureFormat.framerate);
                builderCreateCaptureRequest.addTarget(Camera2Session.this.surface);
                cameraCaptureSession.setRepeatingRequest(builderCreateCaptureRequest.build(), new CameraCaptureCallback(), Camera2Session.this.cameraThreadHandler);
                Camera2Session.this.surfaceTextureHelper.startListening(new VideoSink() { // from class: X.0wB4
                    @Override // com.ss.bytertc.base.media.VideoSink
                    public final void onFrame(VideoFrame videoFrame) {
                        this.a.lambda$onConfigured$0(videoFrame);
                    }
                });
                RXLogging.i("Camera2Session", "Camera device successfully started.");
                Camera2Session camera2Session5 = Camera2Session.this;
                camera2Session5.callback.onDone(camera2Session5);
            } catch (CameraAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam36", "ocon72", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                Camera2Session camera2Session6 = Camera2Session.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to start capture request. ");
                sb.append(e);
                camera2Session6.reportError(StringBuilderCache.release(sb));
            }
        }
    }

    public void reportError(String str) {
        boolean z;
        checkIsOnCameraThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error: ");
        sb.append(str);
        RXLogging.e("Camera2Session", StringBuilderCache.release(sb));
        if (this.captureSession == null && this.state != SessionState.STOPPED) {
            z = true;
        } else {
            z = false;
        }
        this.state = SessionState.STOPPED;
        stopInternal();
        if (z) {
            this.callback.onFailure(CameraSession.FailureType.ERROR, str);
        } else {
            this.events.onCameraError(this, str);
        }
    }

    public static void create(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, CameraManager cameraManager, SurfaceTextureHelper surfaceTextureHelper, String str, int i, int i2, int i3) {
        new Camera2Session(createSessionCallback, events, context, cameraManager, surfaceTextureHelper, str, i, i2, i3);
    }

    public Camera2Session(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, CameraManager cameraManager, SurfaceTextureHelper surfaceTextureHelper, String str, int i, int i2, int i3) throws CameraAccessException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create new camera2 session on camera ");
        sb.append(str);
        RXLogging.i("Camera2Session", StringBuilderCache.release(sb));
        this.constructionTimeNs = System.nanoTime();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "Camera2Session_<init>_cameraThreadHandler");
        this.cameraThreadHandler = transmitHandler;
        this.callback = createSessionCallback;
        this.events = events;
        this.applicationContext = context;
        this.cameraManager = cameraManager;
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.cameraId = str;
        this.width = i;
        this.height = i2;
        this.framerate = i3;
        start();
    }
}
