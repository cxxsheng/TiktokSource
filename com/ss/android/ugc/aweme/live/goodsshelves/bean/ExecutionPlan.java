package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class ExecutionPlan implements Serializable {

    @SerializedName("activityId")
    public long activityId;

    @SerializedName("awemeActivityId")
    public long awemeActivityId;

    @SerializedName("goodId")
    public long goodId;

    @SerializedName("tagUrl")
    public String tagUrl;

    public final long getActivityId() {
        return this.activityId;
    }

    public final long getAwemeActivityId() {
        return this.awemeActivityId;
    }

    public final long getGoodId() {
        return this.goodId;
    }

    public final String getTagUrl() {
        return this.tagUrl;
    }

    public final void setActivityId(long j) {
        this.activityId = j;
    }

    public final void setAwemeActivityId(long j) {
        this.awemeActivityId = j;
    }

    public final void setGoodId(long j) {
        this.goodId = j;
    }

    public final void setTagUrl(String str) {
        this.tagUrl = str;
    }
}
