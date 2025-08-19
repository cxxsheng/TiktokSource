package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class AudioDiagnosisInfo {
    public AppState app_state;
    public String capture_device_name;
    public String playback_device_name;
    public AudioRouteType route;

    public static AudioDiagnosisInfo create() {
        return new AudioDiagnosisInfo();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioDiagnosisInfo{route=");
        sb.append(this.route);
        sb.append(", capture_device_name='");
        sb.append(this.capture_device_name);
        sb.append('\'');
        sb.append(", playback_device_name='");
        sb.append(this.playback_device_name);
        sb.append('\'');
        sb.append(", app_state=");
        sb.append(this.app_state);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    private void setCaptureDeviceName(String str) {
        this.capture_device_name = str;
    }

    private void setPlaybackDeviceName(String str) {
        this.playback_device_name = str;
    }

    private void setAppState(int i) {
        this.app_state = AppState.fromId(i);
    }

    private void setAudioRouteType(int i) {
        this.route = AudioRouteType.fromId(i);
    }
}
