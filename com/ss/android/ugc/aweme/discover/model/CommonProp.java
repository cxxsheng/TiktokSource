package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CommonProp implements Serializable {

    @SerializedName("bg_config")
    public final BackgroundConfig backgroundConfig;

    @SerializedName("click_action")
    public final ClickAction clickAction;

    @SerializedName("log_info")
    public final Map<String, Object> logInfo;

    @SerializedName("region_info")
    public final RegionInfo regionInfo;

    public final CommonProp copy(ClickAction clickAction, BackgroundConfig backgroundConfig, Map<String, ? extends Object> map, RegionInfo regionInfo) {
        return new CommonProp(clickAction, backgroundConfig, map, regionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonProp)) {
            return false;
        }
        CommonProp commonProp = (CommonProp) obj;
        return Intrinsics.areEqual(this.clickAction, commonProp.clickAction) && Intrinsics.areEqual(this.backgroundConfig, commonProp.backgroundConfig) && Intrinsics.areEqual(this.logInfo, commonProp.logInfo) && Intrinsics.areEqual(this.regionInfo, commonProp.regionInfo);
    }

    public int hashCode() {
        ClickAction clickAction = this.clickAction;
        int iHashCode = (clickAction == null ? 0 : clickAction.hashCode()) * 31;
        BackgroundConfig backgroundConfig = this.backgroundConfig;
        int iHashCode2 = (iHashCode + (backgroundConfig == null ? 0 : backgroundConfig.hashCode())) * 31;
        Map<String, Object> map = this.logInfo;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        RegionInfo regionInfo = this.regionInfo;
        return iHashCode3 + (regionInfo != null ? regionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonProp(clickAction=");
        sb.append(this.clickAction);
        sb.append(", backgroundConfig=");
        sb.append(this.backgroundConfig);
        sb.append(", logInfo=");
        sb.append(this.logInfo);
        sb.append(", regionInfo=");
        sb.append(this.regionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackgroundConfig getBackgroundConfig() {
        return this.backgroundConfig;
    }

    public final ClickAction getClickAction() {
        return this.clickAction;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }

    public final RegionInfo getRegionInfo() {
        return this.regionInfo;
    }

    public CommonProp() {
        this(null, null, null, null);
    }

    public CommonProp(ClickAction clickAction, BackgroundConfig backgroundConfig, Map<String, ? extends Object> map, RegionInfo regionInfo) {
        this.clickAction = clickAction;
        this.backgroundConfig = backgroundConfig;
        this.logInfo = map;
        this.regionInfo = regionInfo;
    }
}
