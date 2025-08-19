package com.ss.android.ugc.aweme.video.simplayer.legacy;

import X.C02TQ;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartPredictPrerenderConfig {
    public boolean enable;
    public float effectValue = 0.5f;
    public int delayMs = 300;
    public String serviceGroupName = "predict_time_binaryCls";

    public Class getGsonSetClass() {
        return SmartPredictPrerenderConfig.class;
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
            case -1986878859:
                if (str.equals("serviceGroupName")) {
                    this.serviceGroupName = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -1298848381:
                if (str.equals("enable")) {
                    this.enable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1550347913:
                if (str.equals("delayMs")) {
                    this.delayMs = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1652374112:
                if (str.equals("effectValue")) {
                    this.effectValue = C02TQ.LIZJ(obj);
                    break;
                }
                break;
        }
    }

    public final int getDelayMs() {
        return this.delayMs;
    }

    public final float getEffectValue() {
        return this.effectValue;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getServiceGroupName() {
        return this.serviceGroupName;
    }

    public final void setDelayMs(int i) {
        this.delayMs = i;
    }

    public final void setEffectValue(float f) {
        this.effectValue = f;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setServiceGroupName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceGroupName = str;
    }
}
