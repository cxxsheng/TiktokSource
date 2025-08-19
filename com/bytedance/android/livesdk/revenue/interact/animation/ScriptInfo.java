package com.bytedance.android.livesdk.revenue.interact.animation;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class ScriptInfo {

    @SerializedName("duration")
    public long duration;

    @SerializedName("name")
    public String name;

    @SerializedName("script")
    public String script;

    public final long getDuration() {
        return this.duration;
    }

    public final String getName() {
        return this.name;
    }

    public final String getScript() {
        return this.script;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setScript(String str) {
        this.script = str;
    }
}
