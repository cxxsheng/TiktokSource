package com.ss.android.ugc.aweme.feed.struct;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class BubbleAutoRefreshFeedInfo {
    public long expirationTime;
    public final boolean hasExpirationTime;
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Boolean.valueOf(this.hasExpirationTime), Long.valueOf(this.expirationTime)};
    }

    public final BubbleAutoRefreshFeedInfo copy(int i, boolean z, long j) {
        return new BubbleAutoRefreshFeedInfo(i, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BubbleAutoRefreshFeedInfo) {
            return CheckNpe.checkEqual(((BubbleAutoRefreshFeedInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BubbleAutoRefreshFeedInfo:%s,%s,%s", getObjects());
    }

    public final long getExpirationTime() {
        return this.expirationTime;
    }

    public final boolean getHasExpirationTime() {
        return this.hasExpirationTime;
    }

    public final int getType() {
        return this.type;
    }

    public BubbleAutoRefreshFeedInfo() {
        this(-1, false, -1L);
    }

    public final void setExpirationTime(long j) {
        this.expirationTime = j;
    }

    public BubbleAutoRefreshFeedInfo(int i, boolean z, long j) {
        this.type = i;
        this.hasExpirationTime = z;
        this.expirationTime = j;
    }
}
