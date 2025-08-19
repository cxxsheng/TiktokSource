package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes24.dex */
public final class C2ApplogFlushConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_enter")
    public boolean enableEnter;

    @SerializedName("enable_exit")
    public boolean enableExit;

    @SerializedName("enter_freq_limit")
    public float enterFreqLimit;

    @SerializedName("exit_freq_limit")
    public float exitFreqLimit;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.enableEnter), Boolean.valueOf(this.enableExit), Float.valueOf(this.enterFreqLimit), Float.valueOf(this.exitFreqLimit)};
    }

    public final C2ApplogFlushConfig copy(boolean z, boolean z2, boolean z3, float f, float f2) {
        return new C2ApplogFlushConfig(z, z2, z3, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2ApplogFlushConfig) {
            return CheckNpe.checkEqual(((C2ApplogFlushConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("C2ApplogFlushConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableEnter() {
        return this.enableEnter;
    }

    public final boolean getEnableExit() {
        return this.enableExit;
    }

    public final float getEnterFreqLimit() {
        return this.enterFreqLimit;
    }

    public final float getExitFreqLimit() {
        return this.exitFreqLimit;
    }

    public C2ApplogFlushConfig() {
        this(false, false, false, 12.0f, 12.0f);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableEnter(boolean z) {
        this.enableEnter = z;
    }

    public final void setEnableExit(boolean z) {
        this.enableExit = z;
    }

    public final void setEnterFreqLimit(float f) {
        this.enterFreqLimit = f;
    }

    public final void setExitFreqLimit(float f) {
        this.exitFreqLimit = f;
    }

    public C2ApplogFlushConfig(boolean z, boolean z2, boolean z3, float f, float f2) {
        this.enable = z;
        this.enableEnter = z2;
        this.enableExit = z3;
        this.enterFreqLimit = f;
        this.exitFreqLimit = f2;
    }
}
