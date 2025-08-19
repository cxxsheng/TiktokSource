package com.bytedance.android.shopping.anchorv4.components.topbanner;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HalfStrandMeta implements Serializable {

    @SerializedName("live_entry_meta")
    public final LiveEntryMeta liveEntry;

    @SerializedName("sell_point_meta")
    public final SellPointMeta sellPoint;

    public final HalfStrandMeta copy(LiveEntryMeta liveEntryMeta, SellPointMeta sellPointMeta) {
        return new HalfStrandMeta(liveEntryMeta, sellPointMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfStrandMeta)) {
            return false;
        }
        HalfStrandMeta halfStrandMeta = (HalfStrandMeta) obj;
        return Intrinsics.areEqual(this.liveEntry, halfStrandMeta.liveEntry) && Intrinsics.areEqual(this.sellPoint, halfStrandMeta.sellPoint);
    }

    public int hashCode() {
        LiveEntryMeta liveEntryMeta = this.liveEntry;
        int iHashCode = (liveEntryMeta == null ? 0 : liveEntryMeta.hashCode()) * 31;
        SellPointMeta sellPointMeta = this.sellPoint;
        return iHashCode + (sellPointMeta != null ? sellPointMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfStrandMeta(liveEntry=");
        sb.append(this.liveEntry);
        sb.append(", sellPoint=");
        sb.append(this.sellPoint);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveEntryMeta getLiveEntry() {
        return this.liveEntry;
    }

    public final SellPointMeta getSellPoint() {
        return this.sellPoint;
    }

    public HalfStrandMeta() {
        this(null, null);
    }

    public HalfStrandMeta(LiveEntryMeta liveEntryMeta, SellPointMeta sellPointMeta) {
        this.liveEntry = liveEntryMeta;
        this.sellPoint = sellPointMeta;
    }
}
