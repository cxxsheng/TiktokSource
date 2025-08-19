package com.ss.android.ugc.aweme.player.ab.abs.buffer;

import X.C02TQ;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes.dex */
public final class PlayeAbBufferConfigData {
    public int expType;
    public int interactionBlockDurationPreloaded = CameraPositionSearchWaitTime.DEFAULT;
    public int interactionBlockDurationNonPreloaded = 1000;
    public int netBlockDurationMax = 5000;
    public float netBlockIncFactor = 9.0f;
    public int netBlockDurationInitial = CameraPositionSearchWaitTime.DEFAULT;

    public Class getGsonSetClass() {
        return PlayeAbBufferConfigData.class;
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
            case -2135193600:
                if (str.equals("netBlockDurationInitial")) {
                    this.netBlockDurationInitial = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1309853961:
                if (str.equals("expType")) {
                    this.expType = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 399719641:
                if (str.equals("interactionBlockDurationPreloaded")) {
                    this.interactionBlockDurationPreloaded = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 450602941:
                if (str.equals("netBlockIncFactor")) {
                    this.netBlockIncFactor = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case 870945824:
                if (str.equals("netBlockDurationMax")) {
                    this.netBlockDurationMax = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 963487242:
                if (str.equals("interactionBlockDurationNonPreloaded")) {
                    this.interactionBlockDurationNonPreloaded = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
        }
    }

    public final int getExpType() {
        return this.expType;
    }

    public final int getInteractionBlockDurationNonPreloaded() {
        return this.interactionBlockDurationNonPreloaded;
    }

    public final int getInteractionBlockDurationPreloaded() {
        return this.interactionBlockDurationPreloaded;
    }

    public final int getNetBlockDurationInitial() {
        return this.netBlockDurationInitial;
    }

    public final int getNetBlockDurationMax() {
        return this.netBlockDurationMax;
    }

    public final float getNetBlockIncFactor() {
        return this.netBlockIncFactor;
    }

    public final void setExpType(int i) {
        this.expType = i;
    }

    public final void setInteractionBlockDurationNonPreloaded(int i) {
        this.interactionBlockDurationNonPreloaded = i;
    }

    public final void setInteractionBlockDurationPreloaded(int i) {
        this.interactionBlockDurationPreloaded = i;
    }

    public final void setNetBlockDurationInitial(int i) {
        this.netBlockDurationInitial = i;
    }

    public final void setNetBlockDurationMax(int i) {
        this.netBlockDurationMax = i;
    }

    public final void setNetBlockIncFactor(float f) {
        this.netBlockIncFactor = f;
    }
}
