package com.ss.android.ugc.aweme.feed.model.nearby;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPoiThemeRankCardData implements Serializable {

    @SerializedName("poi_list")
    public final List<PoiThemeRankItemStruct> poiList;

    @SerializedName("rank_city_code")
    public final String rankCityCode;

    @SerializedName("rank_city_name")
    public final String rankCityName;

    @SerializedName("rank_code")
    public final String rankCode;

    @SerializedName("rank_entry")
    public final NearbyPoiCommonEntryStruct rankEntry;

    @SerializedName("rank_id")
    public final String rankId;

    @SerializedName("rank_sub_title")
    public final String rankSubTitle;

    @SerializedName("rank_title")
    public final String rankTitle;

    @SerializedName("title_img")
    public final UrlModel titleImg;

    public final NearbyPoiThemeRankCardData copy(String str, String str2, String str3, String str4, String str5, NearbyPoiCommonEntryStruct nearbyPoiCommonEntryStruct, List<PoiThemeRankItemStruct> list, UrlModel urlModel, String str6) {
        return new NearbyPoiThemeRankCardData(str, str2, str3, str4, str5, nearbyPoiCommonEntryStruct, list, urlModel, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiThemeRankCardData)) {
            return false;
        }
        NearbyPoiThemeRankCardData nearbyPoiThemeRankCardData = (NearbyPoiThemeRankCardData) obj;
        return Intrinsics.areEqual(this.rankId, nearbyPoiThemeRankCardData.rankId) && Intrinsics.areEqual(this.rankTitle, nearbyPoiThemeRankCardData.rankTitle) && Intrinsics.areEqual(this.rankCode, nearbyPoiThemeRankCardData.rankCode) && Intrinsics.areEqual(this.rankSubTitle, nearbyPoiThemeRankCardData.rankSubTitle) && Intrinsics.areEqual(this.rankCityCode, nearbyPoiThemeRankCardData.rankCityCode) && Intrinsics.areEqual(this.rankEntry, nearbyPoiThemeRankCardData.rankEntry) && Intrinsics.areEqual(this.poiList, nearbyPoiThemeRankCardData.poiList) && Intrinsics.areEqual(this.titleImg, nearbyPoiThemeRankCardData.titleImg) && Intrinsics.areEqual(this.rankCityName, nearbyPoiThemeRankCardData.rankCityName);
    }

    public int hashCode() {
        String str = this.rankId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rankTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rankCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rankSubTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rankCityCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        NearbyPoiCommonEntryStruct nearbyPoiCommonEntryStruct = this.rankEntry;
        int iHashCode6 = (iHashCode5 + (nearbyPoiCommonEntryStruct == null ? 0 : nearbyPoiCommonEntryStruct.hashCode())) * 31;
        List<PoiThemeRankItemStruct> list = this.poiList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        UrlModel urlModel = this.titleImg;
        int iHashCode8 = (iHashCode7 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str6 = this.rankCityName;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiThemeRankCardData(rankId=");
        sb.append(this.rankId);
        sb.append(", rankTitle=");
        sb.append(this.rankTitle);
        sb.append(", rankCode=");
        sb.append(this.rankCode);
        sb.append(", rankSubTitle=");
        sb.append(this.rankSubTitle);
        sb.append(", rankCityCode=");
        sb.append(this.rankCityCode);
        sb.append(", rankEntry=");
        sb.append(this.rankEntry);
        sb.append(", poiList=");
        sb.append(this.poiList);
        sb.append(", titleImg=");
        sb.append(this.titleImg);
        sb.append(", rankCityName=");
        sb.append(this.rankCityName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PoiThemeRankItemStruct> getPoiList() {
        return this.poiList;
    }

    public final String getRankCityCode() {
        return this.rankCityCode;
    }

    public final String getRankCityName() {
        return this.rankCityName;
    }

    public final String getRankCode() {
        return this.rankCode;
    }

    public final NearbyPoiCommonEntryStruct getRankEntry() {
        return this.rankEntry;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final String getRankSubTitle() {
        return this.rankSubTitle;
    }

    public final String getRankTitle() {
        return this.rankTitle;
    }

    public final UrlModel getTitleImg() {
        return this.titleImg;
    }

    public NearbyPoiThemeRankCardData() {
        this("", "", "", "", "", null, null, null, null);
    }

    public NearbyPoiThemeRankCardData(String str, String str2, String str3, String str4, String str5, NearbyPoiCommonEntryStruct nearbyPoiCommonEntryStruct, List<PoiThemeRankItemStruct> list, UrlModel urlModel, String str6) {
        this.rankId = str;
        this.rankTitle = str2;
        this.rankCode = str3;
        this.rankSubTitle = str4;
        this.rankCityCode = str5;
        this.rankEntry = nearbyPoiCommonEntryStruct;
        this.poiList = list;
        this.titleImg = urlModel;
        this.rankCityName = str6;
    }
}
