package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class CardSkipConfig {
    public boolean skipCtr;
    public long skipThreshold;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.skipCtr), Long.valueOf(this.skipThreshold)};
    }

    public final CardSkipConfig copy(boolean z, long j) {
        return new CardSkipConfig(z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CardSkipConfig) {
            return CheckNpe.checkEqual(((CardSkipConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CardSkipConfig:%s,%s", getObjects());
    }

    public final boolean getSkipCtr() {
        return this.skipCtr;
    }

    public final long getSkipThreshold() {
        return this.skipThreshold;
    }

    public CardSkipConfig() {
        this(true, 2000L);
    }

    public final void setSkipCtr(boolean z) {
        this.skipCtr = z;
    }

    public final void setSkipThreshold(long j) {
        this.skipThreshold = j;
    }

    public CardSkipConfig(boolean z, long j) {
        this.skipCtr = z;
        this.skipThreshold = j;
    }
}
