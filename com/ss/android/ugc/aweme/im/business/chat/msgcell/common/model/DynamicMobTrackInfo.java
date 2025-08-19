package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DynamicMobTrackInfo {

    @SerializedName("on_click")
    public DynamicTrackClickEvent customizedClickInfo;

    @SerializedName("common_mob_params")
    public Map<String, String> customizedCommonInfo;

    @SerializedName("on_show")
    public DynamicTrackShowEvent customizedShowInfo;

    public final DynamicMobTrackInfo copy(Map<String, String> map, DynamicTrackShowEvent dynamicTrackShowEvent, DynamicTrackClickEvent dynamicTrackClickEvent) {
        return new DynamicMobTrackInfo(map, dynamicTrackShowEvent, dynamicTrackClickEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicMobTrackInfo)) {
            return false;
        }
        DynamicMobTrackInfo dynamicMobTrackInfo = (DynamicMobTrackInfo) obj;
        return Intrinsics.areEqual(this.customizedCommonInfo, dynamicMobTrackInfo.customizedCommonInfo) && Intrinsics.areEqual(this.customizedShowInfo, dynamicMobTrackInfo.customizedShowInfo) && Intrinsics.areEqual(this.customizedClickInfo, dynamicMobTrackInfo.customizedClickInfo);
    }

    public int hashCode() {
        Map<String, String> map = this.customizedCommonInfo;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        DynamicTrackShowEvent dynamicTrackShowEvent = this.customizedShowInfo;
        int iHashCode2 = (iHashCode + (dynamicTrackShowEvent == null ? 0 : dynamicTrackShowEvent.hashCode())) * 31;
        DynamicTrackClickEvent dynamicTrackClickEvent = this.customizedClickInfo;
        return iHashCode2 + (dynamicTrackClickEvent != null ? dynamicTrackClickEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicMobTrackInfo(customizedCommonInfo=");
        sb.append(this.customizedCommonInfo);
        sb.append(", customizedShowInfo=");
        sb.append(this.customizedShowInfo);
        sb.append(", customizedClickInfo=");
        sb.append(this.customizedClickInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DynamicTrackClickEvent getCustomizedClickInfo() {
        return this.customizedClickInfo;
    }

    public final Map<String, String> getCustomizedCommonInfo() {
        return this.customizedCommonInfo;
    }

    public final DynamicTrackShowEvent getCustomizedShowInfo() {
        return this.customizedShowInfo;
    }

    public DynamicMobTrackInfo() {
        this(null, null, null);
    }

    public final void setCustomizedClickInfo(DynamicTrackClickEvent dynamicTrackClickEvent) {
        this.customizedClickInfo = dynamicTrackClickEvent;
    }

    public final void setCustomizedCommonInfo(Map<String, String> map) {
        this.customizedCommonInfo = map;
    }

    public final void setCustomizedShowInfo(DynamicTrackShowEvent dynamicTrackShowEvent) {
        this.customizedShowInfo = dynamicTrackShowEvent;
    }

    public DynamicMobTrackInfo(Map<String, String> map, DynamicTrackShowEvent dynamicTrackShowEvent, DynamicTrackClickEvent dynamicTrackClickEvent) {
        this.customizedCommonInfo = map;
        this.customizedShowInfo = dynamicTrackShowEvent;
        this.customizedClickInfo = dynamicTrackClickEvent;
    }
}
