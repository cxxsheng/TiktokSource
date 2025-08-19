package com.bytedance.livesdk.impl.liveentrance;

import X.C02TQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveEntranceConfig implements Serializable {

    @SerializedName("live_icon_dynamic_type")
    public int dynamicType;

    @SerializedName("height")
    public int height;

    @SerializedName("is_show_background")
    public boolean isShowBackground;

    @SerializedName("live_icon_url")
    public String liveIconUrl;

    @SerializedName("width")
    public int width;

    public final LiveEntranceConfig copy(int i, String str, boolean z, int i2, int i3) {
        return new LiveEntranceConfig(i, str, z, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveEntranceConfig)) {
            return false;
        }
        LiveEntranceConfig liveEntranceConfig = (LiveEntranceConfig) obj;
        return this.dynamicType == liveEntranceConfig.dynamicType && Intrinsics.areEqual(this.liveIconUrl, liveEntranceConfig.liveIconUrl) && this.isShowBackground == liveEntranceConfig.isShowBackground && this.width == liveEntranceConfig.width && this.height == liveEntranceConfig.height;
    }

    public Class getGsonSetClass() {
        return LiveEntranceConfig.class;
    }

    public int hashCode() {
        int i = this.dynamicType * 31;
        String str = this.liveIconUrl;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isShowBackground ? 1231 : 1237)) * 31) + this.width) * 31) + this.height;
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
            case -1597321573:
                if (str.equals("is_show_background")) {
                    this.isShowBackground = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1560930660:
                if (str.equals("live_icon_url")) {
                    this.liveIconUrl = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    this.height = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1075255123:
                if (str.equals("live_icon_dynamic_type")) {
                    this.dynamicType = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    this.width = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEntranceConfig(dynamicType=");
        sb.append(this.dynamicType);
        sb.append(", liveIconUrl=");
        sb.append(this.liveIconUrl);
        sb.append(", isShowBackground=");
        sb.append(this.isShowBackground);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDynamicType() {
        return this.dynamicType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getLiveIconUrl() {
        return this.liveIconUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isShowBackground() {
        return this.isShowBackground;
    }

    public LiveEntranceConfig() {
        this(0, null, false, 0, 0);
    }

    public final void setDynamicType(int i) {
        this.dynamicType = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setLiveIconUrl(String str) {
        this.liveIconUrl = str;
    }

    public final void setShowBackground(boolean z) {
        this.isShowBackground = z;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public LiveEntranceConfig(int i, String str, boolean z, int i2, int i3) {
        this.dynamicType = i;
        this.liveIconUrl = str;
        this.isShowBackground = z;
        this.width = i2;
        this.height = i3;
    }
}
