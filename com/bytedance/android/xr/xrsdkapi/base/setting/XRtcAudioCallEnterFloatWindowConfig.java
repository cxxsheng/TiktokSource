package com.bytedance.android.xr.xrsdkapi.base.setting;

import X.C961440b19;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class XRtcAudioCallEnterFloatWindowConfig {
    public static final C961440b19 Companion = new Object() { // from class: X.0b19
    };

    @SerializedName("xrtc_audio_call_enter_float_window")
    public int audioCallEnterFloatWindow;

    @SerializedName("xrtc_float_window_style")
    public int floatWindowStyle;

    public final int getAudioCallEnterFloatWindow() {
        return this.audioCallEnterFloatWindow;
    }

    public final int getFloatWindowStyle() {
        return this.floatWindowStyle;
    }

    public final boolean audioCallEnterFloatWindow() {
        if (this.audioCallEnterFloatWindow == 1) {
            return true;
        }
        return false;
    }

    public final boolean floatWindowEnableAvatar() {
        if ((this.floatWindowStyle & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean floatWindowEnableVideoPreview() {
        if ((this.floatWindowStyle & 2) != 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRtcAudioCallEnterFloatWindowConfig{audioCallEnterFloatWindow=");
        sb.append(this.audioCallEnterFloatWindow);
        sb.append(", floatWindowStyle=");
        sb.append(this.floatWindowStyle);
        return StringBuilderCache.release(sb);
    }

    public final void setAudioCallEnterFloatWindow(int i) {
        this.audioCallEnterFloatWindow = i;
    }

    public final void setFloatWindowStyle(int i) {
        this.floatWindowStyle = i;
    }
}
