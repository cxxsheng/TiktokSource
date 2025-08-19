package com.ss.android.ugc.aweme.experiment;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FeedUiOptExpConfig {

    @SerializedName("exp_max_density_offset")
    public final float expMaxDensityOffset;

    @SerializedName("exp_min_density_offset")
    public final float expMinDensityOffset;

    @SerializedName("exp_target_ratio")
    public final int expTargetRatio;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.expTargetRatio), Float.valueOf(this.expMaxDensityOffset), Float.valueOf(this.expMinDensityOffset)};
    }

    public final FeedUiOptExpConfig copy(int i, float f, float f2) {
        return new FeedUiOptExpConfig(i, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedUiOptExpConfig) {
            return CheckNpe.checkEqual(((FeedUiOptExpConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return FeedUiOptExpConfig.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == 352179897) {
            if (str.equals("exp_min_density_offset")) {
                this.expMinDensityOffset = C02TQ.LIZJ(obj);
            }
        } else if (iHashCode == 1600229735) {
            if (str.equals("exp_max_density_offset")) {
                this.expMaxDensityOffset = C02TQ.LIZJ(obj);
            }
        } else if (iHashCode == 1697376959 && str.equals("exp_target_ratio")) {
            this.expTargetRatio = C02TQ.LIZLLL(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedUiOptExpConfig:%s,%s,%s", getObjects());
    }

    public final float getExpMaxDensityOffset() {
        return this.expMaxDensityOffset;
    }

    public final float getExpMinDensityOffset() {
        return this.expMinDensityOffset;
    }

    public final int getExpTargetRatio() {
        return this.expTargetRatio;
    }

    public FeedUiOptExpConfig() {
        this(0, 0.042f, 0.0f);
    }

    public FeedUiOptExpConfig(int i, float f, float f2) {
        this.expTargetRatio = i;
        this.expMaxDensityOffset = f;
        this.expMinDensityOffset = f2;
    }
}
