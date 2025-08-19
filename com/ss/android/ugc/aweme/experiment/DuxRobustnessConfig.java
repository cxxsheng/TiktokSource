package com.ss.android.ugc.aweme.experiment;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class DuxRobustnessConfig {

    @SerializedName("action_sheet")
    public final boolean enableActionSheet;

    @SerializedName("badge_view")
    public final boolean enableBadgeView;

    @SerializedName("check_box")
    public final boolean enableCheckBox;

    @SerializedName("enableDuxDynamicCoverage")
    public final boolean enableDuxDynamicCoverage;

    @SerializedName("filter")
    public final boolean enableFilter;

    @SerializedName("push_notification")
    public final boolean enablePushNotification;

    @SerializedName("radio")
    public final boolean enableRadio;

    @SerializedName("switch")
    public final boolean enableSwitch;

    @SerializedName("title_bar")
    public final boolean enableTitleBar;

    @SerializedName("toast")
    public final boolean enableToast;

    @SerializedName("closeNewToastStyle")
    public final boolean isCloseNewToastStyle;

    @SerializedName("forceLTR")
    public final boolean isForceLTR;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableActionSheet), Boolean.valueOf(this.enableToast), Boolean.valueOf(this.enableRadio), Boolean.valueOf(this.enableFilter), Boolean.valueOf(this.enableSwitch), Boolean.valueOf(this.enableCheckBox), Boolean.valueOf(this.enableBadgeView), Boolean.valueOf(this.enableTitleBar), Boolean.valueOf(this.enablePushNotification), Boolean.valueOf(this.enableDuxDynamicCoverage), Boolean.valueOf(this.isForceLTR), Boolean.valueOf(this.isCloseNewToastStyle)};
    }

    public final DuxRobustnessConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        return new DuxRobustnessConfig(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DuxRobustnessConfig) {
            return CheckNpe.checkEqual(((DuxRobustnessConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return DuxRobustnessConfig.class;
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
            case -2135432788:
                if (str.equals("title_bar")) {
                    this.enableTitleBar = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1678501262:
                if (str.equals("closeNewToastStyle")) {
                    this.isCloseNewToastStyle = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1443187421:
                if (str.equals("enableDuxDynamicCoverage")) {
                    this.enableDuxDynamicCoverage = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    this.enableFilter = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -889473228:
                if (str.equals("switch")) {
                    this.enableSwitch = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 108270587:
                if (str.equals("radio")) {
                    this.enableRadio = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 110532135:
                if (str.equals("toast")) {
                    this.enableToast = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 398904852:
                if (str.equals("check_box")) {
                    this.enableCheckBox = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 464924927:
                if (str.equals("forceLTR")) {
                    this.isForceLTR = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 666902000:
                if (str.equals("push_notification")) {
                    this.enablePushNotification = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1080960449:
                if (str.equals("badge_view")) {
                    this.enableBadgeView = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1850424854:
                if (str.equals("action_sheet")) {
                    this.enableActionSheet = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("DuxRobustnessConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnableActionSheet() {
        return this.enableActionSheet;
    }

    public final boolean getEnableBadgeView() {
        return this.enableBadgeView;
    }

    public final boolean getEnableCheckBox() {
        return this.enableCheckBox;
    }

    public final boolean getEnableDuxDynamicCoverage() {
        return this.enableDuxDynamicCoverage;
    }

    public final boolean getEnableFilter() {
        return this.enableFilter;
    }

    public final boolean getEnablePushNotification() {
        return this.enablePushNotification;
    }

    public final boolean getEnableRadio() {
        return this.enableRadio;
    }

    public final boolean getEnableSwitch() {
        return this.enableSwitch;
    }

    public final boolean getEnableTitleBar() {
        return this.enableTitleBar;
    }

    public final boolean getEnableToast() {
        return this.enableToast;
    }

    public final boolean isCloseNewToastStyle() {
        return this.isCloseNewToastStyle;
    }

    public final boolean isForceLTR() {
        return this.isForceLTR;
    }

    public DuxRobustnessConfig() {
        this(false, false, false, false, false, false, false, false, false, true, true, false);
    }

    public DuxRobustnessConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        this.enableActionSheet = z;
        this.enableToast = z2;
        this.enableRadio = z3;
        this.enableFilter = z4;
        this.enableSwitch = z5;
        this.enableCheckBox = z6;
        this.enableBadgeView = z7;
        this.enableTitleBar = z8;
        this.enablePushNotification = z9;
        this.enableDuxDynamicCoverage = z10;
        this.isForceLTR = z11;
        this.isCloseNewToastStyle = z12;
    }
}
