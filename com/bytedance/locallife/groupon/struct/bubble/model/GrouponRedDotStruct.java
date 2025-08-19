package com.bytedance.locallife.groupon.struct.bubble.model;

import com.bytedance.locallife.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponRedDotStruct {
    public boolean dotHasClick;

    @SerializedName("dot_text")
    public final String dotText;

    @SerializedName("frequency_data")
    public final FrequencyInfo frequencyData;
    public boolean isShowing;

    @SerializedName("jump_target_url")
    public final String jumpUrl;

    @SerializedName("track_params")
    public final Map<String, Object> trackParams;

    public final GrouponRedDotStruct copy(String str, String str2, Map<String, ? extends Object> map, FrequencyInfo frequencyInfo) {
        return new GrouponRedDotStruct(str, str2, map, frequencyInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponRedDotStruct)) {
            return false;
        }
        GrouponRedDotStruct grouponRedDotStruct = (GrouponRedDotStruct) obj;
        return Intrinsics.areEqual(this.dotText, grouponRedDotStruct.dotText) && Intrinsics.areEqual(this.jumpUrl, grouponRedDotStruct.jumpUrl) && Intrinsics.areEqual(this.trackParams, grouponRedDotStruct.trackParams) && Intrinsics.areEqual(this.frequencyData, grouponRedDotStruct.frequencyData);
    }

    public int hashCode() {
        String str = this.dotText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.trackParams;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        FrequencyInfo frequencyInfo = this.frequencyData;
        return iHashCode3 + (frequencyInfo != null ? frequencyInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponRedDotStruct(dotText=");
        sb.append(this.dotText);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", frequencyData=");
        sb.append(this.frequencyData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDotHasClick() {
        return this.dotHasClick;
    }

    public final String getDotText() {
        return this.dotText;
    }

    public final FrequencyInfo getFrequencyData() {
        return this.frequencyData;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public GrouponRedDotStruct() {
        this("", null, null, null);
    }

    public final void setDotHasClick(boolean z) {
        this.dotHasClick = z;
    }

    public final void setShowing(boolean z) {
        this.isShowing = z;
    }

    public GrouponRedDotStruct(String str, String str2, Map<String, ? extends Object> map, FrequencyInfo frequencyInfo) {
        this.dotText = str;
        this.jumpUrl = str2;
        this.trackParams = map;
        this.frequencyData = frequencyInfo;
    }
}
