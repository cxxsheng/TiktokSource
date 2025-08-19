package com.bytedance.android.marketing.sdk.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MarketingStorageValue {

    @SerializedName("type")
    public final String type;

    @SerializedName("value")
    public final String value;

    public final MarketingStorageValue copy(String str, String str2) {
        return new MarketingStorageValue(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketingStorageValue)) {
            return false;
        }
        MarketingStorageValue marketingStorageValue = (MarketingStorageValue) obj;
        return Intrinsics.areEqual(this.type, marketingStorageValue.type) && Intrinsics.areEqual(this.value, marketingStorageValue.value);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingStorageValue(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public MarketingStorageValue() {
        this(null, null);
    }

    public MarketingStorageValue(String str, String str2) {
        this.type = str;
        this.value = str2;
    }
}
