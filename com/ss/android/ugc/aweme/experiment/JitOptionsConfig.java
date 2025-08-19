package com.ss.android.ugc.aweme.experiment;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class JitOptionsConfig {

    @SerializedName("compile")
    public int compileThreshold;

    @SerializedName("invoke_weight")
    public int invokeTransitionWeight;

    @SerializedName("osr")
    public int osrThreshold;

    @SerializedName("thread_weight")
    public int priorityThreadWeight;

    @SerializedName("warmup")
    public int warmupThreshold;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.compileThreshold), Integer.valueOf(this.warmupThreshold), Integer.valueOf(this.osrThreshold), Integer.valueOf(this.priorityThreadWeight), Integer.valueOf(this.invokeTransitionWeight)};
    }

    public final JitOptionsConfig copy(int i, int i2, int i3, int i4, int i5) {
        return new JitOptionsConfig(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JitOptionsConfig) {
            return CheckNpe.checkEqual(((JitOptionsConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return JitOptionsConfig.class;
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
            case -795012128:
                if (str.equals("warmup")) {
                    this.warmupThreshold = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 110350:
                if (str.equals("osr")) {
                    this.osrThreshold = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 369591327:
                if (str.equals("invoke_weight")) {
                    this.invokeTransitionWeight = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 377500237:
                if (str.equals("thread_weight")) {
                    this.priorityThreadWeight = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 950491699:
                if (str.equals("compile")) {
                    this.compileThreshold = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("JitOptionsConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCompileThreshold() {
        return this.compileThreshold;
    }

    public final int getInvokeTransitionWeight() {
        return this.invokeTransitionWeight;
    }

    public final int getOsrThreshold() {
        return this.osrThreshold;
    }

    public final int getPriorityThreadWeight() {
        return this.priorityThreadWeight;
    }

    public final int getWarmupThreshold() {
        return this.warmupThreshold;
    }

    public JitOptionsConfig() {
        this(-1, -1, -1, -1, -1);
    }

    public final void setCompileThreshold(int i) {
        this.compileThreshold = i;
    }

    public final void setInvokeTransitionWeight(int i) {
        this.invokeTransitionWeight = i;
    }

    public final void setOsrThreshold(int i) {
        this.osrThreshold = i;
    }

    public final void setPriorityThreadWeight(int i) {
        this.priorityThreadWeight = i;
    }

    public final void setWarmupThreshold(int i) {
        this.warmupThreshold = i;
    }

    public JitOptionsConfig(int i, int i2, int i3, int i4, int i5) {
        this.compileThreshold = i;
        this.warmupThreshold = i2;
        this.osrThreshold = i3;
        this.priorityThreadWeight = i4;
        this.invokeTransitionWeight = i5;
    }
}
