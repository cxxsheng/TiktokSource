package com.ss.android.portrait.api.config;

import X.C19908812oF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class UploadPortraitConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("portraits")
    public JsonObject portraits;

    @SerializedName("limit_times")
    public int limitTimes = 1;

    @SerializedName("wait_ms")
    public int waitMs = 300000;

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getLimitTimes() {
        return this.limitTimes;
    }

    public final JsonObject getPortraits() {
        return this.portraits;
    }

    public final int getWaitMs() {
        return this.waitMs;
    }

    public String toString() {
        if (C19908812oF.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", limitTimes=");
            sb.append(this.limitTimes);
            sb.append(", waitMs=");
            sb.append(this.waitMs);
            sb.append(", portraits=");
            sb.append(this.portraits);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return super.toString();
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setLimitTimes(int i) {
        this.limitTimes = i;
    }

    public final void setPortraits(JsonObject jsonObject) {
        this.portraits = jsonObject;
    }

    public final void setWaitMs(int i) {
        this.waitMs = i;
    }
}
