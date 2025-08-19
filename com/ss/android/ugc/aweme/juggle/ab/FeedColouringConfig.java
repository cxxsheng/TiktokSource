package com.ss.android.ugc.aweme.juggle.ab;

import X.C02TQ;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes28.dex */
public final class FeedColouringConfig {
    public final boolean horizontalADEnable;
    public final float horizontalBlurRadius;
    public final float horizontalBlurScale;
    public final int horizontalColorStyle;
    public final int horizontalColorTransparency;
    public final int horizontalColouringType;
    public final boolean horizontalEnable;
    public final boolean horizontalLimitRecommend;
    public final boolean isServerColouring;
    public final int serverHorizontalBlurSigma;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.horizontalEnable), Boolean.valueOf(this.isServerColouring), Boolean.valueOf(this.horizontalLimitRecommend), Boolean.valueOf(this.horizontalADEnable), Float.valueOf(this.horizontalBlurScale), Float.valueOf(this.horizontalBlurRadius), Integer.valueOf(this.serverHorizontalBlurSigma), Integer.valueOf(this.horizontalColouringType), Integer.valueOf(this.horizontalColorStyle), Integer.valueOf(this.horizontalColorTransparency)};
    }

    public final FeedColouringConfig copy(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, int i, int i2, int i3, int i4) {
        return new FeedColouringConfig(z, z2, z3, z4, f, f2, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedColouringConfig) {
            return CheckNpe.checkEqual(((FeedColouringConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return FeedColouringConfig.class;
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
            case -2130264788:
                if (str.equals("horizontalColouringType")) {
                    this.horizontalColouringType = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1950944569:
                if (str.equals("horizontalEnable")) {
                    this.horizontalEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1318309385:
                if (str.equals("serverHorizontalBlurSigma")) {
                    this.serverHorizontalBlurSigma = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -954543465:
                if (str.equals("horizontalColorTransparency")) {
                    this.horizontalColorTransparency = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -541240311:
                if (str.equals("isServerColouring")) {
                    this.isServerColouring = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -110645422:
                if (str.equals("horizontalColorStyle")) {
                    this.horizontalColorStyle = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -44606550:
                if (str.equals("horizontalADEnable")) {
                    this.horizontalADEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 815870085:
                if (str.equals("horizontalLimitRecommend")) {
                    this.horizontalLimitRecommend = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1477503773:
                if (str.equals("horizontalBlurRadius")) {
                    this.horizontalBlurRadius = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case 1849757023:
                if (str.equals("horizontalBlurScale")) {
                    this.horizontalBlurScale = C02TQ.LIZJ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedColouringConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getHorizontalADEnable() {
        return this.horizontalADEnable;
    }

    public final float getHorizontalBlurRadius() {
        return this.horizontalBlurRadius;
    }

    public final float getHorizontalBlurScale() {
        return this.horizontalBlurScale;
    }

    public final int getHorizontalColorStyle() {
        return this.horizontalColorStyle;
    }

    public final int getHorizontalColorTransparency() {
        return this.horizontalColorTransparency;
    }

    public final int getHorizontalColouringType() {
        return this.horizontalColouringType;
    }

    public final boolean getHorizontalEnable() {
        return this.horizontalEnable;
    }

    public final boolean getHorizontalLimitRecommend() {
        return this.horizontalLimitRecommend;
    }

    public final int getServerHorizontalBlurSigma() {
        return this.serverHorizontalBlurSigma;
    }

    public final boolean isServerColouring() {
        return this.isServerColouring;
    }

    public FeedColouringConfig() {
        this(false, false, true, false, 0.175f, 25.0f, 100, 1, 5, 0);
    }

    public FeedColouringConfig(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, int i, int i2, int i3, int i4) {
        this.horizontalEnable = z;
        this.isServerColouring = z2;
        this.horizontalLimitRecommend = z3;
        this.horizontalADEnable = z4;
        this.horizontalBlurScale = f;
        this.horizontalBlurRadius = f2;
        this.serverHorizontalBlurSigma = i;
        this.horizontalColouringType = i2;
        this.horizontalColorStyle = i3;
        this.horizontalColorTransparency = i4;
    }
}
