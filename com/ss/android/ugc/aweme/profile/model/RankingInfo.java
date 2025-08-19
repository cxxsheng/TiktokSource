package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RankingInfo {
    public final int maxCount;
    public final int rank;
    public final float scale;
    public final String tagName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankingInfo)) {
            return false;
        }
        RankingInfo rankingInfo = (RankingInfo) obj;
        return this.rank == rankingInfo.rank && Intrinsics.areEqual(this.tagName, rankingInfo.tagName) && this.maxCount == rankingInfo.maxCount && Float.compare(this.scale, rankingInfo.scale) == 0;
    }

    public final int hashCode() {
        int i = this.rank * 31;
        String str = this.tagName;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.maxCount) * 31) + Float.floatToIntBits(this.scale);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankingInfo(rank=");
        sb.append(this.rank);
        sb.append(", tagName=");
        sb.append(this.tagName);
        sb.append(", maxCount=");
        sb.append(this.maxCount);
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.maxCount;
    }

    public final int LIZIZ() {
        return this.rank;
    }

    public final float LIZJ() {
        return this.scale;
    }

    public final String LIZLLL() {
        return this.tagName;
    }

    public RankingInfo(int i, int i2, float f, String str) {
        this.rank = i;
        this.tagName = str;
        this.maxCount = i2;
        this.scale = f;
    }
}
