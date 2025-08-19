package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantWrapper {

    @SerializedName("data")
    public final List<PendantData> data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    public final PendantWrapper copy(List<PendantData> list, String str) {
        return new PendantWrapper(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendantWrapper)) {
            return false;
        }
        PendantWrapper pendantWrapper = (PendantWrapper) obj;
        return Intrinsics.areEqual(this.data, pendantWrapper.data) && Intrinsics.areEqual(this.extra, pendantWrapper.extra);
    }

    public int hashCode() {
        List<PendantData> list = this.data;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.extra;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantWrapper(data=");
        sb.append(this.data);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PendantData> getData() {
        return this.data;
    }

    public final String getExtra() {
        return this.extra;
    }

    public PendantWrapper() {
        this(null, null);
    }

    public PendantWrapper(List<PendantData> list, String str) {
        this.data = list;
        this.extra = str;
    }
}
