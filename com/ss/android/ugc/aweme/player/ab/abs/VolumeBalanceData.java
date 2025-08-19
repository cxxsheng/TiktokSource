package com.ss.android.ugc.aweme.player.ab.abs;

import X.C02TQ;

/* loaded from: classes36.dex */
public final class VolumeBalanceData {
    public float pregain = 0.25f;
    public float threshold = -18.0f;
    public float ratio = 8.0f;
    public float predelay = 0.007f;

    public Class getGsonSetClass() {
        return VolumeBalanceData.class;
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
            case -1545477013:
                if (str.equals("threshold")) {
                    this.threshold = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case -1290521408:
                if (str.equals("predelay")) {
                    this.predelay = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case -318638942:
                if (str.equals("pregain")) {
                    this.pregain = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    this.ratio = C02TQ.LIZJ(obj);
                    break;
                }
                break;
        }
    }

    public final float getPredelay() {
        return this.predelay;
    }

    public final float getPregain() {
        return this.pregain;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public final void setPredelay(float f) {
        this.predelay = f;
    }

    public final void setPregain(float f) {
        this.pregain = f;
    }

    public final void setRatio(float f) {
        this.ratio = f;
    }

    public final void setThreshold(float f) {
        this.threshold = f;
    }
}
