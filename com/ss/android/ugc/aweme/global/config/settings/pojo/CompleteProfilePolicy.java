package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class CompleteProfilePolicy {

    @SerializedName("interval")
    public Integer interval;

    @SerializedName("times")
    public Integer times;

    public Integer getInterval() throws NullValueException {
        Integer num = this.interval;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getTimes() throws NullValueException {
        Integer num = this.times;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
