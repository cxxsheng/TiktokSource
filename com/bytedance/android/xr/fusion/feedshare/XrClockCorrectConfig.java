package com.bytedance.android.xr.fusion.feedshare;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* loaded from: classes31.dex */
public final class XrClockCorrectConfig {

    @SerializedName("diff_time_max")
    public final int diffTimeMax;

    @SerializedName("diff_time_min")
    public final int diffTimeMin;

    @SerializedName("hand_count")
    public final int handCount;

    @SerializedName("hand_timeout_duration")
    public final int handTimeoutDuration;

    @SerializedName("interval_next_round")
    public final int intervalNextRound;

    @SerializedName("interval_next_time")
    public final int intervalNextTime;

    @SerializedName("support_clock_correct")
    public final int supportClockCorrect;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.diffTimeMin), Integer.valueOf(this.diffTimeMax), Integer.valueOf(this.handCount), Integer.valueOf(this.intervalNextTime), Integer.valueOf(this.intervalNextRound), Integer.valueOf(this.handTimeoutDuration), Integer.valueOf(this.supportClockCorrect)};
    }

    public final XrClockCorrectConfig copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new XrClockCorrectConfig(i, i2, i3, i4, i5, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrClockCorrectConfig) {
            return CheckNpe.checkEqual(((XrClockCorrectConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrClockCorrectConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getDiffTimeMax() {
        return this.diffTimeMax;
    }

    public final int getDiffTimeMin() {
        return this.diffTimeMin;
    }

    public final int getHandCount() {
        return this.handCount;
    }

    public final int getHandTimeoutDuration() {
        return this.handTimeoutDuration;
    }

    public final int getIntervalNextRound() {
        return this.intervalNextRound;
    }

    public final int getIntervalNextTime() {
        return this.intervalNextTime;
    }

    public final int getSupportClockCorrect() {
        return this.supportClockCorrect;
    }

    public XrClockCorrectConfig() {
        this(30, 1000, 5, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 300000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1);
    }

    public XrClockCorrectConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.diffTimeMin = i;
        this.diffTimeMax = i2;
        this.handCount = i3;
        this.intervalNextTime = i4;
        this.intervalNextRound = i5;
        this.handTimeoutDuration = i6;
        this.supportClockCorrect = i7;
    }
}
