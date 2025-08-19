package com.ss.bytertc.base.media.camera;

import android.media.MediaRecorder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.VideoCapturer;
import com.ss.bytertc.base.media.camera.CameraEnumerationAndroid;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public interface CameraVideoCapturer extends VideoCapturer {

    /* loaded from: classes50.dex */
    public interface CameraEventsHandler {
        void onCameraClosed();

        void onCameraConfig(int i, int i2, CameraEnumerationAndroid.CaptureFormat.FramerateRange framerateRange);

        void onCameraDisconnected();

        void onCameraError(String str);

        void onCameraFreezed(String str);

        void onCameraOpening(String str);

        void onFirstFrameAvailable();
    }

    /* loaded from: classes50.dex */
    public interface CameraSwitchHandler {
        void onCameraSwitchDone(boolean z);

        void onCameraSwitchError(String str);
    }

    public interface MediaRecorderHandler {
        void onMediaRecorderError(String str);

        void onMediaRecorderSuccess();
    }

    void addMediaRecorderToCamera(MediaRecorder mediaRecorder, MediaRecorderHandler mediaRecorderHandler);

    void removeMediaRecorderFromCamera(MediaRecorderHandler mediaRecorderHandler);

    void setOrientationMode(ORIENTATION_MODE orientation_mode);

    void switchCamera(CameraSwitchHandler cameraSwitchHandler);

    public enum ORIENTATION_MODE {
        ORIENTATION_MODE_ADAPTIVE(0),
        ORIENTATION_MODE_FIXED_LANDSCAPE(1),
        ORIENTATION_MODE_FIXED_PORTRAIT(2);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static ORIENTATION_MODE convertFromInt(int i) {
            return values()[i];
        }

        ORIENTATION_MODE(int i) {
            this.value = i;
        }
    }

    public static class CameraStatistics {
        public final Runnable cameraObserver;
        public final CameraEventsHandler eventsHandler;
        public int frameCount;
        public int freezePeriodCount;
        public final SurfaceTextureHelper surfaceTextureHelper;

        public void addFrame() {
            checkThread();
            this.frameCount++;
        }

        public void release() {
            QmiHandler.removeCallbacks2(this.surfaceTextureHelper.getHandler(), this.cameraObserver);
        }

        private void checkThread() {
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.surfaceTextureHelper.getHandler().getLooper())) {
            } else {
                throw new IllegalStateException("Wrong thread");
            }
        }

        public CameraStatistics(SurfaceTextureHelper surfaceTextureHelper, CameraEventsHandler cameraEventsHandler) {
            Runnable runnable = new Runnable() { // from class: com.ss.bytertc.base.media.camera.CameraVideoCapturer.CameraStatistics.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int iRound = Math.round((CameraStatistics.this.frameCount * 1000.0f) / 2000.0f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Camera fps: ");
                    sb.append(iRound);
                    sb.append(".");
                    RXLogging.i("CameraStatistics", StringBuilderCache.release(sb));
                    CameraStatistics cameraStatistics = CameraStatistics.this;
                    if (cameraStatistics.frameCount == 0) {
                        int i = cameraStatistics.freezePeriodCount + 1;
                        cameraStatistics.freezePeriodCount = i;
                        if (i * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL >= 4000 && cameraStatistics.eventsHandler != null) {
                            RXLogging.e("CameraStatistics", "Camera freezed.");
                            if (CameraStatistics.this.surfaceTextureHelper.isTextureInUse()) {
                                CameraStatistics.this.eventsHandler.onCameraFreezed("Camera failure. Client must return video buffers.");
                                return;
                            } else {
                                CameraStatistics.this.eventsHandler.onCameraFreezed("Camera failure.");
                                return;
                            }
                        }
                    } else {
                        cameraStatistics.freezePeriodCount = 0;
                    }
                    cameraStatistics.frameCount = 0;
                    cameraStatistics.surfaceTextureHelper.getHandler().postDelayed(this, 2000L);
                }
            };
            this.cameraObserver = runnable;
            if (surfaceTextureHelper != null) {
                this.surfaceTextureHelper = surfaceTextureHelper;
                this.eventsHandler = cameraEventsHandler;
                this.frameCount = 0;
                this.freezePeriodCount = 0;
                surfaceTextureHelper.getHandler().postDelayed(runnable, 2000L);
                return;
            }
            throw new IllegalArgumentException("SurfaceTextureHelper is null");
        }
    }

    /* renamed from: com.ss.bytertc.base.media.camera.CameraVideoCapturer$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$removeMediaRecorderFromCamera(CameraVideoCapturer cameraVideoCapturer, MediaRecorderHandler mediaRecorderHandler) {
            throw new UnsupportedOperationException("Deprecated and not implemented.");
        }

        public static void $default$addMediaRecorderToCamera(CameraVideoCapturer cameraVideoCapturer, MediaRecorder mediaRecorder, MediaRecorderHandler mediaRecorderHandler) {
            throw new UnsupportedOperationException("Deprecated and not implemented.");
        }
    }
}
