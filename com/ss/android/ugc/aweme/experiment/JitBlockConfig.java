package com.ss.android.ugc.aweme.experiment;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class JitBlockConfig {

    @SerializedName("block_time")
    public long blockTime;

    @SerializedName("is_boot_finish")
    public boolean isBootFinishBlock;

    @SerializedName("priority")
    public int priority;

    @SerializedName("slide_block_time")
    public long slideBlockTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.blockTime), Boolean.valueOf(this.isBootFinishBlock), Long.valueOf(this.slideBlockTime), Integer.valueOf(this.priority)};
    }

    public final JitBlockConfig copy(long j, boolean z, long j2, int i) {
        return new JitBlockConfig(j, z, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JitBlockConfig) {
            return CheckNpe.checkEqual(((JitBlockConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return JitBlockConfig.class;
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
            case -1562286451:
                if (str.equals("slide_block_time")) {
                    this.slideBlockTime = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case -1165461084:
                if (str.equals("priority")) {
                    this.priority = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1079146219:
                if (str.equals("is_boot_finish")) {
                    this.isBootFinishBlock = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1286543167:
                if (str.equals("block_time")) {
                    this.blockTime = C02TQ.LJFF(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("JitBlockConfig:%s,%s,%s,%s", getObjects());
    }

    public final long getBlockTime() {
        return this.blockTime;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final long getSlideBlockTime() {
        return this.slideBlockTime;
    }

    public final boolean isBootFinishBlock() {
        return this.isBootFinishBlock;
    }

    public JitBlockConfig() {
        this(-1L, false, -1L, 100);
    }

    public final void setBlockTime(long j) {
        this.blockTime = j;
    }

    public final void setBootFinishBlock(boolean z) {
        this.isBootFinishBlock = z;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setSlideBlockTime(long j) {
        this.slideBlockTime = j;
    }

    public JitBlockConfig(long j, boolean z, long j2, int i) {
        this.blockTime = j;
        this.isBootFinishBlock = z;
        this.slideBlockTime = j2;
        this.priority = i;
    }
}
