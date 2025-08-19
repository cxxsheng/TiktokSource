package com.ss.android.ugc.aweme.commercialize.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class ChangeColorConfig implements Serializable {

    @SerializedName("time_y")
    public final Integer animDuration;

    @SerializedName("is_dark")
    public final Boolean isDark;

    @SerializedName("time_x")
    public final Integer shotTimeInterval;

    public final Integer getAnimDuration() {
        return this.animDuration;
    }

    public final Integer getShotTimeInterval() {
        return this.shotTimeInterval;
    }

    public final Boolean isDark() {
        return this.isDark;
    }
}
