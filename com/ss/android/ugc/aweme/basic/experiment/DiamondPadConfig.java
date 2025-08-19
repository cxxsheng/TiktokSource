package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DiamondPadConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("fold_adapt")
    public final boolean foldAdapt;

    @SerializedName("pad_is_landscape")
    public final boolean isLandscape;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.isLandscape), Boolean.valueOf(this.foldAdapt)};
    }

    public final DiamondPadConfig copy(boolean z, boolean z2, boolean z3) {
        return new DiamondPadConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DiamondPadConfig) {
            return CheckNpe.checkEqual(((DiamondPadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DiamondPadConfig:%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getFoldAdapt() {
        return this.foldAdapt;
    }

    public final boolean isLandscape() {
        return this.isLandscape;
    }

    public DiamondPadConfig() {
        this(false, false, false);
    }

    public DiamondPadConfig(boolean z, boolean z2, boolean z3) {
        this.enable = z;
        this.isLandscape = z2;
        this.foldAdapt = z3;
    }
}
