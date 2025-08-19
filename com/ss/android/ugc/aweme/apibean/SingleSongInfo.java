package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class SingleSongInfo {

    @SerializedName("count_collected")
    public Integer collectedCount;

    @SerializedName("count_comment")
    public Integer commentCount;

    @SerializedName("count_shared")
    public Integer sharedCount;

    public final Integer getCollectedCount() {
        return this.collectedCount;
    }

    public final Integer getCommentCount() {
        return this.commentCount;
    }

    public final Integer getSharedCount() {
        return this.sharedCount;
    }

    public final void setCollectedCount(Integer num) {
        this.collectedCount = num;
    }

    public final void setCommentCount(Integer num) {
        this.commentCount = num;
    }

    public final void setSharedCount(Integer num) {
        this.sharedCount = num;
    }
}
