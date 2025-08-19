package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes44.dex */
public final class AnrThreadPriorityABConfig {

    @SerializedName("threadPriorityInfo")
    public Map<String, Integer> ThreadPriorityInfo;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("restore")
    public boolean restore;

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getRestore() {
        return this.restore;
    }

    public final Map<String, Integer> getThreadPriorityInfo() {
        return this.ThreadPriorityInfo;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setRestore(boolean z) {
        this.restore = z;
    }

    public final void setThreadPriorityInfo(Map<String, Integer> map) {
        this.ThreadPriorityInfo = map;
    }
}
