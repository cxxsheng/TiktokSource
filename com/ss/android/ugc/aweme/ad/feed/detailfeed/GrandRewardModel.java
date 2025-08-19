package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes40.dex */
public final class GrandRewardModel implements Serializable {

    @SerializedName("effective_inspire_time")
    public final int effectiveInspireTime;

    @SerializedName("reward_amount")
    public final int rewardAmount;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.effectiveInspireTime), Integer.valueOf(this.rewardAmount)};
    }

    public final GrandRewardModel copy(int i, int i2) {
        return new GrandRewardModel(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GrandRewardModel) {
            return CheckNpe.checkEqual(((GrandRewardModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GrandRewardModel:%s,%s", LIZ());
    }

    public final int getEffectiveInspireTime() {
        return this.effectiveInspireTime;
    }

    public final int getRewardAmount() {
        return this.rewardAmount;
    }

    public GrandRewardModel() {
        this(0, 0);
    }

    public final int getMinNumber() {
        return (this.effectiveInspireTime + 59) / 60;
    }

    public final boolean isValid() {
        if (this.effectiveInspireTime > 0 && this.rewardAmount > 0) {
            return true;
        }
        return false;
    }

    public GrandRewardModel(int i, int i2) {
        this.effectiveInspireTime = i;
        this.rewardAmount = i2;
    }
}
