package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RefreshConfig implements Serializable {
    public final Long duration;

    @SerializedName("refresh_type")
    public final Integer refreshType;

    public final RefreshConfig copy(Integer num, Long l) {
        return new RefreshConfig(num, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefreshConfig)) {
            return false;
        }
        RefreshConfig refreshConfig = (RefreshConfig) obj;
        return Intrinsics.areEqual(this.refreshType, refreshConfig.refreshType) && Intrinsics.areEqual(this.duration, refreshConfig.duration);
    }

    public int hashCode() {
        Integer num = this.refreshType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.duration;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshConfig(refreshType=");
        sb.append(this.refreshType);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getRefreshType() {
        return this.refreshType;
    }

    public RefreshConfig() {
        this(0, 0L);
    }

    public RefreshConfig(Integer num, Long l) {
        this.refreshType = num;
        this.duration = l;
    }
}
