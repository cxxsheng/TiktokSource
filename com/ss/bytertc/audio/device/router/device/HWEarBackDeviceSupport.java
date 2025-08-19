package com.ss.bytertc.audio.device.router.device;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;
import com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback;
import com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack;

/* loaded from: classes49.dex */
public class HWEarBackDeviceSupport implements IAudioKitCallback {
    public WebRtcAudioEarBack earBack;
    public HwAudioKaraokeFeatureKit mHwAudioKaraokeFeatureKit;
    public HwAudioKit mHwAudioKit;
    public boolean mIsAudiokitBindSuccess;
    public boolean mIsAudiokitKaraokeBindSuccess;
    public String mResultType = "";
    public boolean mSupportLowLatencyEarBack = true;

    private void initKaraokeFeature() {
        HwAudioKit hwAudioKit = this.mHwAudioKit;
        if (hwAudioKit != null) {
            this.mHwAudioKaraokeFeatureKit = (HwAudioKaraokeFeatureKit) hwAudioKit.createFeature(HwAudioKit.FeatureType.HWAUDIO_FEATURE_KARAOKE);
        }
    }

    public void HWEarBack_init() {
        printLog("HWEarBack_init");
        initAudioKit();
    }

    public boolean HWGetKaraokeSupport() {
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = this.mHwAudioKaraokeFeatureKit;
        if (hwAudioKaraokeFeatureKit != null && this.mIsAudiokitKaraokeBindSuccess) {
            return hwAudioKaraokeFeatureKit.isKaraokeFeatureSupport();
        }
        return false;
    }

    public int getLatency() {
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = this.mHwAudioKaraokeFeatureKit;
        if (hwAudioKaraokeFeatureKit != null && this.mIsAudiokitKaraokeBindSuccess) {
            return hwAudioKaraokeFeatureKit.getKaraokeLatency();
        }
        return -1;
    }

    private void initAudioKit() {
        if (this.mIsAudiokitBindSuccess && this.mIsAudiokitKaraokeBindSuccess) {
            onDeviceSupported(HWGetKaraokeSupport());
            return;
        }
        HwAudioKit hwAudioKit = new HwAudioKit(ContextUtils.getApplicationContext(), this);
        this.mHwAudioKit = hwAudioKit;
        hwAudioKit.initialize();
    }

    public void HWDestroy() {
        if (this.mIsAudiokitBindSuccess && this.mHwAudioKit != null) {
            printLog("HWDestroy");
            HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = this.mHwAudioKaraokeFeatureKit;
            if (hwAudioKaraokeFeatureKit != null) {
                hwAudioKaraokeFeatureKit.destroy();
                this.mIsAudiokitKaraokeBindSuccess = false;
            }
            this.mHwAudioKit.destroy();
            this.mIsAudiokitBindSuccess = false;
        }
    }

    public void onDeviceSupported(boolean z) {
        WebRtcAudioEarBack webRtcAudioEarBack = this.earBack;
        if (webRtcAudioEarBack != null) {
            webRtcAudioEarBack.onHardwareEarbackSupported(z);
        }
    }

    public HWEarBackDeviceSupport(WebRtcAudioEarBack webRtcAudioEarBack) {
        this.earBack = webRtcAudioEarBack;
    }

    private void printLog(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HWEarBackDeviceSupport:");
        sb.append(str);
        RXLogging.i("HWEarBackDeviceSupport", StringBuilderCache.release(sb));
    }

    public int HWEnableKaraoke(boolean z) {
        if (this.mHwAudioKaraokeFeatureKit != null && this.mIsAudiokitKaraokeBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HWEnableKaraoke enable=");
            sb.append(z);
            printLog(StringBuilderCache.release(sb));
            return this.mHwAudioKaraokeFeatureKit.enableKaraokeFeature(z);
        }
        return -1;
    }

    public int HWSetEffectMode(int i) {
        if (this.mHwAudioKaraokeFeatureKit != null && this.mIsAudiokitKaraokeBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HWSetEffectMode value=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            return this.mHwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_AUDIO_EFFECT_MODE_BASE, i);
        }
        return -1;
    }

    public int HWSetEqualizerMode(int i) {
        if (this.mHwAudioKaraokeFeatureKit != null && this.mIsAudiokitKaraokeBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HWSetEqualizerMode value=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            return this.mHwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_VOCAL_EQUALIZER_MODE, i);
        }
        return -1;
    }

    public int setVolume(int i) {
        if (this.mHwAudioKaraokeFeatureKit != null && this.mIsAudiokitKaraokeBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume volome=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            return this.mHwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_VOCAL_VOLUME_BASE, i);
        }
        return -1;
    }

    @Override // com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback
    public void onResult(int i) {
        printLog(String.format("onResult result=%d", Integer.valueOf(i)));
        if (i != 0) {
            if (i != 2) {
                if (i != 4 && i != 6) {
                    if (i != 1003) {
                        if (i != 1806) {
                            if (i != 1000) {
                                if (i != 1001) {
                                    return;
                                }
                            } else {
                                this.mIsAudiokitKaraokeBindSuccess = true;
                                setVolume(90);
                                onDeviceSupported(HWGetKaraokeSupport());
                                return;
                            }
                        } else {
                            onDeviceSupported(false);
                            return;
                        }
                    }
                    this.mIsAudiokitKaraokeBindSuccess = false;
                    return;
                }
                this.mIsAudiokitBindSuccess = false;
                return;
            }
            this.mIsAudiokitBindSuccess = false;
            this.mIsAudiokitKaraokeBindSuccess = false;
            onDeviceSupported(false);
            return;
        }
        initKaraokeFeature();
        this.mIsAudiokitBindSuccess = true;
    }
}
