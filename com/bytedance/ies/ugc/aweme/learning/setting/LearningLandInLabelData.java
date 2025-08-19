package com.bytedance.ies.ugc.aweme.learning.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class LearningLandInLabelData {

    @SerializedName("action_interval")
    public final long actionInterval;

    @SerializedName("num_of_day_show_one_bubble")
    public final int bubbleShowFrequency;

    @SerializedName("num_of_bubble_can_show")
    public final int bubbleShowMaxNum;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.bubbleShowFrequency), Integer.valueOf(this.bubbleShowMaxNum), Long.valueOf(this.actionInterval)};
    }

    public final LearningLandInLabelData copy(int i, int i2, long j) {
        return new LearningLandInLabelData(i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LearningLandInLabelData) {
            return CheckNpe.checkEqual(((LearningLandInLabelData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LearningLandInLabelData:%s,%s,%s", getObjects());
    }

    public final long getActionInterval() {
        return this.actionInterval;
    }

    public final int getBubbleShowFrequency() {
        return this.bubbleShowFrequency;
    }

    public final int getBubbleShowMaxNum() {
        return this.bubbleShowMaxNum;
    }

    public LearningLandInLabelData() {
        this(7, 3, 10L);
    }

    public LearningLandInLabelData(int i, int i2, long j) {
        this.bubbleShowFrequency = i;
        this.bubbleShowMaxNum = i2;
        this.actionInterval = j;
    }
}
