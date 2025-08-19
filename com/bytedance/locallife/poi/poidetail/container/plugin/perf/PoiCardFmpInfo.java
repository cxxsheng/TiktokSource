package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiCardFmpInfo implements Serializable {
    public transient Boolean a;
    public transient Boolean b;

    @SerializedName("gap")
    public Long gap;

    @SerializedName("position_stable_ts")
    public Long positionStableTs;

    @SerializedName("size_stable_ts")
    public Long sizeStableTs;

    @SerializedName("view_create_ts")
    public final Long viewCreateTs;

    public final PoiCardFmpInfo copy(Long l) {
        return new PoiCardFmpInfo(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiCardFmpInfo) && Intrinsics.areEqual(this.viewCreateTs, ((PoiCardFmpInfo) obj).viewCreateTs);
    }

    public int hashCode() {
        Long l = this.viewCreateTs;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCardFmpInfo(viewCreateTs=");
        sb.append(this.viewCreateTs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getGap() {
        return this.gap;
    }

    public final Boolean getPositionStableStatus() {
        return this.b;
    }

    public final Long getPositionStableTs() {
        return this.positionStableTs;
    }

    public final Boolean getSizeStableStatus() {
        return this.a;
    }

    public final Long getSizeStableTs() {
        return this.sizeStableTs;
    }

    public final Long getViewCreateTs() {
        return this.viewCreateTs;
    }

    public PoiCardFmpInfo() {
        this(null);
    }

    public final void setGap(Long l) {
        this.gap = l;
    }

    public final void setPositionStableStatus(Boolean bool) {
        this.b = bool;
    }

    public final void setPositionStableTs(Long l) {
        this.positionStableTs = l;
    }

    public final void setSizeStableStatus(Boolean bool) {
        this.a = bool;
    }

    public final void setSizeStableTs(Long l) {
        this.sizeStableTs = l;
    }

    public PoiCardFmpInfo(Long l) {
        this.viewCreateTs = l;
    }
}
