package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public class FEConfig {

    @SerializedName("fallback_url")
    public String fallbackUrl;

    @SerializedName("schema")
    public String schema;

    public String getFallbackUrl() throws NullValueException {
        String str = this.fallbackUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSchema() throws NullValueException {
        String str = this.schema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
