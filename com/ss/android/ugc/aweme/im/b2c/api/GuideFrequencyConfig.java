package com.ss.android.ugc.aweme.im.b2c.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GuideFrequencyConfig implements Serializable {

    @SerializedName("interval_hours")
    public final Integer intervalHours;

    @SerializedName("max_shown")
    public final Integer maxShown;

    public final Integer getIntervalHours() {
        return this.intervalHours;
    }

    public final Integer getMaxShown() {
        return this.maxShown;
    }
}
