package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GroupMemberVersionConfig implements Serializable {

    @SerializedName("check_internal")
    public final long checkInternal = 86400000;

    @SerializedName("scene_at_check_count")
    public final int sceneAtCheckCount = 3;

    @SerializedName("consistent_check_silent_time_internal")
    public final long consistentCheckSilentTimeInternal = 15000;

    public final long getCheckInternal() {
        return this.checkInternal;
    }

    public final long getConsistentCheckSilentTimeInternal() {
        return this.consistentCheckSilentTimeInternal;
    }

    public final int getSceneAtCheckCount() {
        return this.sceneAtCheckCount;
    }
}
