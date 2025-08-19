package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class RevenueShare {

    @SerializedName("schema")
    public String schema;

    public String getSchema() throws NullValueException {
        String str = this.schema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
