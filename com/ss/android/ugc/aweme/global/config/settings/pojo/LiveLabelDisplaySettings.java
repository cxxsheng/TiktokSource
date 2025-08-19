package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class LiveLabelDisplaySettings {

    @SerializedName("display_duration")
    public Long displayDuration;

    @SerializedName("display_intervals")
    public Long displayIntervals;

    @SerializedName("most_display_times")
    public Integer mostDisplayTimes;

    public Long getDisplayDuration() throws NullValueException {
        Long l = this.displayDuration;
        if (l != null) {
            return l;
        }
        throw new NullValueException();
    }

    public Long getDisplayIntervals() throws NullValueException {
        Long l = this.displayIntervals;
        if (l != null) {
            return l;
        }
        throw new NullValueException();
    }

    public Integer getMostDisplayTimes() throws NullValueException {
        Integer num = this.mostDisplayTimes;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
