package com.bytedance.locallife.groupon.struct;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class NearbyRebootRecoverDotConfig {

    @SerializedName("reboot_recover_dot_downgrade")
    public final int rebootRecoverDotDowngrade;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.rebootRecoverDotDowngrade)};
    }

    public final NearbyRebootRecoverDotConfig copy(int i) {
        return new NearbyRebootRecoverDotConfig(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyRebootRecoverDotConfig) {
            return CheckNpe.checkEqual(((NearbyRebootRecoverDotConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyRebootRecoverDotConfig:%s", getObjects());
    }

    public final int getRebootRecoverDotDowngrade() {
        return this.rebootRecoverDotDowngrade;
    }

    public NearbyRebootRecoverDotConfig() {
        this(0);
    }

    public NearbyRebootRecoverDotConfig(int i) {
        this.rebootRecoverDotDowngrade = i;
    }
}
