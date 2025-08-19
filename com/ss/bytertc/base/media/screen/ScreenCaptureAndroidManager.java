package com.ss.bytertc.base.media.screen;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.VideoFrame;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.base.media.CapturerObserver;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.VideoCapturer;
import com.ss.bytertc.base.media.VideoSink;
import com.ss.bytertc.base.media.camera.CameraSession;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes30.dex */
public class ScreenCaptureAndroidManager implements VideoCapturer, VideoSink {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public CapturerObserver capturerObserver;
    public int frameRate;
    public int height;
    public boolean isDisposed;
    public boolean isSurfaceDispose;
    public Context mContext;
    public DeviceOrientation mCurrentOrientation;
    public Display mDisplay;
    public boolean mEnableDoOrientation;
    public int mFrameIndex;
    public Map<Integer, CountDownLatch> mLocks;
    public boolean mPicoCapture2DTexture;
    public boolean mPicoCreateMediaProjection;
    public boolean mPicoNotCheckOrientation;
    public int mPicoVirtualDisplayDpi;
    public int mPicoVirtualDisplayFlag;
    public String mPicoVirtualDisplayName;
    public EglBase.Context mSharedContext;
    public Map<Integer, VideoFrame> mVideoFrames;
    public MediaProjection mediaProjection;
    public MediaProjection.Callback mediaProjectionCallback;
    public MediaProjectionManager mediaProjectionManager;
    public Intent mediaProjectionPermissionResultData;
    public long numCapturedFrames;
    public SurfaceTextureHelper surfaceTextureHelper;
    public VirtualDisplay virtualDisplay;
    public int width;

    public enum DeviceOrientation {
        PORTRAIT,
        LANDSCAPE
    }

    public static final class HOLDER {
        public static final ScreenCaptureAndroidManager INSTANCE = new ScreenCaptureAndroidManager();
    }

    public static MediaProjection com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_1686403008_android_media_projection_MediaProjectionManager_getMediaProjection(MediaProjectionManager mediaProjectionManager, int i, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        Object[] objArr = {Integer.valueOf(i), intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(1686403008);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(i, intent);
    }

    public static void com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_2118675535_android_hardware_display_VirtualDisplay_release(VirtualDisplay virtualDisplay) {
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
        extraInfo.setHashTokenValue(2118675535);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102103, "android/hardware/display/VirtualDisplay", BuildConfig.BUILD_TYPE, virtualDisplay, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        virtualDisplay.release();
    }

    public static VirtualDisplay com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_2118675535_android_media_projection_MediaProjection_createVirtualDisplay(MediaProjection mediaProjection, String str, int i, int i2, int i3, int i4, Surface surface, VirtualDisplay.Callback callback, Handler handler) {
        if (HeliosOptimize.shouldSkip(102107, mediaProjection)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), surface, callback, handler};
        if (HeliosOptimize.shouldSkip(102107, mediaProjection, objArr)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;");
        extraInfo.setHashTokenValue(2118675535);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102107, "android/media/projection/MediaProjection", "createVirtualDisplay", mediaProjection, objArr, "android.hardware.display.VirtualDisplay", extraInfo);
        return resultPreInvoke.isIntercept() ? (VirtualDisplay) resultPreInvoke.getReturnValue() : mediaProjection.createVirtualDisplay(str, i, i2, i3, i4, surface, callback, handler);
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int enableFollowGravity(boolean z) {
        return -1;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public float getCameraZoomMaxRatio() {
        return 1.0f;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public boolean isCameraTorchSupported() {
        return false;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public boolean isCameraZoomSupported() {
        return false;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public boolean isScreencast() {
        return true;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int setCameraZoomRatio(float f) {
        return 0;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void turnOffFlashLight() {
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void turnOnFlashLight() {
    }

    public static ScreenCaptureAndroidManager INSTANCE() {
        return HOLDER.INSTANCE;
    }

    public MediaProjection getMediaProjection() {
        return this.mediaProjection;
    }

    public long getNumCapturedFrames() {
        return this.numCapturedFrames;
    }

    private void checkNotDisposed() {
        if (!this.isDisposed) {
        } else {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void disableDoOrientation() {
        RXLogging.w("ScreenCapture", "[ScreenCapture] call |disableDoOrientation|");
        this.mEnableDoOrientation = false;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int getDeviceOrientation() {
        return CameraSession.CC.getDeviceUIOrientation(ContextUtils.getApplicationContext());
    }

    private int getDeviceRotation() {
        int rotation = this.mDisplay.getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    return 0;
                }
                return 270;
            }
            return 180;
        }
        return 90;
    }

    private DeviceOrientation getDisplayOrientation() {
        if (this.mContext.getResources().getConfiguration().orientation == 1) {
            return DeviceOrientation.PORTRAIT;
        }
        return DeviceOrientation.LANDSCAPE;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void dispose() {
        SurfaceTextureHelper surfaceTextureHelper;
        this.isDisposed = true;
        if (this.isSurfaceDispose && (surfaceTextureHelper = this.surfaceTextureHelper) != null) {
            surfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void stopCapture() {
        checkNotDisposed();
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: com.ss.bytertc.base.media.screen.ScreenCaptureAndroidManager.1
            public CallbackRunnable _d_p;

            public static void com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager$1_1712538196_android_hardware_display_VirtualDisplay_release(VirtualDisplay virtualDisplay) {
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
                extraInfo.setHashTokenValue(1712538196);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102103, "android/hardware/display/VirtualDisplay", BuildConfig.BUILD_TYPE, virtualDisplay, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                virtualDisplay.release();
            }

            @Override // java.lang.Runnable
            public void run() {
                ScreenCaptureAndroidManager.this.surfaceTextureHelper.stopListening();
                ScreenCaptureAndroidManager.this.capturerObserver.onCapturerStopped();
                VirtualDisplay virtualDisplay = ScreenCaptureAndroidManager.this.virtualDisplay;
                if (virtualDisplay != null) {
                    com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager$1_1712538196_android_hardware_display_VirtualDisplay_release(virtualDisplay);
                    ScreenCaptureAndroidManager.this.virtualDisplay = null;
                }
                ScreenCaptureAndroidManager screenCaptureAndroidManager = ScreenCaptureAndroidManager.this;
                MediaProjection mediaProjection = screenCaptureAndroidManager.mediaProjection;
                if (mediaProjection != null) {
                    mediaProjection.unregisterCallback(screenCaptureAndroidManager.mediaProjectionCallback);
                    ScreenCaptureAndroidManager.this.mediaProjection = null;
                }
                ScreenCaptureAndroidManager.this.mCurrentOrientation = null;
            }
        });
    }

    public ScreenCaptureAndroidManager() {
        this.mEnableDoOrientation = true;
        this.mPicoVirtualDisplayName = "RTCScreenCapture";
        this.mPicoVirtualDisplayDpi = 400;
        this.mPicoVirtualDisplayFlag = 11;
        this.mVideoFrames = new HashMap();
        this.mLocks = new HashMap();
    }

    private boolean maybeDoRotation() {
        int deviceRotation = getDeviceRotation();
        DeviceOrientation deviceOrientation = getDeviceOrientation(deviceRotation);
        DeviceOrientation displayOrientation = getDisplayOrientation();
        if (displayOrientation == this.mCurrentOrientation) {
            return false;
        }
        this.mCurrentOrientation = displayOrientation;
        if (!this.mEnableDoOrientation) {
            RXLogging.w("ScreenCapture", "[ScreenCapture] DoRotation is disabled, ignore the request");
            return false;
        }
        RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |maybeDoRotation| and orientation != mCurrentOrientation, rotation:%d, orientation:%s, orientation1:%s", Integer.valueOf(deviceRotation), displayOrientation.toString(), deviceOrientation.toString()));
        rotateCaptureOrientation(displayOrientation);
        return true;
    }

    private boolean updateVirtualDisplayConfig() {
        int i;
        RXLogging.w("ScreenCapture", String.format("[ScreenCapture] updateVirtualDisplayConfig width=%d, height=%d", Integer.valueOf(this.width), Integer.valueOf(this.height)));
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 34) {
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] recreate virtual display for android version:%d", Integer.valueOf(i2)));
            return false;
        }
        if (this.mediaProjection == null) {
            RXLogging.e("ScreenCapture", "updateVirtualDisplayConfig failed, mediaProjection is null");
            return false;
        }
        if (this.virtualDisplay == null) {
            RXLogging.e("ScreenCapture", "updateVirtualDisplayConfig failed, virtualDisplay is null");
            return false;
        }
        SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.stopListening();
            this.surfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
        if (this.mPicoVirtualDisplayName != null) {
            i = this.mPicoVirtualDisplayDpi;
        } else {
            i = 400;
        }
        this.virtualDisplay.setSurface(null);
        this.virtualDisplay.resize(this.width, this.height, i);
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("RXLocalCapturer", this.mSharedContext, false, this.mPicoCapture2DTexture);
        this.surfaceTextureHelper = surfaceTextureHelperCreate;
        if (surfaceTextureHelperCreate == null) {
            CapturerObserver capturerObserver = this.capturerObserver;
            if (capturerObserver != null) {
                capturerObserver.onCapturerError("surfaceTextureHelper is null.");
            }
            throw new RuntimeException("surfaceTextureHelper is null.");
        }
        surfaceTextureHelperCreate.setTextureSize(this.width, this.height);
        this.surfaceTextureHelper.setMinFps(this.frameRate);
        this.virtualDisplay.setSurface(new Surface(this.surfaceTextureHelper.getSurfaceTexture()));
        this.surfaceTextureHelper.startListening(this);
        return true;
    }

    public void createVirtualDisplay() {
        CapturerObserver capturerObserver;
        if (updateVirtualDisplayConfig()) {
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call updateVirtualDisplayConfig success, width=%d, height=%d", Integer.valueOf(this.width), Integer.valueOf(this.height)));
            return;
        }
        if (this.mediaProjection == null) {
            RXLogging.e("ScreenCapture", "createVirtualDisplay failed, mediaProjection is null");
            return;
        }
        if (this.virtualDisplay != null) {
            RXLogging.e("ScreenCapture", "[ScreenCapture] release current virtualdisplay");
            com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_2118675535_android_hardware_display_VirtualDisplay_release(this.virtualDisplay);
            this.virtualDisplay = null;
        }
        this.surfaceTextureHelper.setTextureSize(this.width, this.height);
        try {
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |createVirtualDisplay|,  width=%d, height=%d", Integer.valueOf(this.width), Integer.valueOf(this.height)));
            String str = this.mPicoVirtualDisplayName;
            if (str != null) {
                this.virtualDisplay = com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_2118675535_android_media_projection_MediaProjection_createVirtualDisplay(this.mediaProjection, str, this.width, this.height, this.mPicoVirtualDisplayDpi, this.mPicoVirtualDisplayFlag, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), null, null);
            } else {
                this.virtualDisplay = com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_2118675535_android_media_projection_MediaProjection_createVirtualDisplay(this.mediaProjection, "RTCScreenCapture", this.width, this.height, 400, 11, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), null, null);
            }
            if (this.virtualDisplay == null && (capturerObserver = this.capturerObserver) != null) {
                capturerObserver.onCapturerError("create virtual display failed.");
            }
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCaptureAndroidManager", "createVirtualDisplay", "java/lang/SecurityException", ProfileManager.VERSION);
            this.virtualDisplay = null;
            CapturerObserver capturerObserver2 = this.capturerObserver;
            if (capturerObserver2 != null) {
                capturerObserver2.onCapturerError("create virtual display failed.");
            }
        }
    }

    private DeviceOrientation getDeviceOrientation(int i) {
        if (i != 0) {
            if (i != 90) {
                if (i != 180) {
                    if (i != 270) {
                        return DeviceOrientation.LANDSCAPE;
                    }
                }
            }
            return DeviceOrientation.LANDSCAPE;
        }
        return DeviceOrientation.PORTRAIT;
    }

    public int addFrame(VideoFrame videoFrame) {
        int i = this.mFrameIndex;
        this.mVideoFrames.put(Integer.valueOf(i), videoFrame);
        this.mFrameIndex++;
        return i;
    }

    @Override // com.ss.bytertc.base.media.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (!this.mPicoNotCheckOrientation && maybeDoRotation()) {
            createVirtualDisplay();
        } else {
            this.numCapturedFrames++;
            this.capturerObserver.onFrameCaptured(videoFrame);
        }
    }

    public VideoFrame removeFrame(int i) {
        if (this.mVideoFrames.containsKey(Integer.valueOf(i))) {
            return this.mVideoFrames.remove(Integer.valueOf(i));
        }
        return null;
    }

    public synchronized void dispose(int i) {
        CountDownLatch countDownLatchRemove = this.mLocks.remove(Integer.valueOf(i));
        if (countDownLatchRemove != null) {
            countDownLatchRemove.countDown();
        }
        dispose();
    }

    private void rotateCaptureOrientation(DeviceOrientation deviceOrientation) {
        if ((deviceOrientation == DeviceOrientation.LANDSCAPE && this.width < this.height) || (deviceOrientation == DeviceOrientation.PORTRAIT && this.height < this.width)) {
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |rotateCaptureOrientation| before(orientation:%s, width:%d, height:%d)", deviceOrientation.toString(), Integer.valueOf(this.width), Integer.valueOf(this.height)));
            int i = this.width;
            int i2 = this.height;
            this.height = i;
            this.width = i + (i2 - i);
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |rotateCaptureOrientation| after(orientation:%s, width:%d, height:%d)", deviceOrientation.toString(), Integer.valueOf(this.width), Integer.valueOf(this.height)));
        }
    }

    public void addLock(int i, CountDownLatch countDownLatch) {
        this.mLocks.put(Integer.valueOf(i), countDownLatch);
    }

    public void setData(Intent intent, MediaProjection.Callback callback) {
        this.isDisposed = false;
        this.mediaProjectionPermissionResultData = intent;
        this.mediaProjectionCallback = callback;
        this.mPicoNotCheckOrientation = intent.getBooleanExtra("pico_not_check_orientation", false);
        this.mPicoCreateMediaProjection = intent.getBooleanExtra("pico_create_media_projection", false);
        this.mPicoVirtualDisplayName = intent.getStringExtra("pico_virtual_display_name");
        this.mPicoVirtualDisplayDpi = intent.getIntExtra("pico_virtual_display_dpi", 400);
        this.mPicoVirtualDisplayFlag = intent.getIntExtra("pico_virtual_display_flags", 11);
        this.mPicoCapture2DTexture = intent.getBooleanExtra("pico_need_capture_2d_texture", false);
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void startCapture(int i, int i2, int i3) {
        startCapture(i, i2, i3, 4);
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void changeCaptureFormat(int i, int i2, int i3) {
        checkNotDisposed();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mDisplay.getRealMetrics(displayMetrics);
        if (i <= 0) {
            i = displayMetrics.widthPixels;
        }
        if (i2 <= 0) {
            i2 = displayMetrics.heightPixels;
        }
        if (i == this.width && i2 == this.height) {
            RXLogging.w("ScreenCapture", "[ScreenCapture] call |changeCaptureFormat|, width & height are same as previous, ignore the request");
            return;
        }
        this.width = i;
        this.height = i2;
        if (this.virtualDisplay == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new Runnable() { // from class: com.ss.bytertc.base.media.screen.ScreenCaptureAndroidManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ScreenCaptureAndroidManager screenCaptureAndroidManager = ScreenCaptureAndroidManager.this;
                screenCaptureAndroidManager.mCurrentOrientation = null;
                screenCaptureAndroidManager.createVirtualDisplay();
            }
        });
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        checkNotDisposed();
        if (capturerObserver != null) {
            this.capturerObserver = capturerObserver;
            if (surfaceTextureHelper != null) {
                this.surfaceTextureHelper = surfaceTextureHelper;
                this.isSurfaceDispose = false;
                this.mCurrentOrientation = null;
                this.frameRate = 4;
                this.mContext = context;
                this.mediaProjectionManager = (MediaProjectionManager) context.getSystemService("media_projection");
                this.mDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            } else {
                capturerObserver.onCapturerError("surfaceTextureHelper not set.");
                throw new RuntimeException("surfaceTextureHelper not set.");
            }
        } else {
            throw new RuntimeException("capturerObserver not set.");
        }
    }

    public synchronized void initialize(EglBase.Context context, Context context2, CapturerObserver capturerObserver) {
        checkNotDisposed();
        if (capturerObserver != null) {
            this.capturerObserver = capturerObserver;
            SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("RXLocalCapturer", context, false, this.mPicoCapture2DTexture);
            this.surfaceTextureHelper = surfaceTextureHelperCreate;
            this.isSurfaceDispose = true;
            this.mCurrentOrientation = null;
            if (surfaceTextureHelperCreate != null) {
                this.frameRate = 4;
                this.mSharedContext = context;
                this.mContext = context2;
                this.mediaProjectionManager = (MediaProjectionManager) context2.getSystemService("media_projection");
                this.mDisplay = ((WindowManager) context2.getSystemService("window")).getDefaultDisplay();
            } else {
                capturerObserver.onCapturerError("surfaceTextureHelper is null.");
                throw new RuntimeException("surfaceTextureHelper is null.");
            }
        } else {
            throw new RuntimeException("capturerObserver not set.");
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void startCapture(int i, int i2, int i3, int i4) {
        checkNotDisposed();
        RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |startCapture|,  width=%d, height=%d", Integer.valueOf(i), Integer.valueOf(i2)));
        if (i <= 0 || i2 <= 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.mDisplay.getRealMetrics(displayMetrics);
            int i5 = displayMetrics.widthPixels;
            this.width = i5;
            this.height = displayMetrics.heightPixels;
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |startCapture| , get screen real size, width=%d, height=%d", Integer.valueOf(i5), Integer.valueOf(displayMetrics.heightPixels)));
        } else {
            this.width = i;
            this.height = i2;
        }
        maybeDoRotation();
        try {
            this.mediaProjection = com_ss_bytertc_base_media_screen_ScreenCaptureAndroidManager_1686403008_android_media_projection_MediaProjectionManager_getMediaProjection(this.mediaProjectionManager, -1, this.mediaProjectionPermissionResultData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCaptureAndroidManager", "stcap", "java/lang/Exception", ProfileManager.VERSION);
            this.mediaProjection = null;
        }
        if (this.mediaProjection == null && this.mPicoCreateMediaProjection) {
            try {
                this.mediaProjection = (MediaProjection) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MediaProjectionManager.class.getMethod("createMediaProjection", new Class[0]), this.mediaProjectionManager, new Object[0]);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.scr1.ScreenCaptureAndroidManager", "stcap", "java/lang/Exception", ProfileManager.VERSION);
                this.mediaProjection = null;
            }
        }
        MediaProjection mediaProjection = this.mediaProjection;
        if (mediaProjection == null) {
            CapturerObserver capturerObserver = this.capturerObserver;
            if (capturerObserver != null) {
                capturerObserver.onCapturerError("no permission to capture the screen video.");
            }
            return;
        }
        mediaProjection.registerCallback(this.mediaProjectionCallback, this.surfaceTextureHelper.getHandler());
        createVirtualDisplay();
        this.capturerObserver.onCapturerStarted(true);
        SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
        if (i4 <= 0) {
            i4 = 4;
        }
        surfaceTextureHelper.setMinFps(i4);
        this.surfaceTextureHelper.startListening(this);
    }

    public synchronized void startCapture(int i, int i2, int i3, int i4, MediaProjection mediaProjection) {
        checkNotDisposed();
        RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |startCapture|,  width=%d, height=%d", Integer.valueOf(i), Integer.valueOf(i2)));
        if (i <= 0 || i2 <= 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.mDisplay.getRealMetrics(displayMetrics);
            int i5 = displayMetrics.widthPixels;
            this.width = i5;
            this.height = displayMetrics.heightPixels;
            RXLogging.w("ScreenCapture", String.format("[ScreenCapture] call |startCapture with MediaProjection| , get screen real size, width=%d, height=%d", Integer.valueOf(i5), Integer.valueOf(displayMetrics.heightPixels)));
        } else {
            this.width = i;
            this.height = i2;
        }
        maybeDoRotation();
        this.mediaProjection = mediaProjection;
        if (mediaProjection == null) {
            CapturerObserver capturerObserver = this.capturerObserver;
            if (capturerObserver != null) {
                capturerObserver.onCapturerError("no permission to capture the screen video.");
            }
            return;
        }
        mediaProjection.registerCallback(this.mediaProjectionCallback, this.surfaceTextureHelper.getHandler());
        createVirtualDisplay();
        this.capturerObserver.onCapturerStarted(true);
        if (i4 <= 0) {
            i4 = 4;
        }
        this.frameRate = i4;
        this.surfaceTextureHelper.setMinFps(i4);
        this.surfaceTextureHelper.startListening(this);
    }
}
