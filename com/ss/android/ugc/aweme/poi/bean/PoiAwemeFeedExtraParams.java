package com.ss.android.ugc.aweme.poi.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveySourceType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiAwemeFeedExtraParams implements Serializable {

    @SerializedName("aweme_req")
    public PoiFeedAwemeReqStruct awemeReq;

    @SerializedName("business_discount_req")
    public PoiFeedBusinessDiscountReqStruct businessDiscountReq;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("dou_discount_id")
    public String douDiscountId;

    @SerializedName("dou_discount_req")
    public PoiFeedPoiRankReqStruct douDiscountReq;

    @SerializedName("enter_source")
    public String enterSource;

    @SerializedName("location_permission")
    public boolean locationPermission;

    @SerializedName("poi_detail_display_style")
    public int poiDetailDisplayStyle;

    @SerializedName("poi_rank_req")
    public PoiFeedPoiRankReqStruct poiRankReq;

    @SerializedName("server_control_quantity")
    public int serverControlQuantity;

    @SerializedName("survey_source_type")
    public int surveySourceType;

    @SerializedName("use_lynx_poi")
    public final Integer useLynxPoi;

    public final PoiFeedAwemeReqStruct getAwemeReq() {
        return this.awemeReq;
    }

    public final PoiFeedBusinessDiscountReqStruct getBusinessDiscountReq() {
        return this.businessDiscountReq;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getDouDiscountId() {
        return this.douDiscountId;
    }

    public final PoiFeedPoiRankReqStruct getDouDiscountReq() {
        return this.douDiscountReq;
    }

    public final String getEnterSource() {
        return this.enterSource;
    }

    public final boolean getLocationPermission() {
        return this.locationPermission;
    }

    public final int getPoiDetailDisplayStyle() {
        return this.poiDetailDisplayStyle;
    }

    public final PoiFeedPoiRankReqStruct getPoiRankReq() {
        return this.poiRankReq;
    }

    public final int getServerControlQuantity() {
        return this.serverControlQuantity;
    }

    public final int getSurveySourceType() {
        return this.surveySourceType;
    }

    public final Integer getUseLynxPoi() {
        return this.useLynxPoi;
    }

    public PoiAwemeFeedExtraParams() {
        this(SimpleLocationHelper.Companion.isLocationEnabled(), 0, "", null, null, null, "", null, "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0);
    }

    public final void setAwemeReq(PoiFeedAwemeReqStruct poiFeedAwemeReqStruct) {
        this.awemeReq = poiFeedAwemeReqStruct;
    }

    public final void setBusinessDiscountReq(PoiFeedBusinessDiscountReqStruct poiFeedBusinessDiscountReqStruct) {
        this.businessDiscountReq = poiFeedBusinessDiscountReqStruct;
    }

    public final void setCityCode(String str) {
        this.cityCode = str;
    }

    public final void setDouDiscountId(String str) {
        this.douDiscountId = str;
    }

    public final void setDouDiscountReq(PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct) {
        this.douDiscountReq = poiFeedPoiRankReqStruct;
    }

    public final void setLocationPermission(boolean z) {
        this.locationPermission = z;
    }

    public final void setPoiDetailDisplayStyle(int i) {
        this.poiDetailDisplayStyle = i;
    }

    public final void setPoiRankReq(PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct) {
        this.poiRankReq = poiFeedPoiRankReqStruct;
    }

    public final void setServerControlQuantity(int i) {
        this.serverControlQuantity = i;
    }

    public final void setSurveySourceType(int i) {
        this.surveySourceType = i;
    }

    public final void setEnterSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterSource = str;
    }

    public PoiAwemeFeedExtraParams(boolean z, Integer num, String str, PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct, PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct2, PoiFeedAwemeReqStruct poiFeedAwemeReqStruct, String str2, PoiFeedBusinessDiscountReqStruct poiFeedBusinessDiscountReqStruct, String enterSource, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        this.locationPermission = z;
        this.useLynxPoi = num;
        this.cityCode = str;
        this.poiRankReq = poiFeedPoiRankReqStruct;
        this.douDiscountReq = poiFeedPoiRankReqStruct2;
        this.awemeReq = poiFeedAwemeReqStruct;
        this.douDiscountId = str2;
        this.businessDiscountReq = poiFeedBusinessDiscountReqStruct;
        this.enterSource = enterSource;
        this.serverControlQuantity = i;
        this.surveySourceType = i2;
        this.poiDetailDisplayStyle = i3;
    }
}
