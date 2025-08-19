package com.ss.android.ugc.aweme.property;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class ToolsPreloadConfigModel {

    @SerializedName("delay_init_vesdk")
    public boolean delayInitVESDK;

    @SerializedName("enable_gesture_nita_view")
    public boolean enableGestureNitaView;

    @SerializedName("enable_item_nita_view")
    public boolean enableItemNitaView;

    @SerializedName("enable_main_nita_view")
    public boolean enableMainNitaView;

    @SerializedName("preload_nita_view")
    public boolean preloadNitaView;

    @SerializedName("preload_vesdk")
    public boolean preloadVESDK;

    @SerializedName("shrink_preload_vesdk")
    public int shrinkPreloadVESDK = -1;

    @SerializedName("union_config")
    public int unionConfig = -1;

    @SerializedName("high_level_config")
    public int highLevelConfig = -1;

    @SerializedName("middle_level_config")
    public int middleLevelConfig = -1;

    @SerializedName("low_level_config")
    public int lowLevelConfig = -1;

    @SerializedName("no_use_level_config")
    public int noUseLevelConfig = -1;

    @SerializedName("no_data_config")
    public int noDataConfig = -1;

    public Class getGsonSetClass() {
        return ToolsPreloadConfigModel.class;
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
            case -1940070027:
                if (str.equals("preload_vesdk")) {
                    this.preloadVESDK = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1843645753:
                if (str.equals("middle_level_config")) {
                    this.middleLevelConfig = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1809044378:
                if (str.equals("preload_nita_view")) {
                    this.preloadNitaView = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -855038164:
                if (str.equals("enable_item_nita_view")) {
                    this.enableItemNitaView = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -678416685:
                if (str.equals("no_use_level_config")) {
                    this.noUseLevelConfig = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -649797654:
                if (str.equals("enable_gesture_nita_view")) {
                    this.enableGestureNitaView = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -635865240:
                if (str.equals("low_level_config")) {
                    this.lowLevelConfig = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -399093767:
                if (str.equals("no_data_config")) {
                    this.noDataConfig = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -307121486:
                if (str.equals("union_config")) {
                    this.unionConfig = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -276042790:
                if (str.equals("high_level_config")) {
                    this.highLevelConfig = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 312161727:
                if (str.equals("shrink_preload_vesdk")) {
                    this.shrinkPreloadVESDK = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1100469112:
                if (str.equals("delay_init_vesdk")) {
                    this.delayInitVESDK = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1416763986:
                if (str.equals("enable_main_nita_view")) {
                    this.enableMainNitaView = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public final boolean getDelayInitVESDK() {
        return this.delayInitVESDK;
    }

    public final boolean getEnableGestureNitaView() {
        return this.enableGestureNitaView;
    }

    public final boolean getEnableItemNitaView() {
        return this.enableItemNitaView;
    }

    public final boolean getEnableMainNitaView() {
        return this.enableMainNitaView;
    }

    public final int getHighLevelConfig() {
        return this.highLevelConfig;
    }

    public final int getLowLevelConfig() {
        return this.lowLevelConfig;
    }

    public final int getMiddleLevelConfig() {
        return this.middleLevelConfig;
    }

    public final int getNoDataConfig() {
        return this.noDataConfig;
    }

    public final int getNoUseLevelConfig() {
        return this.noUseLevelConfig;
    }

    public final boolean getPreloadNitaView() {
        return this.preloadNitaView;
    }

    public final boolean getPreloadVESDK() {
        return this.preloadVESDK;
    }

    public final int getShrinkPreloadVESDK() {
        return this.shrinkPreloadVESDK;
    }

    public final int getUnionConfig() {
        return this.unionConfig;
    }

    public final void setDelayInitVESDK(boolean z) {
        this.delayInitVESDK = z;
    }

    public final void setEnableGestureNitaView(boolean z) {
        this.enableGestureNitaView = z;
    }

    public final void setEnableItemNitaView(boolean z) {
        this.enableItemNitaView = z;
    }

    public final void setEnableMainNitaView(boolean z) {
        this.enableMainNitaView = z;
    }

    public final void setHighLevelConfig(int i) {
        this.highLevelConfig = i;
    }

    public final void setLowLevelConfig(int i) {
        this.lowLevelConfig = i;
    }

    public final void setMiddleLevelConfig(int i) {
        this.middleLevelConfig = i;
    }

    public final void setNoDataConfig(int i) {
        this.noDataConfig = i;
    }

    public final void setNoUseLevelConfig(int i) {
        this.noUseLevelConfig = i;
    }

    public final void setPreloadNitaView(boolean z) {
        this.preloadNitaView = z;
    }

    public final void setPreloadVESDK(boolean z) {
        this.preloadVESDK = z;
    }

    public final void setShrinkPreloadVESDK(int i) {
        this.shrinkPreloadVESDK = i;
    }

    public final void setUnionConfig(int i) {
        this.unionConfig = i;
    }
}
