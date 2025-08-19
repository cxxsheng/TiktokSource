package com.ss.byteaudiokit.type;

import com.ss.byteaudiokit.type.device.BAudioKitAudioRouteType;

/* loaded from: classes13.dex */
public class BAudioKitAudioDiagnosisInfo {
    public BAudioKitAppState app_state;
    public String capture_device_name;
    public String playback_device_name;
    public BAudioKitAudioRouteType route;

    public static BAudioKitAudioDiagnosisInfo create() {
        return new BAudioKitAudioDiagnosisInfo();
    }

    private void setCaptureDeviceName(String str) {
        this.capture_device_name = str;
    }

    private void setPlaybackDeviceName(String str) {
        this.playback_device_name = str;
    }

    private void setAppState(int i) {
        this.app_state = BAudioKitAppState.fromId(i);
    }

    private void setAudioRouteType(int i) {
        this.route = BAudioKitAudioRouteType.fromId(i);
    }
}
