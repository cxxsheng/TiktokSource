package com.ss.android.ugc.aweme.main.screenburn.v3;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes47.dex */
public final class ScreenInBurnV3Config {

    @SerializedName("action_shift_distance")
    public final int actionShiftDistance;

    @SerializedName("bottom_shift_distance")
    public final int bottomShiftDistance;

    @SerializedName("can_shift_action")
    public final boolean canShiftAction;

    @SerializedName("can_shift_bottom")
    public final boolean canShiftBottom;

    @SerializedName("can_shift_top")
    public final boolean canShiftTop;

    @SerializedName("device_allowed")
    public final boolean deviceAllowed;

    @SerializedName("fix_touch_area")
    public final boolean fixTouchArea;

    @SerializedName("radius")
    public final int radius;

    @SerializedName("shift_duration")
    public final int shiftDuration;

    @SerializedName("shift_interval_period")
    public final int shiftIntervalPeriod;

    @SerializedName("top_shift_distance")
    public final int topShiftDistance;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.deviceAllowed), Integer.valueOf(this.radius), Boolean.valueOf(this.canShiftAction), Boolean.valueOf(this.canShiftTop), Boolean.valueOf(this.canShiftBottom), Integer.valueOf(this.topShiftDistance), Integer.valueOf(this.actionShiftDistance), Integer.valueOf(this.bottomShiftDistance), Integer.valueOf(this.shiftDuration), Integer.valueOf(this.shiftIntervalPeriod), Boolean.valueOf(this.fixTouchArea)};
    }

    public final ScreenInBurnV3Config copy(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, int i5, int i6, boolean z5) {
        return new ScreenInBurnV3Config(z, i, z2, z3, z4, i2, i3, i4, i5, i6, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScreenInBurnV3Config) {
            return CheckNpe.checkEqual(((ScreenInBurnV3Config) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return ScreenInBurnV3Config.class;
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
            case -2131879002:
                if (str.equals("bottom_shift_distance")) {
                    this.bottomShiftDistance = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1296729284:
                if (str.equals("top_shift_distance")) {
                    this.topShiftDistance = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -938578798:
                if (str.equals("radius")) {
                    this.radius = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -37404055:
                if (str.equals("can_shift_top")) {
                    this.canShiftTop = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 88347838:
                if (str.equals("shift_interval_period")) {
                    this.shiftIntervalPeriod = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 135020603:
                if (str.equals("action_shift_distance")) {
                    this.actionShiftDistance = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 382272689:
                if (str.equals("shift_duration")) {
                    this.shiftDuration = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1067978943:
                if (str.equals("device_allowed")) {
                    this.deviceAllowed = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1325806583:
                if (str.equals("fix_touch_area")) {
                    this.fixTouchArea = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1832481954:
                if (str.equals("can_shift_action")) {
                    this.canShiftAction = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1872203927:
                if (str.equals("can_shift_bottom")) {
                    this.canShiftBottom = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScreenInBurnV3Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getActionShiftDistance() {
        return this.actionShiftDistance;
    }

    public final int getBottomShiftDistance() {
        return this.bottomShiftDistance;
    }

    public final boolean getCanShiftAction() {
        return this.canShiftAction;
    }

    public final boolean getCanShiftBottom() {
        return this.canShiftBottom;
    }

    public final boolean getCanShiftTop() {
        return this.canShiftTop;
    }

    public final boolean getDeviceAllowed() {
        return this.deviceAllowed;
    }

    public final boolean getFixTouchArea() {
        return this.fixTouchArea;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getShiftDuration() {
        return this.shiftDuration;
    }

    public final int getShiftIntervalPeriod() {
        return this.shiftIntervalPeriod;
    }

    public final int getTopShiftDistance() {
        return this.topShiftDistance;
    }

    public ScreenInBurnV3Config() {
        this(false, 3, false, false, false, 3, 2, 3, 10, 2, false);
    }

    public ScreenInBurnV3Config(boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, int i5, int i6, boolean z5) {
        this.deviceAllowed = z;
        this.radius = i;
        this.canShiftAction = z2;
        this.canShiftTop = z3;
        this.canShiftBottom = z4;
        this.topShiftDistance = i2;
        this.actionShiftDistance = i3;
        this.bottomShiftDistance = i4;
        this.shiftDuration = i5;
        this.shiftIntervalPeriod = i6;
        this.fixTouchArea = z5;
    }
}
