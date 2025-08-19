package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class GCCheckPointOptConfig {

    @SerializedName("reclaim_phase")
    public boolean reclaimPhase;

    @SerializedName("shared_mode")
    public boolean sharedMode;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.sharedMode), Boolean.valueOf(this.reclaimPhase)};
    }

    public final GCCheckPointOptConfig copy(boolean z, boolean z2) {
        return new GCCheckPointOptConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GCCheckPointOptConfig) {
            return CheckNpe.checkEqual(((GCCheckPointOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GCCheckPointOptConfig:%s,%s", getObjects());
    }

    public final boolean getReclaimPhase() {
        return this.reclaimPhase;
    }

    public final boolean getSharedMode() {
        return this.sharedMode;
    }

    public GCCheckPointOptConfig() {
        this(false, false);
    }

    public final void setReclaimPhase(boolean z) {
        this.reclaimPhase = z;
    }

    public final void setSharedMode(boolean z) {
        this.sharedMode = z;
    }

    public GCCheckPointOptConfig(boolean z, boolean z2) {
        this.sharedMode = z;
        this.reclaimPhase = z2;
    }
}
