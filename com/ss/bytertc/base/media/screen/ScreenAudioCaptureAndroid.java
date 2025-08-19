package com.ss.bytertc.base.media.screen;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;

/* loaded from: classes30.dex */
public class ScreenAudioCaptureAndroid implements ScreenAudioCaptureObserver {
    public Context mContext;
    public boolean mIsAudioCaptureWorking;
    public long mNativeCaptureObserver;

    @Override // com.ss.bytertc.base.media.screen.ScreenAudioCaptureObserver
    public void onCapturerStarted() {
        RTCScreenAudioNativeFunctions.nativeOnCapturerStarted(this.mNativeCaptureObserver);
    }

    @Override // com.ss.bytertc.base.media.screen.ScreenAudioCaptureObserver
    public void onCapturerStopped() {
        RTCScreenAudioNativeFunctions.nativeOnCapturerStopped(this.mNativeCaptureObserver);
    }

    public void release() {
        stopCapture();
        try {
            if (this.mContext != null && Build.VERSION.SDK_INT > 28 && RXScreenCaptureService.serviceStarted.get()) {
                Context context = this.mContext;
                context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 8, null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenAudioCaptureAndroid", "rel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void stopCapture() {
        if (this.mIsAudioCaptureWorking) {
            try {
                if (Build.VERSION.SDK_INT > 28 && RXScreenCaptureService.serviceStarted.get()) {
                    Context context = this.mContext;
                    context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 7, null));
                }
                this.mIsAudioCaptureWorking = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenAudioCaptureAndroid", "stocap", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void startCapture() {
        try {
            Context applicationContext = ContextUtils.getApplicationContext();
            this.mContext = applicationContext;
            if (Build.VERSION.SDK_INT > 28 && ContextCompat.checkSelfPermission(applicationContext, "android.permission.RECORD_AUDIO") == 0) {
                ScreenAudioCaptureAndroidManager.INSTANCE().initialize(this.mContext, this);
                if (RXScreenCaptureService.serviceStarted.get()) {
                    Context context = this.mContext;
                    context.startForegroundService(RXScreenCaptureService.getServiceIntent(context, 6, null));
                }
                this.mIsAudioCaptureWorking = true;
                return;
            }
            RTCScreenAudioNativeFunctions.nativeOnCapturerError(this.mNativeCaptureObserver, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.ScreenAudioCaptureAndroid", "stcap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public ScreenAudioCaptureAndroid(long j) {
        this.mNativeCaptureObserver = j;
    }

    @Override // com.ss.bytertc.base.media.screen.ScreenAudioCaptureObserver
    public void onAudioFrameCapture(byte[] bArr, int i, int i2, int i3) {
        RTCScreenAudioNativeFunctions.nativeOnAuidoFrameCaptured(this.mNativeCaptureObserver, bArr, i, i2, i3);
    }
}
