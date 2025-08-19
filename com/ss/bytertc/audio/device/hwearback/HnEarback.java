package com.ss.bytertc.audio.device.hwearback;

import com.ss.bytertc.audio.device.router.device.HnEarBackDeviceSupport;
import com.ss.bytertc.audio.device.webrtc.WebRtcAudioEarBack;

/* loaded from: classes49.dex */
public class HnEarback implements IHardWareEarback {
    public HnEarBackDeviceSupport hnEarback;

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public void notifyEarbackRecordStateChanged(boolean z) {
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int close() {
        return this.hnEarback.HnEnableEarReturn(false);
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int getLatency() {
        return this.hnEarback.HnGetLatency();
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int init() {
        this.hnEarback.HnInitAudioClient();
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public boolean isSupport() {
        return this.hnEarback.HnIsEarReturnSupport();
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int open() {
        return this.hnEarback.HnEnableEarReturn(true);
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int release() {
        close();
        this.hnEarback.HnDestroy();
        return 0;
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setEffect(int i) {
        return this.hnEarback.HnSetEffectMode(i);
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setEqualizer(int i) {
        return this.hnEarback.HnSetEqualizer(i);
    }

    @Override // com.ss.bytertc.audio.device.hwearback.IHardWareEarback
    public int setVolume(int i) {
        return this.hnEarback.HnSetVocalVolume(i);
    }

    public HnEarback(WebRtcAudioEarBack webRtcAudioEarBack) {
        this.hnEarback = new HnEarBackDeviceSupport(webRtcAudioEarBack);
    }
}
