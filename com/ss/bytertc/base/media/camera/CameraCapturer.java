package com.ss.bytertc.base.media.camera;

import O.O;
import android.content.Context;
import android.media.MediaRecorder;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.RXPixelFormat;
import com.bytedance.realx.video.VideoFrame;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.base.media.CapturerObserver;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.camera.CameraEnumerationAndroid;
import com.ss.bytertc.base.media.camera.CameraSession;
import com.ss.bytertc.base.media.camera.CameraVideoCapturer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes50.dex */
public abstract class CameraCapturer implements CameraVideoCapturer {
    public Context applicationContext;
    public final CameraEnumerator cameraEnumerator;
    public String cameraName;
    public CameraVideoCapturer.CameraStatistics cameraStatistics;
    public Handler cameraThreadHandler;
    public CapturerObserver capturerObserver;
    public CameraSession currentSession;
    public final CameraVideoCapturer.CameraEventsHandler eventsHandler;
    public boolean firstFrameObserved;
    public int framerate;
    public int height;
    public int openAttemptsRemaining;
    public boolean sessionOpening;
    public SurfaceTextureHelper surfaceHelper;
    public CameraVideoCapturer.CameraSwitchHandler switchEventsHandler;
    public final Handler uiThreadHandler;
    public int width;
    public CameraVideoCapturer.ORIENTATION_MODE mOrientationMode = CameraVideoCapturer.ORIENTATION_MODE.ORIENTATION_MODE_ADAPTIVE;
    public final CameraSession.CreateSessionCallback createSessionCallback = new CameraSession.CreateSessionCallback() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.1
        @Override // com.ss.bytertc.base.media.camera.CameraSession.CreateSessionCallback
        public void onDone(CameraSession cameraSession) {
            CameraCapturer.this.checkIsOnCameraThread();
            CameraCapturer cameraCapturer = CameraCapturer.this;
            QmiHandler.removeCallbacks2(cameraCapturer.uiThreadHandler, cameraCapturer.openCameraTimeoutRunnable);
            synchronized (CameraCapturer.this.stateLock) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Create session done. Switch state: ");
                sb.append(CameraCapturer.this.switchState);
                RXLogging.w("CameraCapturer", StringBuilderCache.release(sb));
                if (cameraSession != null) {
                    cameraSession.setOrientationMode(CameraCapturer.this.mOrientationMode);
                }
                CameraCapturer.this.capturerObserver.onCapturerStarted(true);
                CameraCapturer cameraCapturer2 = CameraCapturer.this;
                cameraCapturer2.sessionOpening = false;
                cameraCapturer2.currentSession = cameraSession;
                cameraCapturer2.cameraStatistics = new CameraVideoCapturer.CameraStatistics(cameraCapturer2.surfaceHelper, cameraCapturer2.eventsHandler);
                CameraCapturer cameraCapturer3 = CameraCapturer.this;
                cameraCapturer3.firstFrameObserved = false;
                cameraCapturer3.stateLock.notifyAll();
                CameraCapturer cameraCapturer4 = CameraCapturer.this;
                SwitchState switchState = cameraCapturer4.switchState;
                if (switchState == SwitchState.IN_PROGRESS) {
                    cameraCapturer4.switchState = SwitchState.IDLE;
                    CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler = cameraCapturer4.switchEventsHandler;
                    if (cameraSwitchHandler != null) {
                        cameraSwitchHandler.onCameraSwitchDone(cameraCapturer4.cameraEnumerator.isFrontFacing(cameraCapturer4.cameraName));
                        CameraCapturer.this.switchEventsHandler = null;
                    }
                } else if (switchState == SwitchState.PENDING) {
                    cameraCapturer4.switchState = SwitchState.IDLE;
                    cameraCapturer4.switchCameraInternal(cameraCapturer4.switchEventsHandler);
                }
            }
        }

        @Override // com.ss.bytertc.base.media.camera.CameraSession.CreateSessionCallback
        public void onFailure(CameraSession.FailureType failureType, String str) {
            CameraCapturer.this.checkIsOnCameraThread();
            CameraCapturer cameraCapturer = CameraCapturer.this;
            QmiHandler.removeCallbacks2(cameraCapturer.uiThreadHandler, cameraCapturer.openCameraTimeoutRunnable);
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer.this.capturerObserver.onCapturerStarted(false);
                CameraCapturer cameraCapturer2 = CameraCapturer.this;
                int i = cameraCapturer2.openAttemptsRemaining - 1;
                cameraCapturer2.openAttemptsRemaining = i;
                if (i <= 0) {
                    RXLogging.e("CameraCapturer", O.C("Opening camera failed, passing: ", str));
                    CameraCapturer cameraCapturer3 = CameraCapturer.this;
                    cameraCapturer3.sessionOpening = false;
                    cameraCapturer3.stateLock.notifyAll();
                    CameraCapturer cameraCapturer4 = CameraCapturer.this;
                    SwitchState switchState = cameraCapturer4.switchState;
                    SwitchState switchState2 = SwitchState.IDLE;
                    if (switchState != switchState2) {
                        CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler = cameraCapturer4.switchEventsHandler;
                        if (cameraSwitchHandler != null) {
                            cameraSwitchHandler.onCameraSwitchError(str);
                            CameraCapturer.this.switchEventsHandler = null;
                        }
                        CameraCapturer.this.switchState = switchState2;
                    }
                    if (failureType == CameraSession.FailureType.DISCONNECTED) {
                        CameraCapturer.this.eventsHandler.onCameraDisconnected();
                    } else {
                        CameraCapturer.this.eventsHandler.onCameraError(str);
                    }
                } else {
                    RXLogging.e("CameraCapturer", O.C("Opening camera failed, retry: ", str));
                    CameraCapturer.this.createSessionInternal(LivePhotoEditExperiments.DEFAULT);
                }
            }
        }
    };
    public final CameraSession.Events cameraSessionEventsHandler = new CameraSession.Events() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.2
        @Override // com.ss.bytertc.base.media.camera.CameraSession.Events
        public void onCameraOpening() {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                if (cameraCapturer.currentSession != null) {
                    RXLogging.e("CameraCapturer", "onCameraOpening while session was open.");
                } else {
                    cameraCapturer.eventsHandler.onCameraOpening(cameraCapturer.cameraName);
                }
            }
        }

        @Override // com.ss.bytertc.base.media.camera.CameraSession.Events
        public void onCameraClosed(CameraSession cameraSession) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                CameraSession cameraSession2 = cameraCapturer.currentSession;
                if (cameraSession != cameraSession2 && cameraSession2 != null) {
                    RXLogging.e("CameraCapturer", "onCameraClosed from another session.");
                } else {
                    cameraCapturer.eventsHandler.onCameraClosed();
                }
            }
        }

        @Override // com.ss.bytertc.base.media.camera.CameraSession.Events
        public void onCameraDisconnected(CameraSession cameraSession) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                if (cameraSession != cameraCapturer.currentSession) {
                    RXLogging.e("CameraCapturer", "onCameraDisconnected from another session.");
                    return;
                }
                cameraCapturer.eventsHandler.onCameraDisconnected();
                CameraCapturer.this.capturerObserver.onCapturerError("CameraDisconnected");
                CameraCapturer.this.stopCapture();
            }
        }

        @Override // com.ss.bytertc.base.media.camera.CameraSession.Events
        public void onCameraError(CameraSession cameraSession, String str) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                if (cameraSession != cameraCapturer.currentSession) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCameraError from another session: ");
                    sb.append(str);
                    RXLogging.e("CameraCapturer", StringBuilderCache.release(sb));
                    return;
                }
                cameraCapturer.eventsHandler.onCameraError(str);
                CameraCapturer.this.capturerObserver.onCapturerError(str);
                CameraCapturer.this.stopCapture();
            }
        }

        @Override // com.ss.bytertc.base.media.camera.CameraSession.Events
        public void onFrameCaptured(CameraSession cameraSession, VideoFrame videoFrame) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                if (cameraSession != cameraCapturer.currentSession) {
                    RXLogging.e("CameraCapturer", "onFrameCaptured from another session.");
                    return;
                }
                if (!cameraCapturer.firstFrameObserved) {
                    cameraCapturer.eventsHandler.onFirstFrameAvailable();
                    CameraCapturer.this.firstFrameObserved = true;
                }
                CameraVideoCapturer.CameraStatistics cameraStatistics = CameraCapturer.this.cameraStatistics;
                if (cameraStatistics != null) {
                    cameraStatistics.addFrame();
                }
                CameraCapturer.this.capturerObserver.onFrameCaptured(videoFrame);
            }
        }

        @Override // com.ss.bytertc.base.media.camera.CameraSession.Events
        public void onCameraConfig(int i, int i2, CameraEnumerationAndroid.CaptureFormat.FramerateRange framerateRange) {
            CameraCapturer.this.checkIsOnCameraThread();
            synchronized (CameraCapturer.this.stateLock) {
                CameraCapturer.this.eventsHandler.onCameraConfig(i, i2, framerateRange);
                CameraCapturer.this.capturerObserver.onCapturerFormatSelected(i, i2, framerateRange.min / 1000, framerateRange.max / 1000, RXPixelFormat.kUnknown.value());
            }
        }
    };
    public final Runnable openCameraTimeoutRunnable = new Runnable() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.3
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            CameraCapturer.this.eventsHandler.onCameraError("Camera failed to start within timeout.");
        }
    };
    public final Object stateLock = new Object();
    public SwitchState switchState = SwitchState.IDLE;
    public String nativeLibraryName = "bytertc";
    public boolean mEnableFollowGravity = false;

    /* loaded from: classes48.dex */
    public enum SwitchState {
        IDLE,
        PENDING,
        IN_PROGRESS
    }

    @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer
    public final /* synthetic */ void addMediaRecorderToCamera(MediaRecorder mediaRecorder, CameraVideoCapturer.MediaRecorderHandler mediaRecorderHandler) {
        CameraVideoCapturer.CC.$default$addMediaRecorderToCamera(this, mediaRecorder, mediaRecorderHandler);
    }

    public abstract void createCameraSession(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, SurfaceTextureHelper surfaceTextureHelper, String str, int i, int i2, int i3);

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void disableDoOrientation() {
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public boolean isScreencast() {
        return false;
    }

    @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer
    public final /* synthetic */ void removeMediaRecorderFromCamera(CameraVideoCapturer.MediaRecorderHandler mediaRecorderHandler) {
        CameraVideoCapturer.CC.$default$removeMediaRecorderFromCamera(this, mediaRecorderHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$turnOffFlashLight$2() {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            cameraSession.turnOffFlashLight();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$turnOnFlashLight$1() {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            cameraSession.turnOnFlashLight();
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void dispose() {
        RXLogging.w("CameraCapturer", "dispose");
        stopCapture();
    }

    public String getCameraName() {
        String str;
        synchronized (this.stateLock) {
            str = this.cameraName;
        }
        return str;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void turnOffFlashLight() {
        this.cameraThreadHandler.post(new Runnable() { // from class: X.1IiX
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$turnOffFlashLight$2();
            }
        });
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void turnOnFlashLight() {
        this.cameraThreadHandler.post(new Runnable() { // from class: X.1IiW
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$turnOnFlashLight$1();
            }
        });
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public float getCameraZoomMaxRatio() {
        final AtomicReference atomicReference = new AtomicReference(Float.valueOf(1.0f));
        ThreadUtils.invokeAtFrontUninterruptibly(this.cameraThreadHandler, new Runnable() { // from class: X.1IiY
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$getCameraZoomMaxRatio$5(atomicReference);
            }
        });
        return ((Float) atomicReference.get()).floatValue();
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int getDeviceOrientation() {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        ThreadUtils.invokeAtFrontUninterruptibly(this.cameraThreadHandler, new Runnable() { // from class: X.1IiU
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$getDeviceOrientation$7(atomicInteger);
            }
        });
        return atomicInteger.get();
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public boolean isCameraTorchSupported() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ThreadUtils.invokeAtFrontUninterruptibly(this.cameraThreadHandler, new Runnable() { // from class: X.1IiT
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$isCameraTorchSupported$0(atomicBoolean);
            }
        });
        return atomicBoolean.get();
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public boolean isCameraZoomSupported() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ThreadUtils.invokeAtFrontUninterruptibly(this.cameraThreadHandler, new Runnable() { // from class: X.1IiV
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$isCameraZoomSupported$3(atomicBoolean);
            }
        });
        return atomicBoolean.get();
    }

    public void checkIsOnCameraThread() {
        if (this.cameraThreadHandler != null && ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.cameraThreadHandler.getLooper())) {
            return;
        }
        RXLogging.e("CameraCapturer", "Check is on camera thread failed.");
        throw new RuntimeException("Not on camera thread.");
    }

    public void printStackTrace() {
        Thread looperThread;
        Handler handler = this.cameraThreadHandler;
        if (handler != null && (looperThread = ThreadMethodProxy.getLooperThread(handler.getLooper())) != null) {
            StackTraceElement[] stackTrace = looperThread.getStackTrace();
            if (stackTrace.length > 0) {
                RXLogging.w("CameraCapturer", "CameraCapturer stack trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    RXLogging.w("CameraCapturer", stackTraceElement.toString());
                }
            }
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void stopCapture() {
        RXLogging.w("CameraCapturer", "Stop capture");
        synchronized (this.stateLock) {
            while (this.sessionOpening) {
                RXLogging.w("CameraCapturer", "Stop capture: Waiting for session to open");
                try {
                    this.stateLock.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam47", "stocap", "java/lang/InterruptedException", ProfileManager.VERSION);
                    RXLogging.e("CameraCapturer", "Stop capture interrupted while waiting for the session to open.");
                    ThreadMethodProxy.currentThread().interrupt();
                    return;
                }
            }
            if (this.currentSession != null) {
                RXLogging.w("CameraCapturer", "Stop capture: Nulling session");
                CameraVideoCapturer.CameraStatistics cameraStatistics = this.cameraStatistics;
                if (cameraStatistics != null) {
                    cameraStatistics.release();
                    this.cameraStatistics = null;
                }
                final CameraSession cameraSession = this.currentSession;
                this.cameraThreadHandler.post(new Runnable() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
                this.currentSession = null;
                this.capturerObserver.onCapturerStopped();
            } else {
                RXLogging.w("CameraCapturer", "Stop capture: No session open");
            }
        }
        RXLogging.w("CameraCapturer", "Stop capture done");
    }

    @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer
    public void setOrientationMode(CameraVideoCapturer.ORIENTATION_MODE orientation_mode) {
        this.mOrientationMode = orientation_mode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getCameraZoomMaxRatio$5(AtomicReference atomicReference) {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            atomicReference.set(Float.valueOf(cameraSession.getCameraZoomMaxRatio()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isCameraTorchSupported$0(AtomicBoolean atomicBoolean) {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            atomicBoolean.set(cameraSession.isCameraTorchSupported());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isCameraZoomSupported$3(AtomicBoolean atomicBoolean) {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            atomicBoolean.set(cameraSession.isCameraZoomSupported());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceOrientation$7(AtomicInteger atomicInteger) {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            try {
                atomicInteger.set(cameraSession.getDeviceOrientation());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.cam47", "lambda$getDeviceOrientation$7", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.e("CameraCapturer", "getDeviceOrientation fail:", e);
            }
        }
    }

    public void createSessionInternal(int i) {
        this.uiThreadHandler.postDelayed(this.openCameraTimeoutRunnable, i + 10000);
        Handler handler = this.cameraThreadHandler;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (CameraCapturer.this.stateLock) {
                        CameraCapturer cameraCapturer = CameraCapturer.this;
                        cameraCapturer.createCameraSession(cameraCapturer.createSessionCallback, cameraCapturer.cameraSessionEventsHandler, cameraCapturer.applicationContext, cameraCapturer.surfaceHelper, cameraCapturer.cameraName, cameraCapturer.width, cameraCapturer.height, cameraCapturer.framerate);
                    }
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.CameraCapturer$5", "ru", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    CapturerObserver capturerObserver = CameraCapturer.this.capturerObserver;
                    if (capturerObserver != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Create VideoCapture Session fail : ");
                        sb.append(e.getMessage());
                        capturerObserver.onCapturerError(StringBuilderCache.release(sb));
                    }
                    synchronized (CameraCapturer.this.stateLock) {
                        CameraCapturer cameraCapturer2 = CameraCapturer.this;
                        cameraCapturer2.sessionOpening = false;
                        cameraCapturer2.stateLock.notifyAll();
                    }
                }
            }
        }, i);
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int enableFollowGravity(final boolean z) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        ThreadUtils.invokeAtFrontUninterruptibly(this.cameraThreadHandler, new Runnable() { // from class: X.1IiS
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$enableFollowGravity$6(z, atomicInteger);
            }
        });
        int i = atomicInteger.get();
        if (i == 0) {
            this.mEnableFollowGravity = z;
        }
        return i;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int setCameraZoomRatio(final float f) {
        final AtomicInteger atomicInteger = new AtomicInteger(1);
        ThreadUtils.invokeAtFrontUninterruptibly(this.cameraThreadHandler, new Runnable() { // from class: X.1IiR
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setCameraZoomRatio$4(f, atomicInteger);
            }
        });
        return atomicInteger.get();
    }

    @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer
    public void switchCamera(final CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        RXLogging.w("CameraCapturer", "switchCamera");
        Handler handler = this.cameraThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CameraCapturer.this.switchCameraInternal(cameraSwitchHandler);
                }
            });
        }
    }

    public void switchCameraInternal(CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        RXLogging.w("CameraCapturer", "switchCamera internal");
        String[] deviceNames = this.cameraEnumerator.getDeviceNames();
        if (deviceNames.length < 2) {
            if (cameraSwitchHandler != null) {
                cameraSwitchHandler.onCameraSwitchError("No camera to switch to.");
                return;
            }
            return;
        }
        synchronized (this.stateLock) {
            if (this.switchState != SwitchState.IDLE) {
                reportCameraSwitchError("Camera switch already in progress.", cameraSwitchHandler);
                return;
            }
            boolean z = this.sessionOpening;
            if (!z && this.currentSession == null) {
                reportCameraSwitchError("switchCamera: camera is not running.", cameraSwitchHandler);
                return;
            }
            this.switchEventsHandler = cameraSwitchHandler;
            if (z) {
                this.switchState = SwitchState.PENDING;
                return;
            }
            this.switchState = SwitchState.IN_PROGRESS;
            RXLogging.w("CameraCapturer", "switchCamera: Stopping session");
            CameraVideoCapturer.CameraStatistics cameraStatistics = this.cameraStatistics;
            if (cameraStatistics != null) {
                cameraStatistics.release();
                this.cameraStatistics = null;
            }
            final CameraSession cameraSession = this.currentSession;
            Handler handler = this.cameraThreadHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
            }
            this.currentSession = null;
            this.cameraName = deviceNames[(Arrays.asList(deviceNames).indexOf(this.cameraName) + 1) % deviceNames.length];
            this.sessionOpening = true;
            this.openAttemptsRemaining = 1;
            createSessionInternal(0);
            RXLogging.w("CameraCapturer", "switchCamera done");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enableFollowGravity$6(boolean z, AtomicInteger atomicInteger) {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            atomicInteger.set(cameraSession.enableFollowGravity(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCameraZoomRatio$4(float f, AtomicInteger atomicInteger) {
        CameraSession cameraSession = this.currentSession;
        if (cameraSession != null) {
            cameraSession.setCameraZoomRatio(f);
            atomicInteger.set(0);
        }
    }

    private void reportCameraSwitchError(String str, CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        RXLogging.e("CameraCapturer", str);
        if (cameraSwitchHandler != null) {
            cameraSwitchHandler.onCameraSwitchError(str);
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        Handler handler;
        this.applicationContext = context;
        synchronized (this.stateLock) {
            this.capturerObserver = capturerObserver;
        }
        this.surfaceHelper = surfaceTextureHelper;
        if (surfaceTextureHelper == null) {
            handler = null;
        } else {
            handler = surfaceTextureHelper.getHandler();
        }
        this.cameraThreadHandler = handler;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void changeCaptureFormat(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCaptureFormat: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("@");
        sb.append(i3);
        RXLogging.w("CameraCapturer", StringBuilderCache.release(sb));
        synchronized (this.stateLock) {
            stopCapture();
            startCapture(i, i2, i3);
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void startCapture(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCapture: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("@");
        sb.append(i3);
        RXLogging.w("CameraCapturer", StringBuilderCache.release(sb));
        if (this.applicationContext != null) {
            synchronized (this.stateLock) {
                if (!this.sessionOpening && this.currentSession == null) {
                    this.width = i;
                    this.height = i2;
                    this.framerate = i3;
                    this.sessionOpening = true;
                    this.openAttemptsRemaining = 3;
                    createSessionInternal(0);
                    return;
                }
                RXLogging.w("CameraCapturer", "Session already open");
                return;
            }
        }
        throw new RuntimeException("CameraCapturer must be initialized before calling startCapture.");
    }

    public CameraCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraEnumerator cameraEnumerator) {
        this.eventsHandler = cameraEventsHandler == null ? new CameraVideoCapturer.CameraEventsHandler() { // from class: com.ss.bytertc.base.media.camera.CameraCapturer.4
            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onCameraClosed() {
                RXLogging.w("CameraCapturer", "CameraEventsHandler onCameraClosed");
            }

            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onCameraDisconnected() {
                RXLogging.e("CameraCapturer", "CameraEventsHandler onCameraDisconnected");
            }

            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onFirstFrameAvailable() {
                RXLogging.w("CameraCapturer", "CameraEventsHandler onFirstFrameAvailable");
            }

            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onCameraError(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraEventsHandler onCameraError: ");
                sb.append(str2);
                RXLogging.e("CameraCapturer", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onCameraFreezed(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraEventsHandler onCameraFreezed: ");
                sb.append(str2);
                RXLogging.e("CameraCapturer", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onCameraOpening(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraEventsHandler onCameraOpening");
                sb.append(str2);
                RXLogging.w("CameraCapturer", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraEventsHandler
            public void onCameraConfig(int i, int i2, CameraEnumerationAndroid.CaptureFormat.FramerateRange framerateRange) {
                RXLogging.w("CameraCapturer", "CameraEventsHandler onCameraClosed");
            }
        } : cameraEventsHandler;
        this.cameraEnumerator = cameraEnumerator;
        this.cameraName = str;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CameraCapturer_<init>_uiThreadHandler");
        this.uiThreadHandler = transmitHandler;
        String[] deviceNames = cameraEnumerator.getDeviceNames();
        if (deviceNames.length != 0) {
            if (Arrays.asList(deviceNames).contains(this.cameraName)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera name ");
            sb.append(this.cameraName);
            sb.append(" does not match any known camera device.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("No cameras attached.");
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void startCapture(int i, int i2, int i3, int i4) {
        startCapture(i, i2, i3);
    }
}
