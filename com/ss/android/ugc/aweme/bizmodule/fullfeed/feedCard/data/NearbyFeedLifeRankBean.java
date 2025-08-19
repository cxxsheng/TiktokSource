package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedLifeRankBean {
    public final long date;
    public final String rankCode;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.date), this.rankCode};
    }

    public final NearbyFeedLifeRankBean copy(long j, String rankCode) {
        Intrinsics.checkNotNullParameter(rankCode, "rankCode");
        return new NearbyFeedLifeRankBean(j, rankCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyFeedLifeRankBean) {
            return CheckNpe.checkEqual(((NearbyFeedLifeRankBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyFeedLifeRankBean:%s,%s", getObjects());
    }

    public final long getDate() {
        return this.date;
    }

    public final String getRankCode() {
        return this.rankCode;
    }

    public NearbyFeedLifeRankBean() {
        this(0L, "");
    }

    public NearbyFeedLifeRankBean(long j, String rankCode) {
        Intrinsics.checkNotNullParameter(rankCode, "rankCode");
        this.date = j;
        this.rankCode = rankCode;
    }
}
