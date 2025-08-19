package com.ss.android.ugc.aweme.ml.feature.portrait.control;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class PortraitsCenterMonitorConfig {

    @SerializedName("rule_config_enable")
    public boolean ruleConfigEnable;

    @SerializedName("report_enable")
    public boolean reportEnable = true;

    @SerializedName("report_rate")
    public float reportUserRate = 0.05f;

    @SerializedName("init_delay")
    public long initDelayMS = -1;

    @SerializedName("request_delay")
    public long requestDelayMS = 4000;

    @SerializedName("report_delay")
    public long reportDelayMS = 5000;

    public Class getGsonSetClass() {
        return PortraitsCenterMonitorConfig.class;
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
            case -1494527715:
                if (str.equals("rule_config_enable")) {
                    this.ruleConfigEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1143190802:
                if (str.equals("report_enable")) {
                    this.reportEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -246623989:
                if (str.equals("report_rate")) {
                    this.reportUserRate = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case 587363732:
                if (str.equals("init_delay")) {
                    this.initDelayMS = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case 931773112:
                if (str.equals("report_delay")) {
                    this.reportDelayMS = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case 1731831763:
                if (str.equals("request_delay")) {
                    this.requestDelayMS = C02TQ.LJFF(obj);
                    break;
                }
                break;
        }
    }

    public final long getInitDelayMS() {
        return this.initDelayMS;
    }

    public final long getReportDelayMS() {
        return this.reportDelayMS;
    }

    public final boolean getReportEnable() {
        return this.reportEnable;
    }

    public final float getReportUserRate() {
        return this.reportUserRate;
    }

    public final long getRequestDelayMS() {
        return this.requestDelayMS;
    }

    public final boolean getRuleConfigEnable() {
        return this.ruleConfigEnable;
    }

    public String toString() {
        return super.toString();
    }

    public final void setInitDelayMS(long j) {
        this.initDelayMS = j;
    }

    public final void setReportDelayMS(long j) {
        this.reportDelayMS = j;
    }

    public final void setReportEnable(boolean z) {
        this.reportEnable = z;
    }

    public final void setReportUserRate(float f) {
        this.reportUserRate = f;
    }

    public final void setRequestDelayMS(long j) {
        this.requestDelayMS = j;
    }

    public final void setRuleConfigEnable(boolean z) {
        this.ruleConfigEnable = z;
    }
}
