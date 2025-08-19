package com.ss.android.ugc.aweme.poi.search;

import X.InterfaceC20831016Wr;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SearchPoiLynxParams implements Serializable {
    public final String activityId;
    public final String anchorAddMethod;
    public final Map<String, Object> autoOpenParams;
    public final String awemeId;
    public final String candidateLoc;
    public final String challengeIds;
    public final String contentType;
    public final String cpsInfo;
    public final String creationId;
    public final String currentPoiId;
    public final boolean enableGlobalSearch;
    public final boolean enablePrefetch;
    public final String enterFrom;
    public final String enterMethod;
    public final String isCancelTagAddPoi;
    public final boolean isOverSea;
    public String latitude;
    public final String life_scene;
    public String longitude;
    public final boolean permissionReady;
    public final String poiActivity;
    public final String poiContentExtra;
    public final String poiPublishTitleRawData;
    public final Map<Object, Object> publishInfo;
    public final String recommendPoiId;
    public final boolean recommendReady;
    public final String search_extra;
    public final String shootWay;
    public final boolean showSpuTab;
    public final String spuTabSchema;
    public final Integer tabId;
    public final String topIdsByVideo;
    public final InterfaceC20831016Wr updateCallBack;
    public final AnchorPostRole userType;

    public final SearchPoiLynxParams copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, AnchorPostRole anchorPostRole, String str14, String str15, String str16, String str17, String str18, boolean z6, String str19, Map<Object, Object> map, InterfaceC20831016Wr interfaceC20831016Wr, String str20, String str21, String str22, Map<String, Object> map2, String str23) {
        return new SearchPoiLynxParams(z, z2, z3, z4, z5, str, str2, str3, str4, str5, str6, str7, num, str8, str9, str10, str11, str12, str13, anchorPostRole, str14, str15, str16, str17, str18, z6, str19, map, interfaceC20831016Wr, str20, str21, str22, map2, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchPoiLynxParams)) {
            return false;
        }
        SearchPoiLynxParams searchPoiLynxParams = (SearchPoiLynxParams) obj;
        return this.enableGlobalSearch == searchPoiLynxParams.enableGlobalSearch && this.enablePrefetch == searchPoiLynxParams.enablePrefetch && this.isOverSea == searchPoiLynxParams.isOverSea && this.recommendReady == searchPoiLynxParams.recommendReady && this.permissionReady == searchPoiLynxParams.permissionReady && Intrinsics.areEqual(this.shootWay, searchPoiLynxParams.shootWay) && Intrinsics.areEqual(this.creationId, searchPoiLynxParams.creationId) && Intrinsics.areEqual(this.contentType, searchPoiLynxParams.contentType) && Intrinsics.areEqual(this.topIdsByVideo, searchPoiLynxParams.topIdsByVideo) && Intrinsics.areEqual(this.candidateLoc, searchPoiLynxParams.candidateLoc) && Intrinsics.areEqual(this.currentPoiId, searchPoiLynxParams.currentPoiId) && Intrinsics.areEqual(this.recommendPoiId, searchPoiLynxParams.recommendPoiId) && Intrinsics.areEqual(this.tabId, searchPoiLynxParams.tabId) && Intrinsics.areEqual(this.cpsInfo, searchPoiLynxParams.cpsInfo) && Intrinsics.areEqual(this.poiContentExtra, searchPoiLynxParams.poiContentExtra) && Intrinsics.areEqual(this.poiActivity, searchPoiLynxParams.poiActivity) && Intrinsics.areEqual(this.activityId, searchPoiLynxParams.activityId) && Intrinsics.areEqual(this.latitude, searchPoiLynxParams.latitude) && Intrinsics.areEqual(this.longitude, searchPoiLynxParams.longitude) && this.userType == searchPoiLynxParams.userType && Intrinsics.areEqual(this.search_extra, searchPoiLynxParams.search_extra) && Intrinsics.areEqual(this.awemeId, searchPoiLynxParams.awemeId) && Intrinsics.areEqual(this.life_scene, searchPoiLynxParams.life_scene) && Intrinsics.areEqual(this.challengeIds, searchPoiLynxParams.challengeIds) && Intrinsics.areEqual(this.poiPublishTitleRawData, searchPoiLynxParams.poiPublishTitleRawData) && this.showSpuTab == searchPoiLynxParams.showSpuTab && Intrinsics.areEqual(this.spuTabSchema, searchPoiLynxParams.spuTabSchema) && Intrinsics.areEqual(this.publishInfo, searchPoiLynxParams.publishInfo) && Intrinsics.areEqual(this.updateCallBack, searchPoiLynxParams.updateCallBack) && Intrinsics.areEqual(this.enterMethod, searchPoiLynxParams.enterMethod) && Intrinsics.areEqual(this.enterFrom, searchPoiLynxParams.enterFrom) && Intrinsics.areEqual(this.anchorAddMethod, searchPoiLynxParams.anchorAddMethod) && Intrinsics.areEqual(this.autoOpenParams, searchPoiLynxParams.autoOpenParams) && Intrinsics.areEqual(this.isCancelTagAddPoi, searchPoiLynxParams.isCancelTagAddPoi);
    }

    public int hashCode() {
        int i = (((((((((this.enableGlobalSearch ? 1231 : 1237) * 31) + (this.enablePrefetch ? 1231 : 1237)) * 31) + (this.isOverSea ? 1231 : 1237)) * 31) + (this.recommendReady ? 1231 : 1237)) * 31) + (this.permissionReady ? 1231 : 1237)) * 31;
        String str = this.shootWay;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.creationId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.topIdsByVideo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.candidateLoc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.currentPoiId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.recommendPoiId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.tabId;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.cpsInfo;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.poiContentExtra;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.poiActivity;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.activityId;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.latitude;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.longitude;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        AnchorPostRole anchorPostRole = this.userType;
        int iHashCode15 = (iHashCode14 + (anchorPostRole == null ? 0 : anchorPostRole.hashCode())) * 31;
        String str14 = this.search_extra;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.awemeId;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.life_scene;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.challengeIds;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.poiPublishTitleRawData;
        int iHashCode20 = (((iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31) + (this.showSpuTab ? 1231 : 1237)) * 31;
        String str19 = this.spuTabSchema;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Map<Object, Object> map = this.publishInfo;
        int iHashCode22 = (iHashCode21 + (map == null ? 0 : map.hashCode())) * 31;
        InterfaceC20831016Wr interfaceC20831016Wr = this.updateCallBack;
        int iHashCode23 = (iHashCode22 + (interfaceC20831016Wr == null ? 0 : interfaceC20831016Wr.hashCode())) * 31;
        String str20 = this.enterMethod;
        int iHashCode24 = (iHashCode23 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.enterFrom;
        int iHashCode25 = (iHashCode24 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.anchorAddMethod;
        int iHashCode26 = (iHashCode25 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Map<String, Object> map2 = this.autoOpenParams;
        int iHashCode27 = (iHashCode26 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str23 = this.isCancelTagAddPoi;
        return iHashCode27 + (str23 != null ? str23.hashCode() : 0);
    }

    public String toString() {
        return "SearchPoiLynxParams(enableGlobalSearch=" + this.enableGlobalSearch + ", enablePrefetch=" + this.enablePrefetch + ", isOverSea=" + this.isOverSea + ", recommendReady=" + this.recommendReady + ", permissionReady=" + this.permissionReady + ", shootWay=" + this.shootWay + ", creationId=" + this.creationId + ", contentType=" + this.contentType + ", topIdsByVideo=" + this.topIdsByVideo + ", candidateLoc=" + this.candidateLoc + ", currentPoiId=" + this.currentPoiId + ", recommendPoiId=" + this.recommendPoiId + ", tabId=" + this.tabId + ", cpsInfo=" + this.cpsInfo + ", poiContentExtra=" + this.poiContentExtra + ", poiActivity=" + this.poiActivity + ", activityId=" + this.activityId + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", userType=" + this.userType + ", search_extra=" + this.search_extra + ", awemeId=" + this.awemeId + ", life_scene=" + this.life_scene + ", challengeIds=" + this.challengeIds + ", poiPublishTitleRawData=" + this.poiPublishTitleRawData + ", showSpuTab=" + this.showSpuTab + ", spuTabSchema=" + this.spuTabSchema + ", publishInfo=" + this.publishInfo + ", updateCallBack=" + this.updateCallBack + ", enterMethod=" + this.enterMethod + ", enterFrom=" + this.enterFrom + ", anchorAddMethod=" + this.anchorAddMethod + ", autoOpenParams=" + this.autoOpenParams + ", isCancelTagAddPoi=" + this.isCancelTagAddPoi + ')';
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAnchorAddMethod() {
        return this.anchorAddMethod;
    }

    public final Map<String, Object> getAutoOpenParams() {
        return this.autoOpenParams;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCandidateLoc() {
        return this.candidateLoc;
    }

    public final String getChallengeIds() {
        return this.challengeIds;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCpsInfo() {
        return this.cpsInfo;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getCurrentPoiId() {
        return this.currentPoiId;
    }

    public final boolean getEnableGlobalSearch() {
        return this.enableGlobalSearch;
    }

    public final boolean getEnablePrefetch() {
        return this.enablePrefetch;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLife_scene() {
        return this.life_scene;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final boolean getPermissionReady() {
        return this.permissionReady;
    }

    public final String getPoiActivity() {
        return this.poiActivity;
    }

    public final String getPoiContentExtra() {
        return this.poiContentExtra;
    }

    public final String getPoiPublishTitleRawData() {
        return this.poiPublishTitleRawData;
    }

    public final Map<Object, Object> getPublishInfo() {
        return this.publishInfo;
    }

    public final String getRecommendPoiId() {
        return this.recommendPoiId;
    }

    public final boolean getRecommendReady() {
        return this.recommendReady;
    }

    public final String getSearch_extra() {
        return this.search_extra;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShowSpuTab() {
        return this.showSpuTab;
    }

    public final String getSpuTabSchema() {
        return this.spuTabSchema;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final String getTopIdsByVideo() {
        return this.topIdsByVideo;
    }

    public final InterfaceC20831016Wr getUpdateCallBack() {
        return this.updateCallBack;
    }

    public final AnchorPostRole getUserType() {
        return this.userType;
    }

    public final String isCancelTagAddPoi() {
        return this.isCancelTagAddPoi;
    }

    public final boolean isOverSea() {
        return this.isOverSea;
    }

    public final void setLatitude(String str) {
        this.latitude = str;
    }

    public final void setLongitude(String str) {
        this.longitude = str;
    }

    public SearchPoiLynxParams(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, AnchorPostRole anchorPostRole, String str14, String str15, String str16, String str17, String str18, boolean z6, String str19, Map<Object, Object> map, InterfaceC20831016Wr interfaceC20831016Wr, String str20, String str21, String str22, Map<String, Object> map2, String str23) {
        this.enableGlobalSearch = z;
        this.enablePrefetch = z2;
        this.isOverSea = z3;
        this.recommendReady = z4;
        this.permissionReady = z5;
        this.shootWay = str;
        this.creationId = str2;
        this.contentType = str3;
        this.topIdsByVideo = str4;
        this.candidateLoc = str5;
        this.currentPoiId = str6;
        this.recommendPoiId = str7;
        this.tabId = num;
        this.cpsInfo = str8;
        this.poiContentExtra = str9;
        this.poiActivity = str10;
        this.activityId = str11;
        this.latitude = str12;
        this.longitude = str13;
        this.userType = anchorPostRole;
        this.search_extra = str14;
        this.awemeId = str15;
        this.life_scene = str16;
        this.challengeIds = str17;
        this.poiPublishTitleRawData = str18;
        this.showSpuTab = z6;
        this.spuTabSchema = str19;
        this.publishInfo = map;
        this.updateCallBack = interfaceC20831016Wr;
        this.enterMethod = str20;
        this.enterFrom = str21;
        this.anchorAddMethod = str22;
        this.autoOpenParams = map2;
        this.isCancelTagAddPoi = str23;
    }
}
