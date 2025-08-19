package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class CameraWatchDogConfig {

    @SerializedName("delay_seconds")
    public int delaySeconds = 8;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_dump_stacktrace")
    public final boolean enableDumpStacktrace;

    public final int getDelaySeconds() {
        return this.delaySeconds;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableDumpStacktrace() {
        return this.enableDumpStacktrace;
    }

    public final void setDelaySeconds(int i) {
        this.delaySeconds = i;
    }
}
