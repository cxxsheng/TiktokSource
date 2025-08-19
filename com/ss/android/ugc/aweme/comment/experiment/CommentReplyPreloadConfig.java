package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentReplyPreloadConfig implements Serializable {

    @SerializedName("enable_preload_reply_comment")
    public Integer enablePreload = 0;

    @SerializedName("preload_reply_comment_max_count")
    public Integer maxCount = 0;

    @SerializedName("preload_reply_delay_time")
    public Integer delayTime = 0;

    @SerializedName("preload_min_reply_comment_count")
    public Integer minReplayCount = 0;

    @SerializedName("preload_reply_comment_max_index")
    public Integer frontIndex = 20;

    @SerializedName("enable_preload_for_intelligence")
    public Integer intelligenceScene = 0;

    public final Integer getDelayTime() {
        return this.delayTime;
    }

    public final Integer getEnablePreload() {
        return this.enablePreload;
    }

    public final Integer getFrontIndex() {
        return this.frontIndex;
    }

    public final Integer getIntelligenceScene() {
        return this.intelligenceScene;
    }

    public final Integer getMaxCount() {
        return this.maxCount;
    }

    public final Integer getMinReplayCount() {
        return this.minReplayCount;
    }

    public final void setDelayTime(Integer num) {
        this.delayTime = num;
    }

    public final void setEnablePreload(Integer num) {
        this.enablePreload = num;
    }

    public final void setFrontIndex(Integer num) {
        this.frontIndex = num;
    }

    public final void setIntelligenceScene(Integer num) {
        this.intelligenceScene = num;
    }

    public final void setMaxCount(Integer num) {
        this.maxCount = num;
    }

    public final void setMinReplayCount(Integer num) {
        this.minReplayCount = num;
    }
}
