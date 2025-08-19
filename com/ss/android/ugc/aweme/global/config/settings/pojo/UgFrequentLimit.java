package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public class UgFrequentLimit {
    public static int allActivity = 4;
    public static int singleActivity = 2;
    public static int singleActivityCloseOnce = 1;
    public static int singleActivityNoClick = 3;

    @SerializedName("days_no_show")
    public Integer daysNoShow;

    @SerializedName("days_window")
    public Integer daysWindow;

    @SerializedName("frequent_limit_type")
    public Integer limitType;

    @SerializedName("max_close")
    public Integer maxClose;

    public Integer getLimitType() {
        return this.limitType;
    }

    public Integer getDaysNoShow() throws NullValueException {
        Integer num = this.daysNoShow;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getDaysWindow() throws NullValueException {
        Integer num = this.daysWindow;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getMaxClose() throws NullValueException {
        Integer num = this.maxClose;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
