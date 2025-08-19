package com.bytedance.android.shopping.store.moments.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ItemConfigDTO implements Serializable {

    @SerializedName("lynx_config")
    public String lynxConfig;

    public final String getLynxConfig() {
        return this.lynxConfig;
    }

    public final void setLynxConfig(String str) {
        this.lynxConfig = str;
    }
}
