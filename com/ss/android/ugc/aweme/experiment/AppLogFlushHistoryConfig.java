package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AppLogFlushHistoryConfig {
    public final boolean enable;
    public final int requestTimesLimit;
    public final long scanLogMaxTimes;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.requestTimesLimit), Long.valueOf(this.scanLogMaxTimes)};
    }

    public final AppLogFlushHistoryConfig copy(boolean z, int i, long j) {
        return new AppLogFlushHistoryConfig(z, i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppLogFlushHistoryConfig) {
            return CheckNpe.checkEqual(((AppLogFlushHistoryConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AppLogFlushHistoryConfig:%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getRequestTimesLimit() {
        return this.requestTimesLimit;
    }

    public final long getScanLogMaxTimes() {
        return this.scanLogMaxTimes;
    }

    public AppLogFlushHistoryConfig() {
        this(false, 0, 0L);
    }

    public AppLogFlushHistoryConfig(boolean z, int i, long j) {
        this.enable = z;
        this.requestTimesLimit = i;
        this.scanLogMaxTimes = j;
    }
}
