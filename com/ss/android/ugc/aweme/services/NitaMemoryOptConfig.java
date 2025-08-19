package com.ss.android.ugc.aweme.services;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class NitaMemoryOptConfig {

    @SerializedName("delay_s")
    public final long delayTime;

    @SerializedName("force_auto_clear")
    public final boolean forceAutoClear;

    @SerializedName("force_disable_cache")
    public final boolean forceDisableCache;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.forceAutoClear), Boolean.valueOf(this.forceDisableCache), Long.valueOf(this.delayTime)};
    }

    public final NitaMemoryOptConfig copy(boolean z, boolean z2, long j) {
        return new NitaMemoryOptConfig(z, z2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NitaMemoryOptConfig) {
            return CheckNpe.checkEqual(((NitaMemoryOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return NitaMemoryOptConfig.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -295825007) {
            if (str.equals("force_auto_clear")) {
                this.forceAutoClear = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 1550348471) {
            if (str.equals("delay_s")) {
                this.delayTime = C02TQ.LJFF(obj);
            }
        } else if (iHashCode == 2054147351 && str.equals("force_disable_cache")) {
            this.forceDisableCache = C02TQ.LIZ(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("NitaMemoryOptConfig:%s,%s,%s", getObjects());
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final boolean getForceAutoClear() {
        return this.forceAutoClear;
    }

    public final boolean getForceDisableCache() {
        return this.forceDisableCache;
    }

    public NitaMemoryOptConfig() {
        this(false, false, 15L);
    }

    public NitaMemoryOptConfig(boolean z, boolean z2, long j) {
        this.forceAutoClear = z;
        this.forceDisableCache = z2;
        this.delayTime = j;
    }
}
