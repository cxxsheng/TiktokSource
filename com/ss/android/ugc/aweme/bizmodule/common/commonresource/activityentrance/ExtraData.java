package com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ExtraData {

    @SerializedName("dynamic")
    public final EntranceDynamicData dynamicData;

    @SerializedName("entrance_name")
    public final String entranceName;

    @SerializedName("freq_rule_config")
    public final List<FrequencyData> freqRuleConfig;

    @SerializedName("entrance_remove_time")
    public final Long removeTime;

    @SerializedName("static_image")
    public final UrlModel staticImage;

    @SerializedName("track_param")
    public final Map<Object, Object> trackParam;

    @SerializedName("use_dynamic")
    public final Integer useDynamic;

    public final ExtraData copy(String str, UrlModel staticImage, Integer num, EntranceDynamicData entranceDynamicData, Long l, Map<Object, ? extends Object> map, List<FrequencyData> list) {
        Intrinsics.checkNotNullParameter(staticImage, "staticImage");
        return new ExtraData(str, staticImage, num, entranceDynamicData, l, map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraData)) {
            return false;
        }
        ExtraData extraData = (ExtraData) obj;
        return Intrinsics.areEqual(this.entranceName, extraData.entranceName) && Intrinsics.areEqual(this.staticImage, extraData.staticImage) && Intrinsics.areEqual(this.useDynamic, extraData.useDynamic) && Intrinsics.areEqual(this.dynamicData, extraData.dynamicData) && Intrinsics.areEqual(this.removeTime, extraData.removeTime) && Intrinsics.areEqual(this.trackParam, extraData.trackParam) && Intrinsics.areEqual(this.freqRuleConfig, extraData.freqRuleConfig);
    }

    public int hashCode() {
        String str = this.entranceName;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.staticImage.hashCode()) * 31;
        Integer num = this.useDynamic;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        EntranceDynamicData entranceDynamicData = this.dynamicData;
        int iHashCode3 = (iHashCode2 + (entranceDynamicData == null ? 0 : entranceDynamicData.hashCode())) * 31;
        Long l = this.removeTime;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Map<Object, Object> map = this.trackParam;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        List<FrequencyData> list = this.freqRuleConfig;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraData(entranceName=");
        sb.append(this.entranceName);
        sb.append(", staticImage=");
        sb.append(this.staticImage);
        sb.append(", useDynamic=");
        sb.append(this.useDynamic);
        sb.append(", dynamicData=");
        sb.append(this.dynamicData);
        sb.append(", removeTime=");
        sb.append(this.removeTime);
        sb.append(", trackParam=");
        sb.append(this.trackParam);
        sb.append(", freqRuleConfig=");
        sb.append(this.freqRuleConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EntranceDynamicData getDynamicData() {
        return this.dynamicData;
    }

    public final String getEntranceName() {
        return this.entranceName;
    }

    public final List<FrequencyData> getFreqRuleConfig() {
        return this.freqRuleConfig;
    }

    public final Long getRemoveTime() {
        return this.removeTime;
    }

    public final UrlModel getStaticImage() {
        return this.staticImage;
    }

    public final Map<Object, Object> getTrackParam() {
        return this.trackParam;
    }

    public final Integer getUseDynamic() {
        return this.useDynamic;
    }

    public ExtraData(String str, UrlModel staticImage, Integer num, EntranceDynamicData entranceDynamicData, Long l, Map<Object, ? extends Object> map, List<FrequencyData> list) {
        Intrinsics.checkNotNullParameter(staticImage, "staticImage");
        this.entranceName = str;
        this.staticImage = staticImage;
        this.useDynamic = num;
        this.dynamicData = entranceDynamicData;
        this.removeTime = l;
        this.trackParam = map;
        this.freqRuleConfig = list;
    }
}
