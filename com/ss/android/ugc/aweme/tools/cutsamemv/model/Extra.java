package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Extra implements Serializable {

    @SerializedName("fatal_item_ids")
    public final List<Object> itemIds;

    @SerializedName("logid")
    public final String logId;

    @SerializedName("now")
    public final Long now;

    public final Extra copy(List<? extends Object> list, String str, Long l) {
        return new Extra(list, str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Extra)) {
            return false;
        }
        Extra extra = (Extra) obj;
        return Intrinsics.areEqual(this.itemIds, extra.itemIds) && Intrinsics.areEqual(this.logId, extra.logId) && Intrinsics.areEqual(this.now, extra.now);
    }

    public int hashCode() {
        List<Object> list = this.itemIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.logId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.now;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(itemIds=");
        sb.append(this.itemIds);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(", now=");
        sb.append(this.now);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getItemIds() {
        return this.itemIds;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final Long getNow() {
        return this.now;
    }

    public Extra() {
        this(null, null, null);
    }

    public Extra(List<? extends Object> list, String str, Long l) {
        this.itemIds = list;
        this.logId = str;
        this.now = l;
    }
}
