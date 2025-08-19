package com.ss.android.ugc.aweme.ipc;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class IPCOptDevConfig {

    @SerializedName("check_accessibility")
    public boolean checkAccessibility;

    @SerializedName("display_frame")
    public int displayFrameInvalidDuration = -1;

    @SerializedName("external_storage_dir")
    public boolean externalStorageDir;

    @SerializedName("open")
    public boolean open;

    @SerializedName("receiver_opt")
    public boolean optReceiver;

    @SerializedName("wifi_scan_async")
    public boolean wifiScanAsync;

    public Class getGsonSetClass() {
        return IPCOptDevConfig.class;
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
            case -1478816848:
                if (str.equals("display_frame")) {
                    this.displayFrameInvalidDuration = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1404866140:
                if (str.equals("wifi_scan_async")) {
                    this.wifiScanAsync = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1358910891:
                if (str.equals("external_storage_dir")) {
                    this.externalStorageDir = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -974910889:
                if (str.equals("check_accessibility")) {
                    this.checkAccessibility = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -754698141:
                if (str.equals("receiver_opt")) {
                    this.optReceiver = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    this.open = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public final boolean getCheckAccessibility() {
        return this.checkAccessibility;
    }

    public final int getDisplayFrameInvalidDuration() {
        return this.displayFrameInvalidDuration;
    }

    public final boolean getExternalStorageDir() {
        return this.externalStorageDir;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final boolean getOptReceiver() {
        return this.optReceiver;
    }

    public final boolean getWifiScanAsync() {
        return this.wifiScanAsync;
    }

    public final void setCheckAccessibility(boolean z) {
        this.checkAccessibility = z;
    }

    public final void setDisplayFrameInvalidDuration(int i) {
        this.displayFrameInvalidDuration = i;
    }

    public final void setExternalStorageDir(boolean z) {
        this.externalStorageDir = z;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }

    public final void setOptReceiver(boolean z) {
        this.optReceiver = z;
    }

    public final void setWifiScanAsync(boolean z) {
        this.wifiScanAsync = z;
    }
}
