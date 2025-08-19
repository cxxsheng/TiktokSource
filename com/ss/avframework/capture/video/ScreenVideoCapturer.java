package com.ss.avframework.capture.video;

import X.InterfaceC627850OdA;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;
import com.xiaomi.push.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class ScreenVideoCapturer extends VideoCapturer implements InterfaceC627850OdA {
    public static final AtomicInteger virtualDisplayCreateCnt = new AtomicInteger();
    public static final AtomicInteger virtualDisplayReleaseCnt = new AtomicInteger();
    public int fps;
    public int frameInterval;
    public int height;
    public boolean isDisposed;
    public boolean isStopping;
    public Context mApplicationContext;
    public boolean mEnableCapturePermissionsConflictOpt;
    public long mNextFrameTimeStamp;
    public final VideoCapturer.VideoCapturerObserver mObserver;
    public MediaProjection mediaProjection;
    public MediaProjectionManager mediaProjectionManager;
    public final Intent mediaProjectionPermissionResultData;
    public long numCapturedFrames;
    public SurfaceTextureHelper surfaceTextureHelper;
    public VirtualDisplay virtualDisplay;
    public int width;
    public String mVirtualDisplayName = "WebRTC_ScreenCapture";
    public final MediaProjection.Callback mediaProjectionCallback = new MediaProjection.Callback() { // from class: com.ss.avframework.capture.video.ScreenVideoCapturer.1
        public static MediaProjection com_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection(MediaProjectionManager mediaProjectionManager, int i, Intent intent) {
            if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
                return mediaProjectionManager.getMediaProjection(i, intent);
            }
            Object[] objArr = {Integer.valueOf(i), intent};
            if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
                return mediaProjectionManager.getMediaProjection(i, intent);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
            extraInfo.setHashTokenValue(355816506);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
            return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(i, intent);
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            ScreenVideoCapturer screenVideoCapturer = ScreenVideoCapturer.this;
            if (screenVideoCapturer.mObserver != null) {
                try {
                    Context context = screenVideoCapturer.mApplicationContext;
                    if (context != null) {
                        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("rMediaProjectionManager:");
                        sb.append(mediaProjectionManager);
                        AVLog.logKibana(6, "ScreenVideoCapturer", StringBuilderCache.release(sb), null);
                        if (mediaProjectionManager != null) {
                            MediaProjection mediaProjectionCom_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection = com_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection(mediaProjectionManager, -1, ScreenVideoCapturer.this.mediaProjectionPermissionResultData);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("rMediaProjectionManager's MediaProjection:");
                            sb2.append(mediaProjectionCom_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection);
                            AVLog.logKibana(6, "ScreenVideoCapturer", StringBuilderCache.release(sb2), null);
                        }
                    }
                    ScreenVideoCapturer screenVideoCapturer2 = ScreenVideoCapturer.this;
                    MediaProjectionManager mediaProjectionManager2 = screenVideoCapturer2.mediaProjectionManager;
                    if (mediaProjectionManager2 != null) {
                        MediaProjection mediaProjectionCom_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection2 = com_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection(mediaProjectionManager2, -1, screenVideoCapturer2.mediaProjectionPermissionResultData);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("MediaProjectionManager's MediaProjection:");
                        sb3.append(mediaProjectionCom_ss_avframework_capture_video_ScreenVideoCapturer$1_355816506_android_media_projection_MediaProjectionManager_getMediaProjection2);
                        AVLog.logKibana(6, "ScreenVideoCapturer", StringBuilderCache.release(sb3), null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.cap.vi.ScreenVideoCapturer$1", "osto", "java/lang/Exception", ProfileManager.VERSION);
                    AVLog.logKibana(6, "ScreenVideoCapturer", e.toString(), e);
                }
                ScreenVideoCapturer screenVideoCapturer3 = ScreenVideoCapturer.this;
                if (!screenVideoCapturer3.isStopping) {
                    screenVideoCapturer3.mObserver.onVideoCaptureError(-201, new Exception("mediaProjection session is no longer valid"));
                }
            }
            MediaProjection mediaProjection = ScreenVideoCapturer.this.mediaProjection;
            if (mediaProjection != null) {
                mediaProjection.unregisterCallback(this);
            }
        }
    };
    public final Runnable mDupFrameTask = new Runnable() { // from class: com.ss.avframework.capture.video.ScreenVideoCapturer.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ScreenVideoCapturer screenVideoCapturer = ScreenVideoCapturer.this;
            SurfaceTextureHelper surfaceTextureHelper = screenVideoCapturer.surfaceTextureHelper;
            if (surfaceTextureHelper != null && screenVideoCapturer.mStat == 1) {
                surfaceTextureHelper.insertTextureFrameIfNeed();
            }
        }
    };
    public int mStat = 2;

    /* renamed from: com_ss_avframework_capture_video_ScreenVideoCapturer_-685158647_android_media_projection_MediaProjectionManager_getMediaProjection, reason: not valid java name */
    public static MediaProjection m1001xc49b6539(MediaProjectionManager mediaProjectionManager, int i, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        Object[] objArr = {Integer.valueOf(i), intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(-685158647);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(i, intent);
    }

    public static VirtualDisplay com_ss_avframework_capture_video_ScreenVideoCapturer_1832284739_android_media_projection_MediaProjection_createVirtualDisplay(MediaProjection mediaProjection, String str, int i, int i2, int i3, int i4, Surface surface, VirtualDisplay.Callback callback, Handler handler) {
        if (HeliosOptimize.shouldSkip(102107, mediaProjection)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), surface, callback, handler};
        if (HeliosOptimize.shouldSkip(102107, mediaProjection, objArr)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;");
        extraInfo.setHashTokenValue(1832284739);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102107, "android/media/projection/MediaProjection", "createVirtualDisplay", mediaProjection, objArr, "android.hardware.display.VirtualDisplay", extraInfo);
        return resultPreInvoke.isIntercept() ? (VirtualDisplay) resultPreInvoke.getReturnValue() : mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer, com.ss.avframework.engine.VideoSource
    public boolean isScreenCast() {
        return true;
    }

    public long getNumCapturedFrames() {
        return this.numCapturedFrames;
    }

    public String getVirtualDisplayName() {
        return this.mVirtualDisplayName;
    }

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return this.mStat;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public void stop() {
        stopCapture();
    }

    private void checkNotDisposed() {
        if (!this.isDisposed) {
        } else {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    private synchronized void dispose() {
        this.isDisposed = true;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        dispose();
        super.release();
        this.mStat = 2;
    }

    public synchronized void stopCapture() {
        checkNotDisposed();
        this.isStopping = true;
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: com.ss.avframework.capture.video.ScreenVideoCapturer.3
            public CallbackRunnable _d_p;

            public static void com_ss_avframework_capture_video_ScreenVideoCapturer$3_1368886342_android_hardware_display_VirtualDisplay_release(VirtualDisplay virtualDisplay) {
                if (HeliosOptimize.shouldSkip(102103, virtualDisplay)) {
                    virtualDisplay.release();
                    return;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102103, virtualDisplay, objArr)) {
                    virtualDisplay.release();
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(1368886342);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102103, "android/hardware/display/VirtualDisplay", BuildConfig.BUILD_TYPE, virtualDisplay, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                virtualDisplay.release();
            }

            public static void com_ss_avframework_capture_video_ScreenVideoCapturer$3_1368886342_android_media_projection_MediaProjection_stop(MediaProjection mediaProjection) {
                if (HeliosOptimize.shouldSkip(102102, mediaProjection)) {
                    mediaProjection.stop();
                    return;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102102, mediaProjection, objArr)) {
                    mediaProjection.stop();
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(1368886342);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102102, "android/media/projection/MediaProjection", "stop", mediaProjection, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                mediaProjection.stop();
            }

            @Override // java.lang.Runnable
            public void run() {
                QmiHandler.removeCallbacks2(ScreenVideoCapturer.this.surfaceTextureHelper.getHandler(), ScreenVideoCapturer.this.mDupFrameTask);
                ScreenVideoCapturer.this.surfaceTextureHelper.stopListening();
                VirtualDisplay virtualDisplay = ScreenVideoCapturer.this.virtualDisplay;
                if (virtualDisplay != null) {
                    com_ss_avframework_capture_video_ScreenVideoCapturer$3_1368886342_android_hardware_display_VirtualDisplay_release(virtualDisplay);
                    ScreenVideoCapturer.virtualDisplayReleaseCnt.incrementAndGet();
                    ScreenVideoCapturer.this.virtualDisplay = null;
                }
                ScreenVideoCapturer screenVideoCapturer = ScreenVideoCapturer.this;
                if (screenVideoCapturer.mApplicationContext != null) {
                    screenVideoCapturer.mApplicationContext = null;
                }
                MediaProjection mediaProjection = screenVideoCapturer.mediaProjection;
                if (mediaProjection != null) {
                    mediaProjection.unregisterCallback(screenVideoCapturer.mediaProjectionCallback);
                    try {
                        AVLog.ioi("ScreenVideoCapturer", "MediaProjection stop " + ScreenVideoCapturer.this.mediaProjection);
                        com_ss_avframework_capture_video_ScreenVideoCapturer$3_1368886342_android_media_projection_MediaProjection_stop(ScreenVideoCapturer.this.mediaProjection);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.cap.vi.ScreenVideoCapturer$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        AVLog.ioe("ScreenVideoCapturer", "MediaProjection stop exception: " + e.getMessage());
                    }
                    ScreenVideoCapturer screenVideoCapturer2 = ScreenVideoCapturer.this;
                    screenVideoCapturer2.mediaProjection = null;
                    VideoCapturer.VideoCapturerObserver videoCapturerObserver = screenVideoCapturer2.mObserver;
                    if (videoCapturerObserver != null) {
                        videoCapturerObserver.onVideoCaptureStopped();
                    }
                }
                ScreenVideoCapturer.this.mStat = 0;
            }
        });
    }

    public boolean createVirtualDisplay() {
        this.surfaceTextureHelper.getSurfaceTexture().setDefaultBufferSize(this.width, this.height);
        try {
            if (this.mEnableCapturePermissionsConflictOpt) {
                DisplayManager displayManager = (DisplayManager) this.mApplicationContext.getSystemService("display");
                if (displayManager == null) {
                    AVLog.ioe("ScreenVideoCapturer", "display is null.");
                }
                this.virtualDisplay = displayManager.createVirtualDisplay(this.mVirtualDisplayName, this.width, this.height, 400, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), 16, null, null);
                AVLog.ioe("ScreenVideoCapturer", "create virtualDisplay by displayManager!");
            } else {
                this.virtualDisplay = com_ss_avframework_capture_video_ScreenVideoCapturer_1832284739_android_media_projection_MediaProjection_createVirtualDisplay(this.mediaProjection, this.mVirtualDisplayName, this.width, this.height, 400, 3, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), null, null);
            }
            virtualDisplayCreateCnt.incrementAndGet();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cap.vi.ScreenVideoCapturer", "createVirtualDisplay", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaProjection.createVirtualDisplay exception. create count ");
            sb.append(virtualDisplayCreateCnt.get());
            sb.append(", release count ");
            sb.append(virtualDisplayReleaseCnt.get());
            AVLog.logKibana(6, "ScreenVideoCapturer", StringBuilderCache.release(sb), e);
            VideoCapturer.VideoCapturerObserver videoCapturerObserver = this.mObserver;
            if (videoCapturerObserver != null) {
                videoCapturerObserver.onVideoCaptureError(-204, e);
                return false;
            }
            return false;
        }
    }

    public void enableCapturePermissionsConflictOpt(boolean z) {
        this.mEnableCapturePermissionsConflictOpt = z;
    }

    public void setVirtualDisplayName(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            this.mVirtualDisplayName = str;
        }
    }

    private boolean keepFrame(long j) {
        long j2 = this.mNextFrameTimeStamp;
        if (j2 > 0) {
            long j3 = j2 - j;
            long jAbs = Math.abs(j3);
            int i = this.frameInterval;
            if (jAbs < i * 2) {
                if (j3 > 0) {
                    return false;
                }
                this.mNextFrameTimeStamp += i;
                return true;
            }
        }
        this.mNextFrameTimeStamp = j + (this.frameInterval / 2);
        return true;
    }

    public ScreenVideoCapturer(Intent intent, VideoCapturer.VideoCapturerObserver videoCapturerObserver) {
        this.mediaProjectionPermissionResultData = intent;
        this.mObserver = videoCapturerObserver;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public synchronized void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context) {
        checkNotDisposed();
        this.mApplicationContext = context;
        if (surfaceTextureHelper != null) {
            this.surfaceTextureHelper = surfaceTextureHelper;
            this.mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
            this.mStat = 0;
        } else {
            throw new RuntimeException("surfaceTextureHelper not set.");
        }
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public void start(int i, int i2, int i3) {
        startCapture(i, i2, i3);
    }

    public synchronized void changeCaptureFormat(int i, int i2, int i3) {
        checkNotDisposed();
        this.width = i;
        this.height = i2;
        if (this.virtualDisplay == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: com.ss.avframework.capture.video.ScreenVideoCapturer.4
            public CallbackRunnable _d_p;

            public static void com_ss_avframework_capture_video_ScreenVideoCapturer$4_1368886343_android_hardware_display_VirtualDisplay_release(VirtualDisplay virtualDisplay) {
                if (HeliosOptimize.shouldSkip(102103, virtualDisplay)) {
                    virtualDisplay.release();
                    return;
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102103, virtualDisplay, objArr)) {
                    virtualDisplay.release();
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(1368886343);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102103, "android/hardware/display/VirtualDisplay", BuildConfig.BUILD_TYPE, virtualDisplay, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                virtualDisplay.release();
            }

            @Override // java.lang.Runnable
            public void run() {
                com_ss_avframework_capture_video_ScreenVideoCapturer$4_1368886343_android_hardware_display_VirtualDisplay_release(ScreenVideoCapturer.this.virtualDisplay);
                ScreenVideoCapturer.virtualDisplayReleaseCnt.incrementAndGet();
                ScreenVideoCapturer.this.createVirtualDisplay();
            }
        });
    }

    @Override // X.InterfaceC627850OdA
    public void onTextureFrameAvailable(int i, float[] fArr, long j) {
        QmiHandler.removeCallbacks2(this.surfaceTextureHelper.getHandler(), this.mDupFrameTask);
        this.surfaceTextureHelper.getHandler().postDelayed(this.mDupFrameTask, this.frameInterval);
        this.numCapturedFrames++;
        long j2 = j / 1000;
        if (!keepFrame(j2 / 1000)) {
            this.surfaceTextureHelper.returnTextureFrame(true);
            return;
        }
        VideoFrame.TextureBuffer textureBufferCreateTextureBuffer = this.surfaceTextureHelper.createTextureBuffer(this.width, this.height, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr));
        onFrame(textureBufferCreateTextureBuffer, this.width, this.height, 0, j2);
        textureBufferCreateTextureBuffer.release();
    }

    public synchronized void startCapture(int i, int i2, int i3) {
        checkNotDisposed();
        this.width = i;
        this.height = i2;
        this.fps = i3;
        this.frameInterval = 1000 / i3;
        this.isStopping = false;
        if (!this.mEnableCapturePermissionsConflictOpt) {
            try {
                this.mediaProjection = m1001xc49b6539(this.mediaProjectionManager, -1, this.mediaProjectionPermissionResultData);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MediaProjectionManager getMediaProjection ");
                sb.append(this.mediaProjection);
                AVLog.ioi("ScreenVideoCapturer", StringBuilderCache.release(sb));
                MediaProjection mediaProjection = this.mediaProjection;
                if (mediaProjection == null) {
                    this.mObserver.onVideoCaptureError(-203, new Exception("mediaProjection is null, please check permission"));
                    return;
                }
                mediaProjection.registerCallback(this.mediaProjectionCallback, this.surfaceTextureHelper.getHandler());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cap.vi.ScreenVideoCapturer", "stcap", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MediaProjectionManager getMediaProjection fail: ");
                sb2.append(e.getMessage());
                AVLog.ioe("ScreenVideoCapturer", StringBuilderCache.release(sb2));
                this.mObserver.onVideoCaptureError(-202, e);
                return;
            }
        }
        if (!createVirtualDisplay()) {
            return;
        }
        this.surfaceTextureHelper.startListening(this);
        this.mStat = 1;
        VideoCapturer.VideoCapturerObserver videoCapturerObserver = this.mObserver;
        if (videoCapturerObserver != null) {
            videoCapturerObserver.onVideoCaptureStarted();
        }
    }
}
