package com.ss.android.ugc.aweme.comment.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class AnimateOptConfig implements Serializable {

    @SerializedName("enable_smart_color")
    public Integer enableSmartColor = 0;

    @SerializedName("enable_animation_optimize")
    public Integer enableAimOpt = 0;

    public final Integer getEnableAimOpt() {
        return this.enableAimOpt;
    }

    public final Integer getEnableSmartColor() {
        return this.enableSmartColor;
    }

    public final void setEnableAimOpt(Integer num) {
        this.enableAimOpt = num;
    }

    public final void setEnableSmartColor(Integer num) {
        this.enableSmartColor = num;
    }
}
