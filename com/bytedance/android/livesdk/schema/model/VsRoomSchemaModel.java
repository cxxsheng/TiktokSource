package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class VsRoomSchemaModel extends BaseSchemaModel {

    @SerializedName("ad_id")
    public final String adId;

    @SerializedName("back_activity_url")
    public final String backActivityUrl;

    @SerializedName("camera_id")
    public final String cameraId;

    @SerializedName("carry_search_params")
    public final String carrySearchParams;

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("douplus_channel")
    public final String douplusChannel;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_from_ad_type")
    public final String enterFromAdType;

    @SerializedName("enter_from_dou_plus")
    public final String enterFromDouPlus;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("enter_from_v3")
    public final String enterFromV3;

    @SerializedName("enter_live_source")
    public final String enterLiveSource;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("episode_id")
    public final String episodeId;

    @SerializedName("episode_stage")
    public final String episodeStage;

    @SerializedName("format_center_position")
    public final String formatCenterPosition;

    @SerializedName("is_other_channel")
    public final String isOtherChannel;

    @SerializedName("is_single_room")
    public final String isSingleRoom;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("log_pb")
    public final String logPb;

    @SerializedName("orientation")
    public final String orientation;

    @SerializedName("pop_type")
    public final String popType;

    @SerializedName("previous_page")
    public final String previousPage;

    @SerializedName("push_type")
    public final String pushType;

    @SerializedName("replay_id")
    public final String replayId;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("search_params")
    public final String searchParams;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("sec_user_id")
    public final String secUserId;

    @SerializedName("send_show_event_inside")
    public final String sendShowEventInside;

    @SerializedName("standard")
    public final String standard;

    @SerializedName("start_highlight")
    public final String startHighlight;

    @SerializedName("start_hl_first")
    public final String startHlFirst;

    @SerializedName("start_location")
    public final String startLocation;

    @SerializedName("user_id")
    public final String userId;

    @SerializedName("vs_extension_type")
    public final String vsExtensionType;

    @SerializedName("vs_from_others_homepage_uid")
    public final String vsFromOthersHomepageUid;

    @SerializedName("vs_panel_url")
    public final String vsPanelUrl;

    @SerializedName("vs_watch_record")
    public final String vsWatchRecord;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_vs_room";
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String subSchemaHost() {
        return "webcast_vs_draw";
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getBackActivityUrl() {
        return this.backActivityUrl;
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    public final String getCarrySearchParams() {
        return this.carrySearchParams;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDouplusChannel() {
        return this.douplusChannel;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromAdType() {
        return this.enterFromAdType;
    }

    public final String getEnterFromDouPlus() {
        return this.enterFromDouPlus;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterFromV3() {
        return this.enterFromV3;
    }

    public final String getEnterLiveSource() {
        return this.enterLiveSource;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final String getEpisodeStage() {
        return this.episodeStage;
    }

    public final String getFormatCenterPosition() {
        return this.formatCenterPosition;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final String getPopType() {
        return this.popType;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getReplayId() {
        return this.replayId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getSendShowEventInside() {
        return this.sendShowEventInside;
    }

    public final String getStandard() {
        return this.standard;
    }

    public final String getStartHighlight() {
        return this.startHighlight;
    }

    public final String getStartHlFirst() {
        return this.startHlFirst;
    }

    public final String getStartLocation() {
        return this.startLocation;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVsExtensionType() {
        return this.vsExtensionType;
    }

    public final String getVsFromOthersHomepageUid() {
        return this.vsFromOthersHomepageUid;
    }

    public final String getVsPanelUrl() {
        return this.vsPanelUrl;
    }

    public final String getVsWatchRecord() {
        return this.vsWatchRecord;
    }

    public final String isOtherChannel() {
        return this.isOtherChannel;
    }

    public final String isSingleRoom() {
        return this.isSingleRoom;
    }

    public VsRoomSchemaModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41) {
        this.episodeStage = str;
        this.enterFromMerge = str2;
        this.enterMethod = str3;
        this.enterFrom = str4;
        this.episodeId = str5;
        this.roomId = str6;
        this.vsWatchRecord = str7;
        this.sendShowEventInside = str8;
        this.startLocation = str9;
        this.backActivityUrl = str10;
        this.isSingleRoom = str11;
        this.cameraId = str12;
        this.startHighlight = str13;
        this.standard = str14;
        this.startHlFirst = str15;
        this.desc = str16;
        this.enterFromAdType = str17;
        this.enterLiveSource = str18;
        this.enterFromV3 = str19;
        this.previousPage = str20;
        this.vsFromOthersHomepageUid = str21;
        this.vsExtensionType = str22;
        this.popType = str23;
        this.vsPanelUrl = str24;
        this.requestId = str25;
        this.logPb = str26;
        this.searchParams = str27;
        this.carrySearchParams = str28;
        this.pushType = str29;
        this.orientation = str30;
        this.userId = str31;
        this.secUserId = str32;
        this.secUid = str33;
        this.formatCenterPosition = str34;
        this.creativeId = str35;
        this.adId = str36;
        this.isOtherChannel = str37;
        this.douplusChannel = str38;
        this.logExtra = str39;
        this.enterFromDouPlus = str40;
        this.replayId = str41;
    }
}
