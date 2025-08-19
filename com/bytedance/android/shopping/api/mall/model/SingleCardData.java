package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SingleCardData {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("lynx_data")
    public final String lynxData;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    public final SingleCardData copy(String str, String str2, String str3) {
        return new SingleCardData(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleCardData)) {
            return false;
        }
        SingleCardData singleCardData = (SingleCardData) obj;
        return Intrinsics.areEqual(this.lynxData, singleCardData.lynxData) && Intrinsics.areEqual(this.lynxSchema, singleCardData.lynxSchema) && Intrinsics.areEqual(this.extra, singleCardData.extra);
    }

    public int hashCode() {
        String str = this.lynxData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lynxSchema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extra;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleCardData(lynxData=");
        sb.append(this.lynxData);
        sb.append(", lynxSchema=");
        sb.append(this.lynxSchema);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getLynxData() {
        return this.lynxData;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public SingleCardData() {
        this(null, null, null);
    }

    public SingleCardData(String str, String str2, String str3) {
        this.lynxData = str;
        this.lynxSchema = str2;
        this.extra = str3;
    }
}
