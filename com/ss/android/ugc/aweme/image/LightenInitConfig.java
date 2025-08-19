package com.ss.android.ugc.aweme.image;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class LightenInitConfig {

    @SerializedName("enable_limit_bitmap_monitor")
    public final boolean enableLimitBitmapMonitor;

    @SerializedName("limit_bitmap_contrast")
    public final int limitBitmapContrast;

    @SerializedName("limit_file_size")
    public final int limitFileSize;

    @SerializedName("limit_ram_size")
    public final int limitRamSize;

    public Class getGsonSetClass() {
        return LightenInitConfig.class;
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
            case -575332214:
                if (str.equals("enable_limit_bitmap_monitor")) {
                    this.enableLimitBitmapMonitor = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 312199520:
                if (str.equals("limit_file_size")) {
                    this.limitFileSize = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 962538374:
                if (str.equals("limit_ram_size")) {
                    this.limitRamSize = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1472201614:
                if (str.equals("limit_bitmap_contrast")) {
                    this.limitBitmapContrast = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
        }
    }

    public final boolean getEnableLimitBitmapMonitor() {
        return this.enableLimitBitmapMonitor;
    }

    public final int getLimitBitmapContrast() {
        return this.limitBitmapContrast;
    }

    public final int getLimitFileSize() {
        return this.limitFileSize;
    }

    public final int getLimitRamSize() {
        return this.limitRamSize;
    }

    public LightenInitConfig() {
        this(true, 0, 0, 0);
    }

    public LightenInitConfig(boolean z, int i, int i2, int i3) {
        this.enableLimitBitmapMonitor = z;
        this.limitBitmapContrast = i;
        this.limitFileSize = i2;
        this.limitRamSize = i3;
    }
}
