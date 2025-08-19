package com.ss.android.ugc.aweme.feature.ab;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public final class PeriodicDataTrackerConfig {

    @SerializedName("app_use_time")
    public final boolean appUseTimeEnable;

    @SerializedName("background_threshold")
    public long backgroundThreshold = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("gap_time")
    public long gapTime = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("weak_net_time")
    public final boolean weakNetTimeEnable;

    public Class getGsonSetClass() {
        return PeriodicDataTrackerConfig.class;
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
            case -1687858538:
                if (str.equals("gap_time")) {
                    this.gapTime = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case -1078504170:
                if (str.equals("weak_net_time")) {
                    this.weakNetTimeEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -835906918:
                if (str.equals("background_threshold")) {
                    this.backgroundThreshold = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case -486199581:
                if (str.equals("app_use_time")) {
                    this.appUseTimeEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public final boolean getAppUseTimeEnable() {
        return this.appUseTimeEnable;
    }

    public final long getBackgroundThreshold() {
        return this.backgroundThreshold;
    }

    public final long getGapTime() {
        return this.gapTime;
    }

    public final boolean getWeakNetTimeEnable() {
        return this.weakNetTimeEnable;
    }

    public String toString() {
        return super.toString();
    }

    public final void setBackgroundThreshold(long j) {
        this.backgroundThreshold = j;
    }

    public final void setGapTime(long j) {
        this.gapTime = j;
    }
}
