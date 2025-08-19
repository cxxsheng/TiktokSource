package com.bytedance.android.xr.xrsdkapi.base.setting;

import X.C959020axF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class XRtcVideoCaptureFpsConfig {
    public static final C959020axF Companion = new Object() { // from class: X.0axF
    };

    @SerializedName("xrtc_video_call_camera_capture_fps")
    public int videoCallCameraCaptureFps = 15;

    public final int getVideoCallCameraCaptureFps() {
        return this.videoCallCameraCaptureFps;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRtcVideoCaptureFpsConfig{videoCallCameraCaptureFps=");
        sb.append(this.videoCallCameraCaptureFps);
        return StringBuilderCache.release(sb);
    }

    public final void setVideoCallCameraCaptureFps(int i) {
        this.videoCallCameraCaptureFps = i;
    }
}
