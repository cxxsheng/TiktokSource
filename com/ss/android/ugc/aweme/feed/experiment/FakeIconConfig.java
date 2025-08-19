package com.ss.android.ugc.aweme.feed.experiment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class FakeIconConfig {
    public final int dialogShowTimesLimit;
    public final boolean enable;
    public final long firstLaunchDuration;
    public final long secondLaunchDuration;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Long.valueOf(this.firstLaunchDuration), Long.valueOf(this.secondLaunchDuration), Integer.valueOf(this.dialogShowTimesLimit)};
    }

    public final FakeIconConfig copy(boolean z, long j, long j2, int i) {
        return new FakeIconConfig(z, j, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FakeIconConfig) {
            return CheckNpe.checkEqual(((FakeIconConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FakeIconConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getDialogShowTimesLimit() {
        return this.dialogShowTimesLimit;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getFirstLaunchDuration() {
        return this.firstLaunchDuration;
    }

    public final long getSecondLaunchDuration() {
        return this.secondLaunchDuration;
    }

    public FakeIconConfig() {
        this(false, Long.MAX_VALUE, Long.MAX_VALUE, 0);
    }

    public FakeIconConfig(boolean z, long j, long j2, int i) {
        this.enable = z;
        this.firstLaunchDuration = j;
        this.secondLaunchDuration = j2;
        this.dialogShowTimesLimit = i;
    }
}
