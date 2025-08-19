package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PoiShowInfo implements Serializable {
    public final long date;
    public final String poiId;

    public final PoiShowInfo copy(String str, long j) {
        return new PoiShowInfo(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiShowInfo)) {
            return false;
        }
        PoiShowInfo poiShowInfo = (PoiShowInfo) obj;
        return Intrinsics.areEqual(this.poiId, poiShowInfo.poiId) && this.date == poiShowInfo.date;
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.date;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiShowInfo(poiId=");
        sb.append(this.poiId);
        sb.append(", date=");
        sb.append(this.date);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDate() {
        return this.date;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public PoiShowInfo() {
        this("", 0L);
    }

    public PoiShowInfo(String str, long j) {
        this.poiId = str;
        this.date = j;
    }
}
