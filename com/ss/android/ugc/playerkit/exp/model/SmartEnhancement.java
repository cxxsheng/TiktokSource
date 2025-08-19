package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SmartEnhancement {

    @SerializedName("bitrate_sr_enable")
    public final int bitrateSrEnable;

    @SerializedName("common_sr_enable")
    public final int commonSrEnable;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.commonSrEnable), Integer.valueOf(this.bitrateSrEnable)};
    }

    public final SmartEnhancement copy(int i, int i2) {
        return new SmartEnhancement(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmartEnhancement) {
            return CheckNpe.checkEqual(((SmartEnhancement) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SmartEnhancement:%s,%s", getObjects());
    }

    public final int getBitrateSrEnable() {
        return this.bitrateSrEnable;
    }

    public final int getCommonSrEnable() {
        return this.commonSrEnable;
    }

    public SmartEnhancement() {
        this(0, 0);
    }

    public SmartEnhancement(int i, int i2) {
        this.commonSrEnable = i;
        this.bitrateSrEnable = i2;
    }
}
