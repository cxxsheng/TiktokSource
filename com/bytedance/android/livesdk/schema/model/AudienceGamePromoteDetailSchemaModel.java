package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes35.dex */
public final class AudienceGamePromoteDetailSchemaModel extends BaseSchemaModel {

    @SerializedName("all_channel_install_enable")
    public final String allChannelInstallEnable;

    @SerializedName("biz_id")
    public final String bizId;

    @SerializedName("biz_mode")
    public final String bizMode;

    @SerializedName("biz_type")
    public final String bizType;

    @SerializedName("can_halfscreen")
    public final String canHalfscreen;

    @SerializedName("default_tab_id")
    public final String defaultTabId;

    @SerializedName("disable_cache_data")
    public final String disableCacheData;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("game_id")
    public final String gameId;

    @SerializedName("game_stage")
    public final String gameStage;

    @SerializedName("is_fullscreen")
    public final String isFullScreen;

    @SerializedName("is_in_preview_exp")
    public final String isInPreviewExp;

    @SerializedName("is_livecell_report")
    public final String isLiveCellReport;

    @SerializedName("is_rsvp")
    public final String isRsvp;

    @SerializedName("prefix_cache_key")
    public final String prefixCacheKey;

    @SerializedName("preload_lynx_card_ids")
    public final String preloadLynxCardIds;

    @SerializedName("promote_instance_id")
    public final String promoteInstanceId;

    @SerializedName("promoter_id")
    public final String promoterId;

    @SerializedName("promote_scene")
    public final String promoterScene;

    @SerializedName("report_params")
    public final String reportParams;

    @SerializedName("reserve_id")
    public final String reserveId;

    @SerializedName("roomId")
    public final String roomId;

    @SerializedName("support_transfer")
    public final String supportTransfer;

    @SerializedName("tab_control_msg")
    public final String tabControlMsg;

    @SerializedName("client_track_id")
    public final String trackId;

    @SerializedName("two_part_reserve")
    public final String twoPartReserve;

    @SerializedName("use_back_icon")
    public final String useBackIcon;

    @SerializedName("video_id")
    public final String videoId;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_gamecp_audience_detail";
    }

    public final String getAllChannelInstallEnable() {
        return this.allChannelInstallEnable;
    }

    public final String getBizId() {
        return this.bizId;
    }

    public final String getBizMode() {
        return this.bizMode;
    }

    public final String getBizType() {
        return this.bizType;
    }

    public final String getCanHalfscreen() {
        return this.canHalfscreen;
    }

    public final String getDefaultTabId() {
        return this.defaultTabId;
    }

    public final String getDisableCacheData() {
        return this.disableCacheData;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameStage() {
        return this.gameStage;
    }

    public final String getPrefixCacheKey() {
        return this.prefixCacheKey;
    }

    public final String getPreloadLynxCardIds() {
        return this.preloadLynxCardIds;
    }

    public final String getPromoteInstanceId() {
        return this.promoteInstanceId;
    }

    public final String getPromoterId() {
        return this.promoterId;
    }

    public final String getPromoterScene() {
        return this.promoterScene;
    }

    public final String getReportParams() {
        return this.reportParams;
    }

    public final String getReserveId() {
        return this.reserveId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSupportTransfer() {
        return this.supportTransfer;
    }

    public final String getTabControlMsg() {
        return this.tabControlMsg;
    }

    public final String getTrackId() {
        return this.trackId;
    }

    public final String getTwoPartReserve() {
        return this.twoPartReserve;
    }

    public final String getUseBackIcon() {
        return this.useBackIcon;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String isFullScreen() {
        return this.isFullScreen;
    }

    public final String isInPreviewExp() {
        return this.isInPreviewExp;
    }

    public final String isLiveCellReport() {
        return this.isLiveCellReport;
    }

    public final String isRsvp() {
        return this.isRsvp;
    }

    public AudienceGamePromoteDetailSchemaModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29) {
        this.gameId = str;
        this.enterFrom = str2;
        this.reportParams = str3;
        this.gameStage = str4;
        this.videoId = str5;
        this.promoterId = str6;
        this.roomId = str7;
        this.promoterScene = str8;
        this.bizType = str9;
        this.bizId = str10;
        this.isFullScreen = str11;
        this.canHalfscreen = str12;
        this.useBackIcon = str13;
        this.defaultTabId = str14;
        this.bizMode = str15;
        this.twoPartReserve = str16;
        this.isRsvp = str17;
        this.reserveId = str18;
        this.allChannelInstallEnable = str19;
        this.trackId = str20;
        this.tabControlMsg = str21;
        this.promoteInstanceId = str22;
        this.isLiveCellReport = str23;
        this.isInPreviewExp = str24;
        this.supportTransfer = str25;
        this.extra = str26;
        this.preloadLynxCardIds = str27;
        this.disableCacheData = str28;
        this.prefixCacheKey = str29;
    }
}
