package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentReplyEarlyRequestConfig implements Serializable {

    @SerializedName("enable")
    public Integer enable = 0;

    @SerializedName("max_index")
    public Integer maxIndex = 0;

    @SerializedName("min_total_count")
    public Integer totalCount = 0;

    public final Integer getEnable() {
        return this.enable;
    }

    public final Integer getMaxIndex() {
        return this.maxIndex;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    public final void setEnable(Integer num) {
        this.enable = num;
    }

    public final void setMaxIndex(Integer num) {
        this.maxIndex = num;
    }

    public final void setTotalCount(Integer num) {
        this.totalCount = num;
    }
}
