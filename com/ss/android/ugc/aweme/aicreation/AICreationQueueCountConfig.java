package com.ss.android.ugc.aweme.aicreation;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class AICreationQueueCountConfig implements Serializable {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("expireTime")
    public final int expireTime;

    @SerializedName("maxCount")
    public final int max;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.max), Integer.valueOf(this.expireTime)};
    }

    public final AICreationQueueCountConfig copy(boolean z, int i, int i2) {
        return new AICreationQueueCountConfig(z, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AICreationQueueCountConfig) {
            return CheckNpe.checkEqual(((AICreationQueueCountConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AICreationQueueCountConfig:%s,%s,%s", LIZ());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getExpireTime() {
        return this.expireTime;
    }

    public final int getMax() {
        return this.max;
    }

    public AICreationQueueCountConfig() {
        this(true, 5, 24);
    }

    public AICreationQueueCountConfig(boolean z, int i, int i2) {
        this.enable = z;
        this.max = i;
        this.expireTime = i2;
    }
}
