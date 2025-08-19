package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class LogPbBean {

    @SerializedName("impr_id")
    public String imprId;

    public String getImprId() throws NullValueException {
        String str = this.imprId;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
