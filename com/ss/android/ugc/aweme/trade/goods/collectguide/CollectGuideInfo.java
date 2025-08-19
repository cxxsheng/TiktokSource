package com.ss.android.ugc.aweme.trade.goods.collectguide;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CollectGuideInfo {

    @SerializedName("guide_frequency_map")
    public final FrequencyInfo frequencyInfo;

    @SerializedName("guide_text")
    public final String guideText;

    @SerializedName("guide_type")
    public final int guideType;

    @SerializedName("poi_trigger_times")
    public final int poiTriggerTimes;

    @SerializedName("show_time")
    public final int showTime;

    public final CollectGuideInfo copy(int i, FrequencyInfo frequencyInfo, int i2, int i3, String str) {
        return new CollectGuideInfo(i, frequencyInfo, i2, i3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectGuideInfo)) {
            return false;
        }
        CollectGuideInfo collectGuideInfo = (CollectGuideInfo) obj;
        return this.guideType == collectGuideInfo.guideType && Intrinsics.areEqual(this.frequencyInfo, collectGuideInfo.frequencyInfo) && this.showTime == collectGuideInfo.showTime && this.poiTriggerTimes == collectGuideInfo.poiTriggerTimes && Intrinsics.areEqual(this.guideText, collectGuideInfo.guideText);
    }

    public int hashCode() {
        int i = this.guideType * 31;
        FrequencyInfo frequencyInfo = this.frequencyInfo;
        int iHashCode = (((((i + (frequencyInfo == null ? 0 : frequencyInfo.hashCode())) * 31) + this.showTime) * 31) + this.poiTriggerTimes) * 31;
        String str = this.guideText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectGuideInfo(guideType=");
        sb.append(this.guideType);
        sb.append(", frequencyInfo=");
        sb.append(this.frequencyInfo);
        sb.append(", showTime=");
        sb.append(this.showTime);
        sb.append(", poiTriggerTimes=");
        sb.append(this.poiTriggerTimes);
        sb.append(", guideText=");
        sb.append(this.guideText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FrequencyInfo getFrequencyInfo() {
        return this.frequencyInfo;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public final int getGuideType() {
        return this.guideType;
    }

    public final int getPoiTriggerTimes() {
        return this.poiTriggerTimes;
    }

    public final int getShowTime() {
        return this.showTime;
    }

    public CollectGuideInfo() {
        this(0, null, 15, 3, "看了又看？先添加收藏吧");
    }

    public CollectGuideInfo(int i, FrequencyInfo frequencyInfo, int i2, int i3, String str) {
        this.guideType = i;
        this.frequencyInfo = frequencyInfo;
        this.showTime = i2;
        this.poiTriggerTimes = i3;
        this.guideText = str;
    }
}
