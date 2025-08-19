package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class InterceptAbModel implements Serializable {

    @SerializedName("intercept_type")
    public Integer interceptType = 0;

    @SerializedName("intercept_toast_time")
    public Long interceptToastTime = 0L;

    public final Long getInterceptToastTime() {
        return this.interceptToastTime;
    }

    public final Integer getInterceptType() {
        return this.interceptType;
    }

    public final void setInterceptToastTime(Long l) {
        this.interceptToastTime = l;
    }

    public final void setInterceptType(Integer num) {
        this.interceptType = num;
    }
}
