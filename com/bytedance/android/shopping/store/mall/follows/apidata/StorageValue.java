package com.bytedance.android.shopping.store.mall.follows.apidata;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StorageValue {

    @SerializedName("expired_time")
    public final Long expiredTime;

    @SerializedName("type")
    public final String type;

    @SerializedName("value")
    public final String value;

    public final StorageValue copy(String str, String str2, Long l) {
        return new StorageValue(str, str2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageValue)) {
            return false;
        }
        StorageValue storageValue = (StorageValue) obj;
        return Intrinsics.areEqual(this.type, storageValue.type) && Intrinsics.areEqual(this.value, storageValue.value) && Intrinsics.areEqual(this.expiredTime, storageValue.expiredTime);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.expiredTime;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StorageValue(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", expiredTime=");
        sb.append(this.expiredTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getExpiredTime() {
        return this.expiredTime;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public StorageValue() {
        this(null, null, null);
    }

    public StorageValue(String str, String str2, Long l) {
        this.type = str;
        this.value = str2;
        this.expiredTime = l;
    }
}
