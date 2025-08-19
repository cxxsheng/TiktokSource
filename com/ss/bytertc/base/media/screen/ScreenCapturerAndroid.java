package com.ss.bytertc.base.media.screen;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.VideoFrame;
import com.ss.bytertc.base.media.CapturerObserver;
import com.ss.bytertc.base.media.SurfaceTextureHelper;
import com.ss.bytertc.base.media.VideoCapturer;
import com.ss.bytertc.base.media.VideoSink;
import com.ss.bytertc.base.media.camera.CameraSession;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes30.dex */
public class ScreenCapturerAndroid implements VideoCapturer, VideoSink {
    public CapturerObserver capturerObserver;
    public Context mContext;
    public CountDownLatch mCountDownLatch;
    public boolean needStartService;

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

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public void disableDoOrientation() {
        ScreenCaptureAndroidManager.INSTANCE().disableDoOrientation();
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public int getDeviceOrientation() {
        return CameraSession.CC.getDeviceUIOrientation(ContextUtils.getApplicationContext());
    }

    public MediaProjection getMediaProjection() {
        return ScreenCaptureAndroidManager.INSTANCE().getMediaProjection();
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void dispose() {
        if (this.needStartService && Build.VERSION.SDK_INT > 28) {
            Intent intent = new Intent();
            intent.putExtra("hc", this.mCountDownLatch.hashCode());
            try {
                if (RXScreenCaptureService.serviceStarted.get()) {
                    Context context = this.mContext;
                    context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 5, intent));
                }
            } catch (ForegroundServiceStartNotAllowedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "dispose", "android/app/ForegroundServiceStartNotAllowedException", ProfileManager.VERSION);
                CapturerObserver capturerObserver = this.capturerObserver;
                if (capturerObserver != null) {
                    capturerObserver.onCapturerError("Start foreground service failed.");
                }
            }
            try {
                this.mCountDownLatch.await(1500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "dispose", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        } else {
            ScreenCaptureAndroidManager.INSTANCE().dispose();
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void stopCapture() {
        if (this.needStartService && Build.VERSION.SDK_INT > 28) {
            try {
                if (RXScreenCaptureService.serviceStarted.get()) {
                    Context context = this.mContext;
                    context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 2, null));
                }
            } catch (ForegroundServiceStartNotAllowedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "stocap", "android/app/ForegroundServiceStartNotAllowedException", ProfileManager.VERSION);
                CapturerObserver capturerObserver = this.capturerObserver;
                if (capturerObserver != null) {
                    capturerObserver.onCapturerError("Start foreground service failed.");
                }
            }
        } else {
            ScreenCaptureAndroidManager.INSTANCE().stopCapture();
        }
    }

    @Override // com.ss.bytertc.base.media.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (this.needStartService && Build.VERSION.SDK_INT > 28) {
            int iAddFrame = ScreenCaptureAndroidManager.INSTANCE().addFrame(videoFrame);
            Intent intent = new Intent();
            intent.putExtra("i", iAddFrame);
            try {
                if (RXScreenCaptureService.serviceStarted.get()) {
                    Context context = this.mContext;
                    context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 4, intent));
                    return;
                }
                return;
            } catch (ForegroundServiceStartNotAllowedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "onFrame", "android/app/ForegroundServiceStartNotAllowedException", ProfileManager.VERSION);
                CapturerObserver capturerObserver = this.capturerObserver;
                if (capturerObserver != null) {
                    capturerObserver.onCapturerError("Start foreground service failed.");
                    return;
                }
                return;
            }
        }
        ScreenCaptureAndroidManager.INSTANCE().onFrame(videoFrame);
    }

    public ScreenCapturerAndroid(Intent intent, MediaProjection.Callback callback) {
        this(intent, callback, true);
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void startCapture(int i, int i2, int i3) {
        startCapture(i, i2, i3, 4);
    }

    public synchronized void initialize(EglBase.Context context, Context context2, CapturerObserver capturerObserver) {
        this.mContext = context2;
        this.capturerObserver = capturerObserver;
        ScreenCaptureAndroidManager.INSTANCE().initialize(context, context2, capturerObserver);
    }

    public ScreenCapturerAndroid(Intent intent, MediaProjection.Callback callback, boolean z) {
        this.mCountDownLatch = new CountDownLatch(1);
        this.needStartService = true;
        this.capturerObserver = null;
        ScreenCaptureAndroidManager.INSTANCE().addLock(this.mCountDownLatch.hashCode(), this.mCountDownLatch);
        ScreenCaptureAndroidManager.INSTANCE().setData(intent, callback);
        this.needStartService = z;
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        this.mContext = context;
        this.capturerObserver = capturerObserver;
        ScreenCaptureAndroidManager.INSTANCE().initialize(surfaceTextureHelper, context, capturerObserver);
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void changeCaptureFormat(int i, int i2, int i3) {
        if (this.needStartService && Build.VERSION.SDK_INT > 28) {
            Intent intent = new Intent();
            intent.putExtra("w", i);
            intent.putExtra("h", i2);
            intent.putExtra("if", i3);
            try {
                if (RXScreenCaptureService.serviceStarted.get()) {
                    Context context = this.mContext;
                    context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 3, intent));
                }
            } catch (ForegroundServiceStartNotAllowedException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "changeCaptureFormat", "android/app/ForegroundServiceStartNotAllowedException", ProfileManager.VERSION);
                CapturerObserver capturerObserver = this.capturerObserver;
                if (capturerObserver != null) {
                    capturerObserver.onCapturerError("Start foreground service failed.");
                }
            }
        } else {
            ScreenCaptureAndroidManager.INSTANCE().changeCaptureFormat(i, i2, i3);
        }
    }

    @Override // com.ss.bytertc.base.media.VideoCapturer
    public synchronized void startCapture(int i, int i2, int i3, int i4) {
        if (this.needStartService && Build.VERSION.SDK_INT > 28) {
            Intent intent = new Intent();
            intent.putExtra("w", i);
            intent.putExtra("h", i2);
            intent.putExtra("if", i3);
            if (i4 <= 0) {
                i4 = 4;
            }
            intent.putExtra("minfr", i4);
            int i5 = 3;
            while (true) {
                try {
                    if (!RXScreenCaptureService.serviceStarted.get()) {
                        int i6 = i5 - 1;
                        if (i5 > 0) {
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "stcap", "java/lang/InterruptedException", ProfileManager.VERSION);
                                RXLogging.w("ScreenCaptureAndroid", "[ScreenCapture] sleep exception");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            i5 = i6;
                        } else {
                            i5 = i6;
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (ForegroundServiceStartNotAllowedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.byt.ba.med.scr1.ScreenCapturerAndroid", "stcap", "android/app/ForegroundServiceStartNotAllowedException", ProfileManager.VERSION);
                    CapturerObserver capturerObserver = this.capturerObserver;
                    if (capturerObserver != null) {
                        capturerObserver.onCapturerError("Start foreground service failed.");
                    }
                }
            }
            if (i5 > 0) {
                RXLogging.w("ScreenCaptureAndroid", String.format("[ScreenCapture]  call RXScreenCaptureService.COMMAND_START success, wait times:%d ms", Integer.valueOf((3 - i5) * 50)));
                Context context = this.mContext;
                context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 1, intent));
            } else {
                RXLogging.w("ScreenCaptureAndroid", String.format("[ScreenCapture] wait start service timeout", new Object[0]));
            }
        } else {
            ScreenCaptureAndroidManager.INSTANCE().startCapture(i, i2, i3, i4);
        }
    }
}
