package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class RoomDrawSchemaModel extends BaseSchemaModel {

    @SerializedName("relevant_category")
    public final Integer bottomBarType;

    @SerializedName("business_extra")
    public final String businessExtra;

    @SerializedName("channel_id")
    public final String channelId;

    @SerializedName("ecom_live_params")
    public final String ecomLiveParams;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("gift_id")
    public final String giftId;

    @SerializedName("hometown_city_code")
    public final String hometownCityCode;

    @SerializedName("intercept_from_linkmic")
    public final Integer interceptFromLinkmic;

    @SerializedName("is_first_req")
    public final String isFirstReq;

    @SerializedName("pop_type")
    public final String popType;

    @SerializedName("template_id")
    public final String pushTemplateId;

    @SerializedName("req_param")
    public final String reqParam;

    @SerializedName("source_key")
    public final String sourceKey;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("white_cate_first_level_tag_id")
    public final Long whiteFirstLevelTagId;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_room_draw";
    }

    public final Integer getBottomBarType() {
        return this.bottomBarType;
    }

    public final String getBusinessExtra() {
        return this.businessExtra;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getEcomLiveParams() {
        return this.ecomLiveParams;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getGiftId() {
        return this.giftId;
    }

    public final String getHometownCityCode() {
        return this.hometownCityCode;
    }

    public final Integer getInterceptFromLinkmic() {
        return this.interceptFromLinkmic;
    }

    public final String getPopType() {
        return this.popType;
    }

    public final String getPushTemplateId() {
        return this.pushTemplateId;
    }

    public final String getReqParam() {
        return this.reqParam;
    }

    public final String getSourceKey() {
        return this.sourceKey;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final Long getWhiteFirstLevelTagId() {
        return this.whiteFirstLevelTagId;
    }

    public final String isFirstReq() {
        return this.isFirstReq;
    }

    public RoomDrawSchemaModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, Long l, String str11, Integer num2, String str12, String str13) {
        this.enterFromMerge = str;
        this.enterMethod = str2;
        this.giftId = str3;
        this.popType = str4;
        this.channelId = str5;
        this.businessExtra = str6;
        this.ecomLiveParams = str7;
        this.hometownCityCode = str8;
        this.isFirstReq = str9;
        this.reqParam = str10;
        this.bottomBarType = num;
        this.whiteFirstLevelTagId = l;
        this.sourceKey = str11;
        this.interceptFromLinkmic = num2;
        this.tabId = str12;
        this.pushTemplateId = str13;
    }
}
