package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PanelItemStruct {

    @SerializedName("btm_d_code")
    public final String btmDCode;

    @SerializedName("desc")
    public final List<TagDesc> desc;

    @SerializedName("desc_expired_timestamp")
    public final long descExpiredTimestamp;

    @SerializedName("desc_track_params")
    public final Map<String, Object> descTrackParams;

    @SerializedName("entrance_config")
    public final List<EntranceConfig> entranceConfigList;

    @SerializedName("frequency_data")
    public final FrequencyInfo frequencyData;
    public boolean hasUndertaken;

    @SerializedName("jump_target_url")
    public final String jumpTargetUrl;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("short_title")
    public final String shortTitle;

    @SerializedName("show_name")
    public final String showName;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("track_params")
    public final Map<String, Object> trackParams;

    public final PanelItemStruct copy(String str, String str2, String str3, List<EntranceConfig> list, List<TagDesc> list2, long j, String str4, String str5, FrequencyInfo frequencyInfo, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str6) {
        return new PanelItemStruct(str, str2, str3, list, list2, j, str4, str5, frequencyInfo, map, map2, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelItemStruct)) {
            return false;
        }
        PanelItemStruct panelItemStruct = (PanelItemStruct) obj;
        return Intrinsics.areEqual(this.showName, panelItemStruct.showName) && Intrinsics.areEqual(this.title, panelItemStruct.title) && Intrinsics.areEqual(this.shortTitle, panelItemStruct.shortTitle) && Intrinsics.areEqual(this.entranceConfigList, panelItemStruct.entranceConfigList) && Intrinsics.areEqual(this.desc, panelItemStruct.desc) && this.descExpiredTimestamp == panelItemStruct.descExpiredTimestamp && Intrinsics.areEqual(this.jumpUrl, panelItemStruct.jumpUrl) && Intrinsics.areEqual(this.jumpTargetUrl, panelItemStruct.jumpTargetUrl) && Intrinsics.areEqual(this.frequencyData, panelItemStruct.frequencyData) && Intrinsics.areEqual(this.trackParams, panelItemStruct.trackParams) && Intrinsics.areEqual(this.descTrackParams, panelItemStruct.descTrackParams) && Intrinsics.areEqual(this.btmDCode, panelItemStruct.btmDCode);
    }

    public int hashCode() {
        String str = this.showName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shortTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<EntranceConfig> list = this.entranceConfigList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<TagDesc> list2 = this.desc;
        int iHashCode5 = list2 == null ? 0 : list2.hashCode();
        long j = this.descExpiredTimestamp;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.jumpUrl;
        int iHashCode6 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.jumpTargetUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        FrequencyInfo frequencyInfo = this.frequencyData;
        int iHashCode8 = (iHashCode7 + (frequencyInfo == null ? 0 : frequencyInfo.hashCode())) * 31;
        Map<String, Object> map = this.trackParams;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.descTrackParams;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str6 = this.btmDCode;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "PanelItemStruct(showName=" + this.showName + ", title=" + this.title + ", shortTitle=" + this.shortTitle + ", entranceConfigList=" + this.entranceConfigList + ", desc=" + this.desc + ", descExpiredTimestamp=" + this.descExpiredTimestamp + ", jumpUrl=" + this.jumpUrl + ", jumpTargetUrl=" + this.jumpTargetUrl + ", frequencyData=" + this.frequencyData + ", trackParams=" + this.trackParams + ", descTrackParams=" + this.descTrackParams + ", btmDCode=" + this.btmDCode + ')';
    }

    public final String getBtmDCode() {
        return this.btmDCode;
    }

    public final List<TagDesc> getDesc() {
        return this.desc;
    }

    public final long getDescExpiredTimestamp() {
        return this.descExpiredTimestamp;
    }

    public final Map<String, Object> getDescTrackParams() {
        return this.descTrackParams;
    }

    public final List<EntranceConfig> getEntranceConfigList() {
        return this.entranceConfigList;
    }

    public final FrequencyInfo getFrequencyData() {
        return this.frequencyData;
    }

    public final boolean getHasUndertaken() {
        return this.hasUndertaken;
    }

    public final String getJumpTargetUrl() {
        return this.jumpTargetUrl;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getShortTitle() {
        return this.shortTitle;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public final boolean needJumpUndertake() {
        List<TagDesc> validDesc = getValidDesc();
        if (validDesc == null || validDesc.isEmpty()) {
            return false;
        }
        return true;
    }

    public PanelItemStruct() {
        this(null, "", null, CollectionsKt__CollectionsKt.emptyList(), null, 0L, null, null, null, null, null, null);
    }

    public final List<TagDesc> getValidDesc() {
        if (this.hasUndertaken || this.desc == null) {
            return null;
        }
        long j = this.descExpiredTimestamp;
        if (j > 0 && j * 1000 <= System.currentTimeMillis()) {
            return null;
        }
        return this.desc;
    }

    public final void setHasUndertaken(boolean z) {
        this.hasUndertaken = z;
    }

    public PanelItemStruct(String str, String str2, String str3, List<EntranceConfig> list, List<TagDesc> list2, long j, String str4, String str5, FrequencyInfo frequencyInfo, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str6) {
        this.showName = str;
        this.title = str2;
        this.shortTitle = str3;
        this.entranceConfigList = list;
        this.desc = list2;
        this.descExpiredTimestamp = j;
        this.jumpUrl = str4;
        this.jumpTargetUrl = str5;
        this.frequencyData = frequencyInfo;
        this.trackParams = map;
        this.descTrackParams = map2;
        this.btmDCode = str6;
    }
}
