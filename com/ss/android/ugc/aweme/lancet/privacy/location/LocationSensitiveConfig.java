package com.ss.android.ugc.aweme.lancet.privacy.location;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class LocationSensitiveConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_network_state_changed")
    public final boolean enableNetworkState;

    @SerializedName("enable_rssi_changed")
    public boolean enableRssi;

    @SerializedName("validationDuration")
    public long validationDuration;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Long.valueOf(this.validationDuration), Boolean.valueOf(this.enableRssi), Boolean.valueOf(this.enableNetworkState)};
    }

    public final LocationSensitiveConfig copy(boolean z, long j, boolean z2, boolean z3) {
        return new LocationSensitiveConfig(z, j, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocationSensitiveConfig) {
            return CheckNpe.checkEqual(((LocationSensitiveConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return LocationSensitiveConfig.class;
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
            case -2028572371:
                if (str.equals("validationDuration")) {
                    this.validationDuration = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case -1843887367:
                if (str.equals("enable_network_state_changed")) {
                    this.enableNetworkState = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1571888120:
                if (str.equals("enable_rssi_changed")) {
                    this.enableRssi = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1298848381:
                if (str.equals("enable")) {
                    this.enable = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("LocationSensitiveConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableNetworkState() {
        return this.enableNetworkState;
    }

    public final boolean getEnableRssi() {
        return this.enableRssi;
    }

    public final long getValidationDuration() {
        return this.validationDuration;
    }

    public LocationSensitiveConfig() {
        this(false, 0L, false, false);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableRssi(boolean z) {
        this.enableRssi = z;
    }

    public final void setValidationDuration(long j) {
        this.validationDuration = j;
    }

    public LocationSensitiveConfig(boolean z, long j, boolean z2, boolean z3) {
        this.enable = z;
        this.validationDuration = j;
        this.enableRssi = z2;
        this.enableNetworkState = z3;
    }
}
