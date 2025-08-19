package com.ss.bytertc.audio.device.router.device;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient;
import com.hihonor.android.magicx.media.audio.interfaces.HnEarReturnClient;
import com.hihonor.android.magicx.media.audio.interfaces.IAudioServiceCallback;
import com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes49.dex */
public class HnEarBackDeviceSupport implements IAudioServiceCallback {
    public WebRtcAudioEarBack earBack;
    public HnAudioClient mHnAudioClient;
    public HnEarReturnClient mHnEarReturnClient;
    public boolean mIsAudiokitBindSuccess;
    public boolean mIsEarReturnBindSuccess;

    public int HnGetLatency() {
        return -1;
    }

    public void HnDestroy() {
        printLog("HnDestroy");
        HnAudioClient hnAudioClient = this.mHnAudioClient;
        if (hnAudioClient != null) {
            hnAudioClient.destroy();
            this.mHnAudioClient = null;
        }
        HnEarReturnClient hnEarReturnClient = this.mHnEarReturnClient;
        if (hnEarReturnClient != null) {
            hnEarReturnClient.destroy();
            this.mHnEarReturnClient = null;
        }
        this.mIsEarReturnBindSuccess = false;
    }

    public void HnInitAudioClient() {
        if (HnAudioClient.isDeviceSupported(ContextUtils.getApplicationContext())) {
            printLog("HnInitAudioClient");
            HnAudioClient hnAudioClient = new HnAudioClient(ContextUtils.getApplicationContext(), this);
            this.mHnAudioClient = hnAudioClient;
            hnAudioClient.initialize();
            return;
        }
        onDeviceSupported(false);
    }

    public boolean HnIsEarReturnSupport() {
        if (this.mHnEarReturnClient == null || !this.mIsEarReturnBindSuccess) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HnIsEarReturnSupport: ");
        sb.append(false);
        printLog(StringBuilderCache.release(sb));
        return this.mHnEarReturnClient.isServiceSupported();
    }

    public void HnInitHnEarReturnClient() {
        if (this.mHnAudioClient == null) {
            return;
        }
        printLog("HnInitHnEarReturnClient");
        List<Integer> supportedServices = this.mHnAudioClient.getSupportedServices();
        if (supportedServices != null && supportedServices.size() > 0) {
            Iterator<Integer> it = supportedServices.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                HnAudioClient.ServiceType serviceType = HnAudioClient.ServiceType.HNAUDIO_SERVICE_EARRETURN;
                if (iIntValue == serviceType.getServiceType()) {
                    this.mHnEarReturnClient = (HnEarReturnClient) this.mHnAudioClient.createService(serviceType);
                    return;
                }
            }
        }
        printLog("service != HnAudioClient.ServiceType.HNAUDIO_SERVICE_EARRETURN.getServiceType()");
        onDeviceSupported(false);
    }

    public HnEarBackDeviceSupport(WebRtcAudioEarBack webRtcAudioEarBack) {
        this.earBack = webRtcAudioEarBack;
    }

    private void printLog(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HnEarBackDeviceSupport:");
        sb.append(str);
        RXLogging.i("HnEarBackDeviceSupport", StringBuilderCache.release(sb));
    }

    public void onDeviceSupported(boolean z) {
        if (this.earBack != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Hn onDeviceSupported: ");
            sb.append(z);
            printLog(StringBuilderCache.release(sb));
            this.earBack.onHardwareEarbackSupported(z);
        }
    }

    public int HnEnableEarReturn(boolean z) {
        if (this.mHnEarReturnClient != null && this.mIsEarReturnBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HnEnableEarReturn=");
            sb.append(z);
            printLog(StringBuilderCache.release(sb));
            return this.mHnEarReturnClient.enableEarReturn(z);
        }
        return -1;
    }

    public int HnSetEffectMode(int i) {
        if (this.mHnEarReturnClient != null && this.mIsEarReturnBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HnSetEffectMode=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            return this.mHnEarReturnClient.setParameter(HnEarReturnClient.ParameName.CMD_SET_AUDIO_EFFECT_MODE_BASE, i);
        }
        return -1;
    }

    public int HnSetEqualizer(int i) {
        if (this.mHnEarReturnClient != null && this.mIsEarReturnBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HnSetEqualizer=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            return this.mHnEarReturnClient.setParameter(HnEarReturnClient.ParameName.CMD_SET_VOCAL_EQUALIZER_MODE, i);
        }
        return -1;
    }

    public int HnSetVocalVolume(int i) {
        if (this.mHnEarReturnClient != null && this.mIsEarReturnBindSuccess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HnSetVocalVolume=");
            sb.append(i);
            printLog(StringBuilderCache.release(sb));
            return this.mHnEarReturnClient.setParameter(HnEarReturnClient.ParameName.CMD_SET_VOCAL_VOLUME_BASE, i);
        }
        return -1;
    }

    @Override // com.hihonor.android.magicx.media.audio.interfaces.IAudioServiceCallback
    public void onResult(int i) {
        printLog(String.format("onResult result=%d", Integer.valueOf(i)));
        if (i != 0) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 1003) {
                        if (i != 1806) {
                            if (i != 6) {
                                if (i != 7) {
                                    if (i != 1000) {
                                        if (i != 1001) {
                                            return;
                                        }
                                    } else {
                                        this.mIsEarReturnBindSuccess = true;
                                        HnSetVocalVolume(90);
                                        onDeviceSupported(HnIsEarReturnSupport());
                                        return;
                                    }
                                } else {
                                    onDeviceSupported(false);
                                    return;
                                }
                            }
                        } else {
                            onDeviceSupported(false);
                            return;
                        }
                    }
                    this.mIsEarReturnBindSuccess = false;
                    return;
                }
                this.mIsAudiokitBindSuccess = false;
                return;
            }
            this.mIsEarReturnBindSuccess = false;
            this.mIsAudiokitBindSuccess = false;
            onDeviceSupported(false);
            return;
        }
        HnInitHnEarReturnClient();
        this.mIsAudiokitBindSuccess = true;
    }
}
