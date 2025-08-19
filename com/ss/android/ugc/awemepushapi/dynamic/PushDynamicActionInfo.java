package com.ss.android.ugc.awemepushapi.dynamic;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class PushDynamicActionInfo implements Serializable {

    @SerializedName("name")
    public String name = "";

    @SerializedName("key")
    public String key = "";

    @SerializedName("value")
    public String value = "";

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }
}
