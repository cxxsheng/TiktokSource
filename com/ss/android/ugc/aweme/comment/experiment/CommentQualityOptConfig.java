package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class CommentQualityOptConfig implements Serializable {

    @SerializedName("async_view_inflate")
    public Integer asyncInflate = 0;

    @SerializedName("list_quality_opt")
    public Integer qualityOpt = 0;

    @SerializedName("click_animate")
    public Integer clickAnimate = 0;

    public final Integer getAsyncInflate() {
        return this.asyncInflate;
    }

    public final Integer getClickAnimate() {
        return this.clickAnimate;
    }

    public final Integer getQualityOpt() {
        return this.qualityOpt;
    }

    public final void setAsyncInflate(Integer num) {
        this.asyncInflate = num;
    }

    public final void setClickAnimate(Integer num) {
        this.clickAnimate = num;
    }

    public final void setQualityOpt(Integer num) {
        this.qualityOpt = num;
    }
}
