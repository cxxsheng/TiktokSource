package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class AgeGateSettings {

    @SerializedName("initial_date")
    public Integer initialDate;

    public Integer getInitialDate() throws NullValueException {
        Integer num = this.initialDate;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
