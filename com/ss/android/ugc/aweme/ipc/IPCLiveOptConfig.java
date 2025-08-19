package com.ss.android.ugc.aweme.ipc;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class IPCLiveOptConfig {

    @SerializedName("open")
    public boolean open;

    @SerializedName("get_active_network_opt")
    public boolean optGetActiveNetwork;

    @SerializedName("get_requested_orientation_opt")
    public boolean optGetRequestedOrientation;

    @SerializedName("get_running_processes_opt")
    public boolean optGetRunningProcesses;

    @SerializedName("get_screen_info_opt")
    public boolean optGetScreenInfo;

    public Class getGsonSetClass() {
        return IPCLiveOptConfig.class;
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
            case -1799617206:
                if (str.equals("get_requested_orientation_opt")) {
                    this.optGetRequestedOrientation = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1158197006:
                if (str.equals("get_active_network_opt")) {
                    this.optGetActiveNetwork = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -579097560:
                if (str.equals("get_running_processes_opt")) {
                    this.optGetRunningProcesses = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    this.open = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1254678316:
                if (str.equals("get_screen_info_opt")) {
                    this.optGetScreenInfo = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final boolean getOptGetActiveNetwork() {
        return this.optGetActiveNetwork;
    }

    public final boolean getOptGetRequestedOrientation() {
        return this.optGetRequestedOrientation;
    }

    public final boolean getOptGetRunningProcesses() {
        return this.optGetRunningProcesses;
    }

    public final boolean getOptGetScreenInfo() {
        return this.optGetScreenInfo;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }

    public final void setOptGetActiveNetwork(boolean z) {
        this.optGetActiveNetwork = z;
    }

    public final void setOptGetRequestedOrientation(boolean z) {
        this.optGetRequestedOrientation = z;
    }

    public final void setOptGetRunningProcesses(boolean z) {
        this.optGetRunningProcesses = z;
    }

    public final void setOptGetScreenInfo(boolean z) {
        this.optGetScreenInfo = z;
    }
}
