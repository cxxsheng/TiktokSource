package com.ss.android.ugc.aweme.bizmodule.common.innerpush.model;

import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponInnerPushStruct {

    @SerializedName("action")
    public final Action action;

    @SerializedName("button")
    public final Button button;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("frequency_data")
    public final FrequencyInfo frequencyData;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("module_type")
    public final String moduleType;

    @SerializedName("tag_text")
    public final String tagText;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("top_banner_type")
    public final Integer topBannerType;

    @SerializedName("track_params")
    public final Map<String, String> trackParams;

    public final GrouponInnerPushStruct copy(String str, String str2, String str3, Integer num, String str4, Button button, Action action, FrequencyInfo frequencyInfo, Map<String, String> map, String str5) {
        return new GrouponInnerPushStruct(str, str2, str3, num, str4, button, action, frequencyInfo, map, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponInnerPushStruct)) {
            return false;
        }
        GrouponInnerPushStruct grouponInnerPushStruct = (GrouponInnerPushStruct) obj;
        return Intrinsics.areEqual(this.icon, grouponInnerPushStruct.icon) && Intrinsics.areEqual(this.title, grouponInnerPushStruct.title) && Intrinsics.areEqual(this.tagText, grouponInnerPushStruct.tagText) && Intrinsics.areEqual(this.topBannerType, grouponInnerPushStruct.topBannerType) && Intrinsics.areEqual(this.description, grouponInnerPushStruct.description) && Intrinsics.areEqual(this.button, grouponInnerPushStruct.button) && Intrinsics.areEqual(this.action, grouponInnerPushStruct.action) && Intrinsics.areEqual(this.frequencyData, grouponInnerPushStruct.frequencyData) && Intrinsics.areEqual(this.trackParams, grouponInnerPushStruct.trackParams) && Intrinsics.areEqual(this.moduleType, grouponInnerPushStruct.moduleType);
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tagText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.topBannerType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Button button = this.button;
        int iHashCode6 = (iHashCode5 + (button == null ? 0 : button.hashCode())) * 31;
        Action action = this.action;
        int iHashCode7 = (iHashCode6 + (action == null ? 0 : action.hashCode())) * 31;
        FrequencyInfo frequencyInfo = this.frequencyData;
        int iHashCode8 = (iHashCode7 + (frequencyInfo == null ? 0 : frequencyInfo.hashCode())) * 31;
        Map<String, String> map = this.trackParams;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.moduleType;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponInnerPushStruct(icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", tagText=");
        sb.append(this.tagText);
        sb.append(", topBannerType=");
        sb.append(this.topBannerType);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", frequencyData=");
        sb.append(this.frequencyData);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", moduleType=");
        sb.append(this.moduleType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final Button getButton() {
        return this.button;
    }

    public final String getDescription() {
        return this.description;
    }

    public final FrequencyInfo getFrequencyData() {
        return this.frequencyData;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTopBannerType() {
        return this.topBannerType;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public GrouponInnerPushStruct() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public GrouponInnerPushStruct(String str, String str2, String str3, Integer num, String str4, Button button, Action action, FrequencyInfo frequencyInfo, Map<String, String> map, String str5) {
        this.icon = str;
        this.title = str2;
        this.tagText = str3;
        this.topBannerType = num;
        this.description = str4;
        this.button = button;
        this.action = action;
        this.frequencyData = frequencyInfo;
        this.trackParams = map;
        this.moduleType = str5;
    }
}
