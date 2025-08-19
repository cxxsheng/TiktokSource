package com.ss.android.ugc.aweme.account.business.popview;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GuideConfigData {

    @SerializedName("mix_create_counts")
    public final int mixCreateCounts;

    @SerializedName("mix_create_freq")
    public final int mixCreateFreq;

    @SerializedName("sub_create_counts")
    public final int subCreateCounts;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.subCreateCounts), Integer.valueOf(this.mixCreateCounts), Integer.valueOf(this.mixCreateFreq)};
    }

    public final GuideConfigData copy(int i, int i2, int i3) {
        return new GuideConfigData(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GuideConfigData) {
            return CheckNpe.checkEqual(((GuideConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GuideConfigData:%s,%s,%s", getObjects());
    }

    public final int getMixCreateCounts() {
        return this.mixCreateCounts;
    }

    public final int getMixCreateFreq() {
        return this.mixCreateFreq;
    }

    public final int getSubCreateCounts() {
        return this.subCreateCounts;
    }

    public GuideConfigData() {
        this(1, 2, 7);
    }

    public GuideConfigData(int i, int i2, int i3) {
        this.subCreateCounts = i;
        this.mixCreateCounts = i2;
        this.mixCreateFreq = i3;
    }
}
