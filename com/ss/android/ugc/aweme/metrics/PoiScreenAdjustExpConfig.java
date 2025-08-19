package com.ss.android.ugc.aweme.metrics;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PoiScreenAdjustExpConfig {

    @SerializedName("exp_max_density_fix_offset")
    public final float expMaxDensityFixOffset;

    @SerializedName("exp_max_density_offset")
    public final float expMaxDensityOffset;

    @SerializedName("exp_min_density_fix_offset")
    public final float expMinDensityFixOffset;

    @SerializedName("exp_min_density_offset")
    public final float expMinDensityOffset;

    @SerializedName("standard_pixel_ratio")
    public final int standardPixelRatio;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.standardPixelRatio), Float.valueOf(this.expMaxDensityOffset), Float.valueOf(this.expMinDensityOffset), Float.valueOf(this.expMaxDensityFixOffset), Float.valueOf(this.expMinDensityFixOffset)};
    }

    public final PoiScreenAdjustExpConfig copy(int i, float f, float f2, float f3, float f4) {
        return new PoiScreenAdjustExpConfig(i, f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiScreenAdjustExpConfig) {
            return CheckNpe.checkEqual(((PoiScreenAdjustExpConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return PoiScreenAdjustExpConfig.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void setGsonField(String str, Object obj) {
        switch (str.hashCode()) {
            case -2099383517:
                if (str.equals("exp_min_density_fix_offset")) {
                    this.expMinDensityFixOffset = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case -219000176:
                if (str.equals("standard_pixel_ratio")) {
                    this.standardPixelRatio = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 352179897:
                if (str.equals("exp_min_density_offset")) {
                    this.expMinDensityOffset = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case 711501521:
                if (str.equals("exp_max_density_fix_offset")) {
                    this.expMaxDensityFixOffset = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case 1600229735:
                if (str.equals("exp_max_density_offset")) {
                    this.expMaxDensityOffset = C02TQ.LIZJ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiScreenAdjustExpConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final float getExpMaxDensityFixOffset() {
        return this.expMaxDensityFixOffset;
    }

    public final float getExpMaxDensityOffset() {
        return this.expMaxDensityOffset;
    }

    public final float getExpMinDensityFixOffset() {
        return this.expMinDensityFixOffset;
    }

    public final float getExpMinDensityOffset() {
        return this.expMinDensityOffset;
    }

    public final int getStandardPixelRatio() {
        return this.standardPixelRatio;
    }

    public PoiScreenAdjustExpConfig() {
        this(375, 3.0f, -3.0f, 0.0f, 0.0f);
    }

    public PoiScreenAdjustExpConfig(int i, float f, float f2, float f3, float f4) {
        this.standardPixelRatio = i;
        this.expMaxDensityOffset = f;
        this.expMinDensityOffset = f2;
        this.expMaxDensityFixOffset = f3;
        this.expMinDensityFixOffset = f4;
    }
}
