package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentChunkConfig implements Serializable {

    @SerializedName("enable_comment_chunk")
    public Integer enableChunk = 0;

    @SerializedName("enable_chunk_wait_second_data_for_display")
    public Integer secondDataDisplay = 0;

    public final Integer getEnableChunk() {
        return this.enableChunk;
    }

    public final Integer getSecondDataDisplay() {
        return this.secondDataDisplay;
    }

    public final void setEnableChunk(Integer num) {
        this.enableChunk = num;
    }

    public final void setSecondDataDisplay(Integer num) {
        this.secondDataDisplay = num;
    }
}
