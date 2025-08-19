package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentBigFontSpaceConfig implements Serializable {

    @SerializedName("line_height")
    public Float lineHeight = Float.valueOf(1.3f);

    @SerializedName("sub_comment_space_optimize")
    public Integer spaceOptimize = 0;

    public final Float getLineHeight() {
        return this.lineHeight;
    }

    public final Integer getSpaceOptimize() {
        return this.spaceOptimize;
    }

    public final void setLineHeight(Float f) {
        this.lineHeight = f;
    }

    public final void setSpaceOptimize(Integer num) {
        this.spaceOptimize = num;
    }
}
