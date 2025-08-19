package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PendantData {

    @SerializedName("id")
    public final String id;

    @SerializedName("priority")
    public final Integer priority;

    @SerializedName("lynx_schema")
    public final String schema;

    public final PendantData copy(String str, Integer num, String str2) {
        return new PendantData(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendantData)) {
            return false;
        }
        PendantData pendantData = (PendantData) obj;
        return Intrinsics.areEqual(this.id, pendantData.id) && Intrinsics.areEqual(this.priority, pendantData.priority) && Intrinsics.areEqual(this.schema, pendantData.schema);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.priority;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.schema;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantData(id=");
        sb.append(this.id);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getSchema() {
        return this.schema;
    }

    public PendantData() {
        this(null, null, null);
    }

    public PendantData(String str, Integer num, String str2) {
        this.id = str;
        this.priority = num;
        this.schema = str2;
    }
}
