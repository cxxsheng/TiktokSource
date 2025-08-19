package com.ss.android.ugc.aweme.services.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class EffectPathExitCountLimitSettings {

    @SerializedName("max_count")
    public final int maxCount;

    @SerializedName("time_limit")
    public final int timeLimit;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.timeLimit), Integer.valueOf(this.maxCount)};
    }

    public final EffectPathExitCountLimitSettings copy(int i, int i2) {
        return new EffectPathExitCountLimitSettings(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectPathExitCountLimitSettings) {
            return CheckNpe.checkEqual(((EffectPathExitCountLimitSettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EffectPathExitCountLimitSettings:%s,%s", getObjects());
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final int getTimeLimit() {
        return this.timeLimit;
    }

    public EffectPathExitCountLimitSettings() {
        this(0, 0);
    }

    public EffectPathExitCountLimitSettings(int i, int i2) {
        this.timeLimit = i;
        this.maxCount = i2;
    }
}
