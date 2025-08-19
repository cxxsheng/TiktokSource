package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class KeyModel implements Serializable {

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("key")
    public String key;

    @SerializedName("type")
    public Integer type;

    @SerializedName("value")
    public String value;

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getKey() {
        return this.key;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Map<String, String> map = this.ext;
        int iIntValue = 0;
        if (map != null) {
            iHashCode = map.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.key;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.value;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Integer num = this.type;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return i3 + iIntValue;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(KeyModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.plog.KeyModel");
        KeyModel keyModel = (KeyModel) obj;
        if (Intrinsics.areEqual(this.type, keyModel.type) && Intrinsics.areEqual(this.key, keyModel.key) && Intrinsics.areEqual(this.value, keyModel.value) && Intrinsics.areEqual(this.ext, keyModel.ext)) {
            return true;
        }
        return false;
    }
}
