package com.ss.bytertc.audio.device.hwearback;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.bytertc.audio.device.router.device.VivoKTVHelper;
import com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes30.dex */
public class VivoEarback implements IHardWareEarback {
    public static final String TAG = VivoEarback.class.getName();
    public boolean isKtvDeviceOpened;
    public SlientPlayer slientPlayer;
    public VivoKTVHelper vivoKtvHelper;
    public WebRtcAudioEarBack webRtcAudioEarBack;

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int getLatency() {
        return -1;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public void notifyEarbackRecordStateChanged(boolean z) {
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setEqualizer(int i) {
        return -1;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public boolean isSupport() {
        VivoKTVHelper vivoKTVHelper = this.vivoKtvHelper;
        if (vivoKTVHelper != null) {
            return vivoKTVHelper.isDeviceSupportKaraoke();
        }
        return false;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int close() {
        if (this.vivoKtvHelper != null && this.slientPlayer != null) {
            printLog("close");
            this.slientPlayer.stop();
            this.vivoKtvHelper.setPlayFeedbackParam(0);
            this.vivoKtvHelper.setCustomMode(0);
            return 0;
        }
        return -1;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int release() {
        printLog(BuildConfig.BUILD_TYPE);
        if (this.vivoKtvHelper != null) {
            close();
            this.vivoKtvHelper.closeKTVDevice();
            this.isKtvDeviceOpened = false;
        }
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int init() {
        this.vivoKtvHelper = new VivoKTVHelper(ContextUtils.getApplicationContext());
        SlientPlayer slientPlayer = new SlientPlayer();
        this.slientPlayer = slientPlayer;
        slientPlayer.setRequireDeepBuffer(false);
        boolean zIsSupport = isSupport();
        WebRtcAudioEarBack webRtcAudioEarBack = this.webRtcAudioEarBack;
        if (webRtcAudioEarBack != null) {
            webRtcAudioEarBack.onHardwareEarbackSupported(zIsSupport);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inited, isSupportHardwareEarback=");
        sb.append(zIsSupport);
        printLog(StringBuilderCache.release(sb));
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int open() {
        VivoKTVHelper vivoKTVHelper = this.vivoKtvHelper;
        if (vivoKTVHelper != null && this.slientPlayer != null) {
            if (!this.isKtvDeviceOpened && vivoKTVHelper.isDeviceSupportKaraoke()) {
                this.vivoKtvHelper.openKTVDevice();
                this.isKtvDeviceOpened = true;
            }
            printLog("open");
            this.slientPlayer.play();
            this.vivoKtvHelper.setPlayFeedbackParam(1);
            return 0;
        }
        return -1;
    }

    public VivoEarback(WebRtcAudioEarBack webRtcAudioEarBack) {
        this.webRtcAudioEarBack = webRtcAudioEarBack;
    }

    private void printLog(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str);
        RXLogging.i(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setVolume(int i) {
        if (this.vivoKtvHelper != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume volume=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            this.vivoKtvHelper.setMicVolParam((int) ((i * 15.0d) / 100.0d));
            return 0;
        }
        return -1;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setEffect(int i) {
        if (this.vivoKtvHelper != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEffect value=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            if (i >= 0 && i <= this.vivoKtvHelper.getEffectSize()) {
                this.vivoKtvHelper.setCustomMode(i);
                return 0;
            }
            RXLogging.w(TAG, String.format("ByteAudioEarBackEffect vivo valid is [%d,%d], value is %d, ignore it", 0, Integer.valueOf(this.vivoKtvHelper.getEffectSize()), Integer.valueOf(i)));
        }
        return -1;
    }
}
