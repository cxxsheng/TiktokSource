package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SkylightCard {
    public transient boolean isFirstShow;

    @SerializedName("lynx_data")
    public final String lynxData;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    public final SkylightCard copy(String str, String str2, boolean z) {
        return new SkylightCard(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkylightCard)) {
            return false;
        }
        SkylightCard skylightCard = (SkylightCard) obj;
        return Intrinsics.areEqual(this.lynxData, skylightCard.lynxData) && Intrinsics.areEqual(this.lynxSchema, skylightCard.lynxSchema) && this.isFirstShow == skylightCard.isFirstShow;
    }

    public int hashCode() {
        String str = this.lynxData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lynxSchema;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isFirstShow ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightCard(lynxData=");
        sb.append(this.lynxData);
        sb.append(", lynxSchema=");
        sb.append(this.lynxSchema);
        sb.append(", isFirstShow=");
        sb.append(this.isFirstShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLynxData() {
        return this.lynxData;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final boolean isFirstShow() {
        return this.isFirstShow;
    }

    public SkylightCard() {
        this(null, null, true);
    }

    public final void setFirstShow(boolean z) {
        this.isFirstShow = z;
    }

    public SkylightCard(String str, String str2, boolean z) {
        this.lynxData = str;
        this.lynxSchema = str2;
        this.isFirstShow = z;
    }
}
