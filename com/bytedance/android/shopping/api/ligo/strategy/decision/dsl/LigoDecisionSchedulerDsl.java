package com.bytedance.android.shopping.api.ligo.strategy.decision.dsl;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class LigoDecisionSchedulerDsl {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("start_delay")
    public final int LIZIZ;

    @SerializedName("interval")
    public final int LIZJ;

    @SerializedName("repeat_times")
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LigoDecisionSchedulerDsl) {
            return CheckNpe.checkEqual(((LigoDecisionSchedulerDsl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LigoDecisionSchedulerDsl:%s,%s,%s,%s", LIZ());
    }

    public final int getInterval() {
        return this.LIZJ;
    }

    public final int getRepeatTimes() {
        return this.LIZLLL;
    }

    public final int getStartDelay() {
        return this.LIZIZ;
    }

    public final int getType() {
        return this.LIZ;
    }

    public LigoDecisionSchedulerDsl() {
        this(0, 0, 0, 0);
    }

    public LigoDecisionSchedulerDsl(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
