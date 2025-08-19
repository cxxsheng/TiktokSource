package com.bytedance.ug.sdk.luckydog.api.window;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class CleanCacheSPInfo {

    @SerializedName("key_name")
    public final String keyName;

    @SerializedName("key_type")
    public final String keyType;

    @SerializedName("key_value")
    public final String keyValue;

    @SerializedName("sp_name")
    public final String spName;

    private Object[] getObjects() {
        return new Object[]{this.spName, this.keyName, this.keyType, this.keyValue};
    }

    public final CleanCacheSPInfo copy(String str, String str2, String str3, String str4) {
        return new CleanCacheSPInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CleanCacheSPInfo) {
            return CheckNpe.checkEqual(((CleanCacheSPInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CleanCacheSPInfo:%s,%s,%s,%s", getObjects());
    }

    public final String getKeyName() {
        return this.keyName;
    }

    public final String getKeyType() {
        return this.keyType;
    }

    public final String getKeyValue() {
        return this.keyValue;
    }

    public final String getSpName() {
        return this.spName;
    }

    public CleanCacheSPInfo(String str, String str2, String str3, String str4) {
        this.spName = str;
        this.keyName = str2;
        this.keyType = str3;
        this.keyValue = str4;
    }
}
