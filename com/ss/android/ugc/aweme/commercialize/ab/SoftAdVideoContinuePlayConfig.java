package com.ss.android.ugc.aweme.commercialize.ab;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class SoftAdVideoContinuePlayConfig implements Serializable {

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName("continue_play_min_duration")
    public final Integer minVideoDuration;

    @SerializedName("continue_play_min_progress")
    public final Integer minVideoPlayProgress;

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Integer getMinVideoDuration() {
        return this.minVideoDuration;
    }

    public final Integer getMinVideoPlayProgress() {
        return this.minVideoPlayProgress;
    }
}
