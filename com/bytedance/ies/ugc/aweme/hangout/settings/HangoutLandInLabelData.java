package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class HangoutLandInLabelData {

    @SerializedName("action_interval")
    public final long actionInterval;

    @SerializedName("day_of_reset_show_num")
    public final int bubbleResetShowNum;

    @SerializedName("num_of_day_show_one_bubble")
    public final int bubbleShowFrequency;

    @SerializedName("num_of_bubble_can_show")
    public final int bubbleShowMaxNum;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.bubbleShowFrequency), Integer.valueOf(this.bubbleShowMaxNum), Long.valueOf(this.actionInterval), Integer.valueOf(this.bubbleResetShowNum)};
    }

    public final HangoutLandInLabelData copy(int i, int i2, long j, int i3) {
        return new HangoutLandInLabelData(i, i2, j, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HangoutLandInLabelData) {
            return CheckNpe.checkEqual(((HangoutLandInLabelData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HangoutLandInLabelData:%s,%s,%s,%s", getObjects());
    }

    public final long getActionInterval() {
        return this.actionInterval;
    }

    public final int getBubbleResetShowNum() {
        return this.bubbleResetShowNum;
    }

    public final int getBubbleShowFrequency() {
        return this.bubbleShowFrequency;
    }

    public final int getBubbleShowMaxNum() {
        return this.bubbleShowMaxNum;
    }

    public HangoutLandInLabelData() {
        this(7, 3, 5L, 15);
    }

    public HangoutLandInLabelData(int i, int i2, long j, int i3) {
        this.bubbleShowFrequency = i;
        this.bubbleShowMaxNum = i2;
        this.actionInterval = j;
        this.bubbleResetShowNum = i3;
    }
}
