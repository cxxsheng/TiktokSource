package com.ss.android.ugc.aweme.ipc;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class IPCOptConfig {

    @SerializedName("sm_dir")
    public boolean cacheDir;

    @SerializedName("tm_imsi")
    public boolean cacheIMSI;

    @SerializedName("dm_screen_info")
    public boolean cacheScreenInfo;

    @SerializedName("dm_screen_info_tools")
    public boolean cacheToolsScreenInfo;

    @SerializedName("open")
    public boolean open;

    public Class getGsonSetClass() {
        return IPCOptConfig.class;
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
            case -1597856277:
                if (str.equals("dm_screen_info")) {
                    this.cacheScreenInfo = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1212206976:
                if (str.equals("tm_imsi")) {
                    this.cacheIMSI = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -899021528:
                if (str.equals("sm_dir")) {
                    this.cacheDir = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    this.open = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 595490439:
                if (str.equals("dm_screen_info_tools")) {
                    this.cacheToolsScreenInfo = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public final boolean getCacheDir() {
        return this.cacheDir;
    }

    public final boolean getCacheIMSI() {
        return this.cacheIMSI;
    }

    public final boolean getCacheScreenInfo() {
        return this.cacheScreenInfo;
    }

    public final boolean getCacheToolsScreenInfo() {
        return this.cacheToolsScreenInfo;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final void setCacheDir(boolean z) {
        this.cacheDir = z;
    }

    public final void setCacheIMSI(boolean z) {
        this.cacheIMSI = z;
    }

    public final void setCacheScreenInfo(boolean z) {
        this.cacheScreenInfo = z;
    }

    public final void setCacheToolsScreenInfo(boolean z) {
        this.cacheToolsScreenInfo = z;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }
}
