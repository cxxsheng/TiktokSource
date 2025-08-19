package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class ThirdLoginSetting {

    @SerializedName("order")
    public String order;

    @SerializedName("show_num")
    public Integer showNum;

    public String getOrder() throws NullValueException {
        String str = this.order;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getShowNum() throws NullValueException {
        Integer num = this.showNum;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
