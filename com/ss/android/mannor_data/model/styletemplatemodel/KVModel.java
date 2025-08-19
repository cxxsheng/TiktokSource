package com.ss.android.mannor_data.model.styletemplatemodel;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class KVModel implements Serializable {

    @SerializedName("key")
    public String key;

    @SerializedName("value")
    public String value;

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }
}
