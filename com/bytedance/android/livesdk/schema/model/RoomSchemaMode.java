package com.bytedance.android.livesdk.schema.model;

import X.C2383981IDx;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RoomSchemaMode extends BaseSchemaModel implements Parcelable {

    @SerializedName("active_tag")
    public final String activeTag;

    @SerializedName("activity_info")
    public final String activityInfo;

    @SerializedName("ad_data_params")
    public final String adDataParams;

    @SerializedName("extra_params_live_ad_enter_room")
    public final String adEnterExtraParams;

    @SerializedName("ad_id")
    public final String adId;

    @SerializedName("ad_schema_enter_time")
    public final String adSchemaEnterTime;

    @SerializedName("extra_adx_coin_task_info")
    public final String adxCoinTaskInfo;

    @SerializedName("aggregate_banner_id")
    public final String aggregatBannerId;

    @SerializedName("aggregate_column_title")
    public final String aggregateColumnTitle;

    @SerializedName("anchor_id")
    public final String anchorId;

    @SerializedName("anchor_type")
    public final String anchorType;

    @SerializedName("apply_source")
    public final String applySource;

    @SerializedName("apply_type")
    public final String applyType;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("auto_enter")
    public final String autoEnter;

    @SerializedName("auto_link_mic")
    public final String autoLinkMic;

    @SerializedName("back_room")
    public final String backRoom;

    @SerializedName("backUrl")
    public final String backUrl;

    @SerializedName("business_extra")
    public final String businessExtra;

    @SerializedName("business_live_params")
    public final String businessLiveParams;

    @SerializedName("business_params")
    public final String businessParams;

    @SerializedName("camera_id")
    public final String cameraId;

    @SerializedName("category_name")
    public final String categoryName;

    @SerializedName("cell_type")
    public final String cellType;

    @SerializedName("click_order")
    public final String clickOrder;

    @SerializedName("collection_id")
    public final String collectionId;

    @SerializedName("comment_id")
    public final String commentId;

    @SerializedName("content_type")
    public final String contentType;

    @SerializedName("live_ad_coupon_token")
    public final String couponToken;

    @SerializedName("create_time_to_now")
    public final String createTimeToNow;

    @SerializedName("creative_id")
    public final String creativeId;

    @SerializedName("csj_host_back")
    public final String csjHostBack;

    @SerializedName("csj_host_icon")
    public final String csjHostIcon;

    @SerializedName("csj_host_appname")
    public final String csjHostName;

    @SerializedName("distribute_user_id")
    public final String distributeUserId;

    @SerializedName("dynamic_feed_id")
    public final String dynamicFeedId;

    @SerializedName("ecom_live_params")
    public final String ecomLiveParams;

    @SerializedName("enable_feed_drawer")
    public final String enableFeedDrawer;

    @SerializedName("enable_replay")
    public final String enableReplay;

    @SerializedName("enter_component")
    public final String enterComponent;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_from_ad_type")
    public final String enterFromAdType;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("enter_from_module")
    public final String enterFromModule;

    @SerializedName("enter_from_v3")
    public final String enterFromV3;

    @SerializedName("enter_live_source")
    public final String enterLiveSource;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("enter_room_num")
    public final String enterRoomNum;

    @SerializedName("enter_room_type")
    public final String enterRoomType;

    @SerializedName("entrance_form")
    public final String entranceForm;

    @SerializedName("event_params")
    public final String eventParams;

    @SerializedName("event_type")
    public final String eventType;

    @SerializedName("extra_pangle_scheme_params")
    public final String extraPangleSchemeParams;

    @SerializedName("extra_params")
    public final String extraParams;

    @SerializedName("from_drawer")
    public final int fromDrawer;

    @SerializedName("from_group_id")
    public final String fromGroupId;

    @SerializedName("from_request_id")
    public final String fromRequestId;

    @SerializedName("from_sec_uid")
    public final String fromSecUid;

    @SerializedName("from_user_id")
    public final String fromUserId;

    @SerializedName("from_user_type")
    public final String fromUserType;

    @SerializedName("gift_id")
    public final String giftId;

    @SerializedName("IESLiveEffectAdTrackExtraServiceKey")
    public final String iesLiveEffectAdTrackExtraServiceKey;

    @SerializedName("ignore_link_mic")
    public final String ignoreLinkMic;

    @SerializedName("im_channel_invite_id")
    public final String imChannelInviteId;

    @SerializedName("im_tracker_extra")
    public final String imTrackerExtra;

    @SerializedName("is_ad_coin")
    public final String isAdCoin;

    @SerializedName("is_cache_bubble")
    public final String isCacheBubble;

    @SerializedName("is_mini_window")
    public final int isClickMiniWindow;

    @SerializedName("is_dynamic_preview")
    public final String isDynamicPreview;

    @SerializedName("is_enter_from_other_channel")
    public final String isEnterFromOtherChannel;

    @SerializedName("is_first_play")
    public final String isFirstPlay;

    @SerializedName("is_from_preview")
    public final String isFromPreview;

    @SerializedName("is_guess_instant")
    public final String isGuessInstant;

    @SerializedName("isInnerFromDrawer")
    public final String isInnerFromDrawer;

    @SerializedName("is_other_channel")
    public final String isOtherChannel;

    @SerializedName("is_plugin_install_when_enter_room")
    public final String isPluginInstall;

    @SerializedName("is_plugin_load_when_enter_room")
    public final String isPluginLoad;

    @SerializedName("is_quick_invite")
    public final String isQuickInvite;

    @SerializedName("is_reenter")
    public final String isReenter;

    @SerializedName("issue_id")
    public final String issueId;

    @SerializedName("item_type")
    public final String itemType;

    @SerializedName("joint_anchor_id")
    public final String jointAnchorId;

    @SerializedName("latest_watch_time")
    public final long latestWatchTime;

    @SerializedName("life_reflux_info")
    public final String lifeRefluxInfo;

    @SerializedName("link_mic_float_hint")
    public final String linkMicFloatHint;

    @SerializedName("link_user_id")
    public final String linkUserId;

    @SerializedName("live_ad_type")
    public final String liveAdType;

    @SerializedName("live_ads_params")
    public final String liveAdsParams;

    @SerializedName("live_after_seconds_track_click")
    public final int liveAfterSecondsTrackClick;

    @SerializedName("live_common_share_params")
    public final String liveCommonShareParams;

    @SerializedName("live.intent.extra.ENTER_AWEME_ID")
    public final String liveIntentExtraEnterAwemeId;

    @SerializedName("live_room_data")
    public final String liveRoomData;

    @SerializedName("live_room_mode")
    public final String liveRoomMode;

    @SerializedName("live_room_stay_send_click_delay")
    public final int liveRoomStaySendClickDelay;

    @SerializedName("live_short_touch_params")
    public final String liveShortTouchParams;

    @SerializedName("locallife_live_env_params")
    public final String locallifeLiveEnvParams;

    @SerializedName("locallife_live_params")
    public final String locallifeLiveParams;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("log_params")
    public final String logParams;

    @SerializedName("log_pb")
    public final String logPb;

    @SerializedName("magic3_activityId")
    public final String magic3ActivityId;

    @SerializedName("magic3_comptype")
    public final String magic3Comptype;

    @SerializedName("magic3_source")
    public final String magic3Source;

    @SerializedName("match_id")
    public final String matchId;

    @SerializedName("msg_type")
    public final String msgType;

    @SerializedName("multitab_select_tabid")
    public final String multiTabSelectTabId;

    @SerializedName("live_ad_national_task_schema")
    public final String nationalTaskSchema;

    @SerializedName("need_switch_to_profile")
    public final String needSwitchToProfile;

    @SerializedName("open_live_drawer")
    public final String openLiveDrawer;

    @SerializedName("operation_banner_order")
    public final String operationBannerOrder;

    @SerializedName("operation_type")
    public final String operationType;

    @SerializedName("orientation")
    public final String orientation;

    @SerializedName("origin_enter_from")
    public final String originEnterFrom;

    @SerializedName("origin_enter_method")
    public final String originEnterMethod;

    @SerializedName("page_type")
    public final String pageType;

    @SerializedName("paid_room")
    public final String paidRoom;

    @SerializedName("panel_type")
    public final String panelType;

    @SerializedName("pangle_live_room_data")
    public final String pangleLiveRoomData;

    @SerializedName("plugin_load_time")
    public final String pluginLoadTime;

    @SerializedName("pop_type")
    public final String popType;

    @SerializedName("popularity_box_id")
    public final String popularBoxId;

    @SerializedName("preview_extra_info")
    public final String previewExtraInfo;

    @SerializedName("previous_page")
    public final String previousPage;

    @SerializedName("public_mission")
    public final String publicMission;

    @SerializedName("pullStreamData")
    public final String pullStreamData;

    @SerializedName("push_content")
    public final String pushContent;

    @SerializedName("push_source")
    public final String pushSource;

    @SerializedName("push_title")
    public final String pushTitle;

    @SerializedName("push_type")
    public final String pushType;

    @SerializedName("replay_id")
    public final String replayId;

    @SerializedName("action")
    public final String replyAction;

    @SerializedName("req_param")
    public final String reqParam;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("request_page")
    public final String requestPage;

    @SerializedName("resolution")
    public final String resolution;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("room_id_list")
    public final String roomIdList;

    @SerializedName("room_layout")
    public final String roomLayout;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("search_params")
    public final String searchParams;

    @SerializedName("search_result_id")
    public final String searchResultId;

    @SerializedName("search_type")
    public final String searchType;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("sec_user_id")
    public final String secUserId;

    @SerializedName("seek_time")
    public final Long seekTime;

    @SerializedName("send_ad_click_event")
    public final String sendAdClickEvent;

    @SerializedName("send_show_event_inside")
    public final String sendShowEventInside;

    @SerializedName("share_extra_params")
    public final String shareExtraParams;

    @SerializedName("from_share_room_id")
    public final String shareFromRoomId;

    @SerializedName("share_platform")
    public final String sharePlatform;

    @SerializedName("share_user_id")
    public final String shareUserId;

    @SerializedName("shop_guide_id")
    public final String shopGuideId;

    @SerializedName("show_toast")
    public final String showToast;

    @SerializedName("source")
    public final String source;

    @SerializedName("schema_source_key")
    public final String sourceKey;

    @SerializedName("start_location")
    public final String startLocation;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("tab_index")
    public final String tabIndex;

    @SerializedName("tagids")
    public final String tagIds;

    @SerializedName("template_id")
    public final String templateId;

    @SerializedName("tip")
    public final String tip;

    @SerializedName("tip_i18n")
    public final String tipI18n;

    @SerializedName("token_form")
    public final String tokenForm;

    @SerializedName("top_message_type")
    public final String topMessageType;

    @SerializedName("try_enter_room_time")
    public final String tryEnterRoomTime;

    @SerializedName("usePre")
    public final String usePre;

    @SerializedName("user_id")
    public final String userId;

    @SerializedName("video_id")
    public final String videoId;

    @SerializedName("vs_from_episode_id")
    public final String vsFromEpisodeId;

    @SerializedName("widget_enter_type")
    public final String widgetEnterType;
    public static final C2383981IDx Companion = new Object() { // from class: X.1IDx
    };
    public static final Parcelable.Creator<RoomSchemaMode> CREATOR = new Parcelable.Creator<RoomSchemaMode>() { // from class: X.0vo9
        @Override // android.os.Parcelable.Creator
        public final RoomSchemaMode[] newArray(int i) {
            return new RoomSchemaMode[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RoomSchemaMode createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            String string24 = parcel.readString();
            String string25 = parcel.readString();
            String string26 = parcel.readString();
            String string27 = parcel.readString();
            String string28 = parcel.readString();
            String string29 = parcel.readString();
            String string30 = parcel.readString();
            String string31 = parcel.readString();
            String string32 = parcel.readString();
            String string33 = parcel.readString();
            String string34 = parcel.readString();
            String string35 = parcel.readString();
            String string36 = parcel.readString();
            String string37 = parcel.readString();
            String string38 = parcel.readString();
            String string39 = parcel.readString();
            String string40 = parcel.readString();
            String string41 = parcel.readString();
            String string42 = parcel.readString();
            String string43 = parcel.readString();
            String string44 = parcel.readString();
            String string45 = parcel.readString();
            String string46 = parcel.readString();
            String string47 = parcel.readString();
            String string48 = parcel.readString();
            String string49 = parcel.readString();
            String string50 = parcel.readString();
            String string51 = parcel.readString();
            String string52 = parcel.readString();
            String string53 = parcel.readString();
            String string54 = parcel.readString();
            String string55 = parcel.readString();
            String string56 = parcel.readString();
            String string57 = parcel.readString();
            String string58 = parcel.readString();
            String string59 = parcel.readString();
            String string60 = parcel.readString();
            String string61 = parcel.readString();
            String string62 = parcel.readString();
            String string63 = parcel.readString();
            int i = parcel.readInt();
            String string64 = parcel.readString();
            String string65 = parcel.readString();
            String string66 = parcel.readString();
            String string67 = parcel.readString();
            String string68 = parcel.readString();
            String string69 = parcel.readString();
            String string70 = parcel.readString();
            String string71 = parcel.readString();
            String string72 = parcel.readString();
            String string73 = parcel.readString();
            String string74 = parcel.readString();
            String string75 = parcel.readString();
            String string76 = parcel.readString();
            String string77 = parcel.readString();
            String string78 = parcel.readString();
            String string79 = parcel.readString();
            String string80 = parcel.readString();
            String string81 = parcel.readString();
            String string82 = parcel.readString();
            String string83 = parcel.readString();
            String string84 = parcel.readString();
            String string85 = parcel.readString();
            String string86 = parcel.readString();
            String string87 = parcel.readString();
            String string88 = parcel.readString();
            String string89 = parcel.readString();
            String string90 = parcel.readString();
            String string91 = parcel.readString();
            String string92 = parcel.readString();
            String string93 = parcel.readString();
            String string94 = parcel.readString();
            String string95 = parcel.readString();
            String string96 = parcel.readString();
            String string97 = parcel.readString();
            String string98 = parcel.readString();
            String string99 = parcel.readString();
            String string100 = parcel.readString();
            String string101 = parcel.readString();
            String string102 = parcel.readString();
            String string103 = parcel.readString();
            String string104 = parcel.readString();
            String string105 = parcel.readString();
            String string106 = parcel.readString();
            String string107 = parcel.readString();
            String string108 = parcel.readString();
            String string109 = parcel.readString();
            String string110 = parcel.readString();
            String string111 = parcel.readString();
            String string112 = parcel.readString();
            String string113 = parcel.readString();
            String string114 = parcel.readString();
            String string115 = parcel.readString();
            String string116 = parcel.readString();
            String string117 = parcel.readString();
            String string118 = parcel.readString();
            String string119 = parcel.readString();
            String string120 = parcel.readString();
            String string121 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new RoomSchemaMode(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20, string21, string22, string23, string24, string25, string26, string27, string28, string29, string30, string31, string32, string33, string34, string35, string36, string37, string38, string39, string40, string41, string42, string43, string44, string45, string46, string47, string48, string49, string50, string51, string52, string53, string54, string55, string56, string57, string58, string59, string60, string61, string62, string63, i, string64, string65, string66, string67, string68, string69, string70, string71, string72, string73, string74, string75, string76, string77, string78, string79, string80, string81, string82, string83, string84, string85, string86, string87, string88, string89, string90, string91, string92, string93, string94, string95, string96, string97, string98, string99, string100, string101, string102, string103, string104, string105, string106, string107, string108, string109, string110, string111, string112, string113, string114, string115, string116, string117, string118, string119, string120, string121, lValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, null, null, null, null, null, null);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_room";
    }

    public final String getActiveTag() {
        return this.activeTag;
    }

    public final String getActivityInfo() {
        return this.activityInfo;
    }

    public final String getAdDataParams() {
        return this.adDataParams;
    }

    public final String getAdEnterExtraParams() {
        return this.adEnterExtraParams;
    }

    public final String getAdId() {
        return this.adId;
    }

    public final String getAdSchemaEnterTime() {
        return this.adSchemaEnterTime;
    }

    public final String getAdxCoinTaskInfo() {
        return this.adxCoinTaskInfo;
    }

    public final String getAggregatBannerId() {
        return this.aggregatBannerId;
    }

    public final String getAggregateColumnTitle() {
        return this.aggregateColumnTitle;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorType() {
        return this.anchorType;
    }

    public final String getApplySource() {
        return this.applySource;
    }

    public final String getApplyType() {
        return this.applyType;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAutoEnter() {
        return this.autoEnter;
    }

    public final String getAutoLinkMic() {
        return this.autoLinkMic;
    }

    public final String getBackRoom() {
        return this.backRoom;
    }

    public final String getBackUrl() {
        return this.backUrl;
    }

    public final String getBusinessExtra() {
        return this.businessExtra;
    }

    public final String getBusinessLiveParams() {
        return this.businessLiveParams;
    }

    public final String getBusinessParams() {
        return this.businessParams;
    }

    public final String getCameraId() {
        return this.cameraId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getCellType() {
        return this.cellType;
    }

    public final String getClickOrder() {
        return this.clickOrder;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCouponToken() {
        return this.couponToken;
    }

    public final String getCreateTimeToNow() {
        return this.createTimeToNow;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getCsjHostBack() {
        return this.csjHostBack;
    }

    public final String getCsjHostIcon() {
        return this.csjHostIcon;
    }

    public final String getCsjHostName() {
        return this.csjHostName;
    }

    public final String getDistributeUserId() {
        return this.distributeUserId;
    }

    public final String getDynamicFeedId() {
        return this.dynamicFeedId;
    }

    public final String getEcomLiveParams() {
        return this.ecomLiveParams;
    }

    public final String getEnableFeedDrawer() {
        return this.enableFeedDrawer;
    }

    public final String getEnableReplay() {
        return this.enableReplay;
    }

    public final String getEnterComponent() {
        return this.enterComponent;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromAdType() {
        return this.enterFromAdType;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterFromModule() {
        return this.enterFromModule;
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

    public final String getEnterRoomNum() {
        return this.enterRoomNum;
    }

    public final String getEnterRoomType() {
        return this.enterRoomType;
    }

    public final String getEntranceForm() {
        return this.entranceForm;
    }

    public final String getEventParams() {
        return this.eventParams;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getExtraPangleSchemeParams() {
        return this.extraPangleSchemeParams;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final int getFromDrawer() {
        return this.fromDrawer;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final String getFromRequestId() {
        return this.fromRequestId;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getFromUserId() {
        return this.fromUserId;
    }

    public final String getFromUserType() {
        return this.fromUserType;
    }

    public final String getGiftId() {
        return this.giftId;
    }

    public final String getIesLiveEffectAdTrackExtraServiceKey() {
        return this.iesLiveEffectAdTrackExtraServiceKey;
    }

    public final String getIgnoreLinkMic() {
        return this.ignoreLinkMic;
    }

    public final String getImChannelInviteId() {
        return this.imChannelInviteId;
    }

    public final String getImTrackerExtra() {
        return this.imTrackerExtra;
    }

    public final String getIssueId() {
        return this.issueId;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getJointAnchorId() {
        return this.jointAnchorId;
    }

    public final long getLatestWatchTime() {
        return this.latestWatchTime;
    }

    public final String getLifeRefluxInfo() {
        return this.lifeRefluxInfo;
    }

    public final String getLinkMicFloatHint() {
        return this.linkMicFloatHint;
    }

    public final String getLinkUserId() {
        return this.linkUserId;
    }

    public final String getLiveAdType() {
        return this.liveAdType;
    }

    public final String getLiveAdsParams() {
        return this.liveAdsParams;
    }

    public final int getLiveAfterSecondsTrackClick() {
        return this.liveAfterSecondsTrackClick;
    }

    public final String getLiveCommonShareParams() {
        return this.liveCommonShareParams;
    }

    public final String getLiveIntentExtraEnterAwemeId() {
        return this.liveIntentExtraEnterAwemeId;
    }

    public final String getLiveRoomData() {
        return this.liveRoomData;
    }

    public final String getLiveRoomMode() {
        return this.liveRoomMode;
    }

    public final int getLiveRoomStaySendClickDelay() {
        return this.liveRoomStaySendClickDelay;
    }

    public final String getLiveShortTouchParams() {
        return this.liveShortTouchParams;
    }

    public final String getLocallifeLiveEnvParams() {
        return this.locallifeLiveEnvParams;
    }

    public final String getLocallifeLiveParams() {
        return this.locallifeLiveParams;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getLogParams() {
        return this.logParams;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getMagic3ActivityId() {
        return this.magic3ActivityId;
    }

    public final String getMagic3Comptype() {
        return this.magic3Comptype;
    }

    public final String getMagic3Source() {
        return this.magic3Source;
    }

    public final String getMatchId() {
        return this.matchId;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public final String getMultiTabSelectTabId() {
        return this.multiTabSelectTabId;
    }

    public final String getNationalTaskSchema() {
        return this.nationalTaskSchema;
    }

    public final String getNeedSwitchToProfile() {
        return this.needSwitchToProfile;
    }

    public final String getOpenLiveDrawer() {
        return this.openLiveDrawer;
    }

    public final String getOperationBannerOrder() {
        return this.operationBannerOrder;
    }

    public final String getOperationType() {
        return this.operationType;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final String getOriginEnterFrom() {
        return this.originEnterFrom;
    }

    public final String getOriginEnterMethod() {
        return this.originEnterMethod;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPaidRoom() {
        return this.paidRoom;
    }

    public final String getPanelType() {
        return this.panelType;
    }

    public final String getPangleLiveRoomData() {
        return this.pangleLiveRoomData;
    }

    public final String getPluginLoadTime() {
        return this.pluginLoadTime;
    }

    public final String getPopType() {
        return this.popType;
    }

    public final String getPopularBoxId() {
        return this.popularBoxId;
    }

    public final String getPreviewExtraInfo() {
        return this.previewExtraInfo;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getPublicMission() {
        return this.publicMission;
    }

    public final String getPullStreamData() {
        return this.pullStreamData;
    }

    public final String getPushContent() {
        return this.pushContent;
    }

    public final String getPushSource() {
        return this.pushSource;
    }

    public final String getPushTitle() {
        return this.pushTitle;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getReplayId() {
        return this.replayId;
    }

    public final String getReplyAction() {
        return this.replyAction;
    }

    public final String getReqParam() {
        return this.reqParam;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getRoomIdList() {
        return this.roomIdList;
    }

    public final String getRoomLayout() {
        return this.roomLayout;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final Long getSeekTime() {
        return this.seekTime;
    }

    public final String getSendAdClickEvent() {
        return this.sendAdClickEvent;
    }

    public final String getSendShowEventInside() {
        return this.sendShowEventInside;
    }

    public final String getShareExtraParams() {
        return this.shareExtraParams;
    }

    public final String getShareFromRoomId() {
        return this.shareFromRoomId;
    }

    public final String getSharePlatform() {
        return this.sharePlatform;
    }

    public final String getShareUserId() {
        return this.shareUserId;
    }

    public final String getShopGuideId() {
        return this.shopGuideId;
    }

    public final String getShowToast() {
        return this.showToast;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSourceKey() {
        return this.sourceKey;
    }

    public final String getStartLocation() {
        return this.startLocation;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabIndex() {
        return this.tabIndex;
    }

    public final String getTagIds() {
        return this.tagIds;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTip() {
        return this.tip;
    }

    public final String getTipI18n() {
        return this.tipI18n;
    }

    public final String getTokenForm() {
        return this.tokenForm;
    }

    public final String getTopMessageType() {
        return this.topMessageType;
    }

    public final String getTryEnterRoomTime() {
        return this.tryEnterRoomTime;
    }

    public final String getUsePre() {
        return this.usePre;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVsFromEpisodeId() {
        return this.vsFromEpisodeId;
    }

    public final String getWidgetEnterType() {
        return this.widgetEnterType;
    }

    public final String isAdCoin() {
        return this.isAdCoin;
    }

    public final String isCacheBubble() {
        return this.isCacheBubble;
    }

    public final int isClickMiniWindow() {
        return this.isClickMiniWindow;
    }

    public final String isDynamicPreview() {
        return this.isDynamicPreview;
    }

    public final String isEnterFromOtherChannel() {
        return this.isEnterFromOtherChannel;
    }

    public final String isFirstPlay() {
        return this.isFirstPlay;
    }

    public final String isFromPreview() {
        return this.isFromPreview;
    }

    public final String isGuessInstant() {
        return this.isGuessInstant;
    }

    public final String isInnerFromDrawer() {
        return this.isInnerFromDrawer;
    }

    public final String isOtherChannel() {
        return this.isOtherChannel;
    }

    public final String isPluginInstall() {
        return this.isPluginInstall;
    }

    public final String isPluginLoad() {
        return this.isPluginLoad;
    }

    public final String isQuickInvite() {
        return this.isQuickInvite;
    }

    public final String isReenter() {
        return this.isReenter;
    }

    public RoomSchemaMode(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, String str56, String str57, String str58, String str59, String str60, String str61, String str62, String str63, int i, String str64, String str65, String str66, String str67, String str68, String str69, String str70, String str71, String str72, String str73, String str74, String str75, String str76, String str77, String str78, String str79, String str80, String str81, String str82, String str83, String str84, String str85, String str86, String str87, String str88, String str89, String str90, String str91, String str92, String str93, String str94, String str95, String str96, String str97, String str98, String str99, String str100, String str101, String str102, String str103, String str104, String str105, String str106, String str107, String str108, String str109, String str110, String str111, String str112, String str113, String str114, String str115, String str116, String str117, String str118, String str119, String str120, String str121, Long l, String str122, String str123, String str124, String str125, String str126, String str127, String str128, String str129, String str130, String str131, String str132, String str133, String str134, String str135, String str136, long j, String str137, String str138, String str139, String str140, String str141, int i2, int i3, String str142, String str143, String str144, String str145, String str146, String str147, String str148, String str149, String str150, int i4, String str151, String str152, String str153, String str154, String str155, String str156, String str157, String str158, String str159, String str160, String str161, String str162, String str163, String str164) {
        this.roomId = str;
        this.userId = str2;
        this.couponToken = str3;
        this.enterMethod = str4;
        this.enterFromMerge = str5;
        this.enterFrom = str6;
        this.replayId = str7;
        this.enableReplay = str8;
        this.startLocation = str9;
        this.secUserId = str10;
        this.secUid = str11;
        this.roomIdList = str12;
        this.source = str13;
        this.adDataParams = str14;
        this.csjHostBack = str15;
        this.csjHostIcon = str16;
        this.csjHostName = str17;
        this.categoryName = str18;
        this.cellType = str19;
        this.authorId = str20;
        this.anchorId = str21;
        this.sendShowEventInside = str22;
        this.vsFromEpisodeId = str23;
        this.requestPage = str24;
        this.anchorType = str25;
        this.creativeId = str26;
        this.logExtra = str27;
        this.adId = str28;
        this.iesLiveEffectAdTrackExtraServiceKey = str29;
        this.isOtherChannel = str30;
        this.enterFromAdType = str31;
        this.enableFeedDrawer = str32;
        this.liveIntentExtraEnterAwemeId = str33;
        this.liveAdType = str34;
        this.isAdCoin = str35;
        this.adxCoinTaskInfo = str36;
        this.adSchemaEnterTime = str37;
        this.clickOrder = str38;
        this.issueId = str39;
        this.isCacheBubble = str40;
        this.previewExtraInfo = str41;
        this.locallifeLiveParams = str42;
        this.locallifeLiveEnvParams = str43;
        this.lifeRefluxInfo = str44;
        this.dynamicFeedId = str45;
        this.pullStreamData = str46;
        this.resolution = str47;
        this.usePre = str48;
        this.liveRoomData = str49;
        this.pangleLiveRoomData = str50;
        this.liveRoomMode = str51;
        this.enterRoomType = str52;
        this.orientation = str53;
        this.distributeUserId = str54;
        this.enterLiveSource = str55;
        this.enterFromV3 = str56;
        this.widgetEnterType = str57;
        this.enterComponent = str58;
        this.enterFromModule = str59;
        this.msgType = str60;
        this.giftId = str61;
        this.tip = str62;
        this.requestId = str63;
        this.isClickMiniWindow = i;
        this.logPb = str64;
        this.tipI18n = str65;
        this.topMessageType = str66;
        this.pushSource = str67;
        this.pushTitle = str68;
        this.pushContent = str69;
        this.createTimeToNow = str70;
        this.popType = str71;
        this.videoId = str72;
        this.backRoom = str73;
        this.searchType = str74;
        this.searchId = str75;
        this.searchParams = str76;
        this.pushType = str77;
        this.eventType = str78;
        this.itemType = str79;
        this.templateId = str80;
        this.activeTag = str81;
        this.pageType = str82;
        this.panelType = str83;
        this.publicMission = str84;
        this.ecomLiveParams = str85;
        this.autoLinkMic = str86;
        this.fromSecUid = str87;
        this.replyAction = str88;
        this.fromUserId = str89;
        this.fromUserType = str90;
        this.applyType = str91;
        this.applySource = str92;
        this.linkMicFloatHint = str93;
        this.extraPangleSchemeParams = str94;
        this.liveShortTouchParams = str95;
        this.businessExtra = str96;
        this.linkUserId = str97;
        this.jointAnchorId = str98;
        this.isQuickInvite = str99;
        this.magic3Comptype = str100;
        this.magic3ActivityId = str101;
        this.magic3Source = str102;
        this.entranceForm = str103;
        this.paidRoom = str104;
        this.reqParam = str105;
        this.extraParams = str106;
        this.liveCommonShareParams = str107;
        this.logParams = str108;
        this.cameraId = str109;
        this.matchId = str110;
        this.sharePlatform = str111;
        this.fromRequestId = str112;
        this.businessParams = str113;
        this.needSwitchToProfile = str114;
        this.isFirstPlay = str115;
        this.fromGroupId = str116;
        this.showToast = str117;
        this.imTrackerExtra = str118;
        this.ignoreLinkMic = str119;
        this.imChannelInviteId = str120;
        this.multiTabSelectTabId = str121;
        this.seekTime = l;
        this.aggregatBannerId = str122;
        this.isInnerFromDrawer = str123;
        this.aggregateColumnTitle = str124;
        this.operationBannerOrder = str125;
        this.operationType = str126;
        this.backUrl = str127;
        this.shareFromRoomId = str128;
        this.shareUserId = str129;
        this.shopGuideId = str130;
        this.tabIndex = str131;
        this.tabId = str132;
        this.tagIds = str133;
        this.collectionId = str134;
        this.shareExtraParams = str135;
        this.tokenForm = str136;
        this.latestWatchTime = j;
        this.sourceKey = str137;
        this.contentType = str138;
        this.activityInfo = str139;
        this.liveAdsParams = str140;
        this.sendAdClickEvent = str141;
        this.liveAfterSecondsTrackClick = i2;
        this.liveRoomStaySendClickDelay = i3;
        this.nationalTaskSchema = str142;
        this.openLiveDrawer = str143;
        this.isDynamicPreview = str144;
        this.popularBoxId = str145;
        this.isGuessInstant = str146;
        this.eventParams = str147;
        this.businessLiveParams = str148;
        this.isReenter = str149;
        this.adEnterExtraParams = str150;
        this.fromDrawer = i4;
        this.originEnterFrom = str151;
        this.originEnterMethod = str152;
        this.previousPage = str153;
        this.searchResultId = str154;
        this.roomLayout = str155;
        this.enterRoomNum = str156;
        this.autoEnter = str157;
        this.isFromPreview = str158;
        this.isPluginInstall = str159;
        this.isPluginLoad = str160;
        this.pluginLoadTime = str161;
        this.tryEnterRoomTime = str162;
        this.isEnterFromOtherChannel = str163;
        this.commentId = str164;
    }

    public final boolean getPaidRoomBoolean() {
        String str = this.paidRoom;
        if (str != null && !Intrinsics.areEqual(str, "0")) {
            String str2 = this.paidRoom;
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = str2.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "false")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.roomId);
        out.writeString(this.userId);
        out.writeString(this.couponToken);
        out.writeString(this.enterMethod);
        out.writeString(this.enterFromMerge);
        out.writeString(this.enterFrom);
        out.writeString(this.replayId);
        out.writeString(this.enableReplay);
        out.writeString(this.startLocation);
        out.writeString(this.secUserId);
        out.writeString(this.secUid);
        out.writeString(this.roomIdList);
        out.writeString(this.source);
        out.writeString(this.adDataParams);
        out.writeString(this.csjHostBack);
        out.writeString(this.csjHostIcon);
        out.writeString(this.csjHostName);
        out.writeString(this.categoryName);
        out.writeString(this.cellType);
        out.writeString(this.authorId);
        out.writeString(this.anchorId);
        out.writeString(this.sendShowEventInside);
        out.writeString(this.vsFromEpisodeId);
        out.writeString(this.requestPage);
        out.writeString(this.anchorType);
        out.writeString(this.creativeId);
        out.writeString(this.logExtra);
        out.writeString(this.adId);
        out.writeString(this.iesLiveEffectAdTrackExtraServiceKey);
        out.writeString(this.isOtherChannel);
        out.writeString(this.enterFromAdType);
        out.writeString(this.enableFeedDrawer);
        out.writeString(this.liveIntentExtraEnterAwemeId);
        out.writeString(this.liveAdType);
        out.writeString(this.isAdCoin);
        out.writeString(this.adxCoinTaskInfo);
        out.writeString(this.adSchemaEnterTime);
        out.writeString(this.clickOrder);
        out.writeString(this.issueId);
        out.writeString(this.isCacheBubble);
        out.writeString(this.previewExtraInfo);
        out.writeString(this.locallifeLiveParams);
        out.writeString(this.locallifeLiveEnvParams);
        out.writeString(this.lifeRefluxInfo);
        out.writeString(this.dynamicFeedId);
        out.writeString(this.pullStreamData);
        out.writeString(this.resolution);
        out.writeString(this.usePre);
        out.writeString(this.liveRoomData);
        out.writeString(this.pangleLiveRoomData);
        out.writeString(this.liveRoomMode);
        out.writeString(this.enterRoomType);
        out.writeString(this.orientation);
        out.writeString(this.distributeUserId);
        out.writeString(this.enterLiveSource);
        out.writeString(this.enterFromV3);
        out.writeString(this.widgetEnterType);
        out.writeString(this.enterComponent);
        out.writeString(this.enterFromModule);
        out.writeString(this.msgType);
        out.writeString(this.giftId);
        out.writeString(this.tip);
        out.writeString(this.requestId);
        out.writeInt(this.isClickMiniWindow);
        out.writeString(this.logPb);
        out.writeString(this.tipI18n);
        out.writeString(this.topMessageType);
        out.writeString(this.pushSource);
        out.writeString(this.pushTitle);
        out.writeString(this.pushContent);
        out.writeString(this.createTimeToNow);
        out.writeString(this.popType);
        out.writeString(this.videoId);
        out.writeString(this.backRoom);
        out.writeString(this.searchType);
        out.writeString(this.searchId);
        out.writeString(this.searchParams);
        out.writeString(this.pushType);
        out.writeString(this.eventType);
        out.writeString(this.itemType);
        out.writeString(this.templateId);
        out.writeString(this.activeTag);
        out.writeString(this.pageType);
        out.writeString(this.panelType);
        out.writeString(this.publicMission);
        out.writeString(this.ecomLiveParams);
        out.writeString(this.autoLinkMic);
        out.writeString(this.fromSecUid);
        out.writeString(this.replyAction);
        out.writeString(this.fromUserId);
        out.writeString(this.fromUserType);
        out.writeString(this.applyType);
        out.writeString(this.applySource);
        out.writeString(this.linkMicFloatHint);
        out.writeString(this.extraPangleSchemeParams);
        out.writeString(this.liveShortTouchParams);
        out.writeString(this.businessExtra);
        out.writeString(this.linkUserId);
        out.writeString(this.jointAnchorId);
        out.writeString(this.isQuickInvite);
        out.writeString(this.magic3Comptype);
        out.writeString(this.magic3ActivityId);
        out.writeString(this.magic3Source);
        out.writeString(this.entranceForm);
        out.writeString(this.paidRoom);
        out.writeString(this.reqParam);
        out.writeString(this.extraParams);
        out.writeString(this.liveCommonShareParams);
        out.writeString(this.logParams);
        out.writeString(this.cameraId);
        out.writeString(this.matchId);
        out.writeString(this.sharePlatform);
        out.writeString(this.fromRequestId);
        out.writeString(this.businessParams);
        out.writeString(this.needSwitchToProfile);
        out.writeString(this.isFirstPlay);
        out.writeString(this.fromGroupId);
        out.writeString(this.showToast);
        out.writeString(this.imTrackerExtra);
        out.writeString(this.ignoreLinkMic);
        out.writeString(this.imChannelInviteId);
        out.writeString(this.multiTabSelectTabId);
        if (this.seekTime == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeLong(this.seekTime.longValue());
        }
        out.writeString(this.aggregatBannerId);
        out.writeString(this.isInnerFromDrawer);
        out.writeString(this.aggregateColumnTitle);
        out.writeString(this.operationBannerOrder);
        out.writeString(this.operationType);
        out.writeString(this.backUrl);
        out.writeString(this.shareFromRoomId);
        out.writeString(this.shareUserId);
        out.writeString(this.shopGuideId);
        out.writeString(this.tabIndex);
        out.writeString(this.tabId);
        out.writeString(this.tagIds);
        out.writeString(this.collectionId);
        out.writeString(this.shareExtraParams);
        out.writeString(this.tokenForm);
        out.writeLong(this.latestWatchTime);
        out.writeString(this.sourceKey);
        out.writeString(this.contentType);
        out.writeString(this.activityInfo);
        out.writeString(this.liveAdsParams);
        out.writeString(this.sendAdClickEvent);
        out.writeInt(this.liveAfterSecondsTrackClick);
        out.writeString(this.nationalTaskSchema);
        out.writeString(this.openLiveDrawer);
        out.writeString(this.isDynamicPreview);
        out.writeString(this.popularBoxId);
        out.writeString(this.isGuessInstant);
        out.writeString(this.eventParams);
        out.writeString(this.businessLiveParams);
        out.writeString(this.isReenter);
        out.writeString(this.adEnterExtraParams);
        out.writeInt(this.fromDrawer);
        out.writeString(this.originEnterFrom);
        out.writeString(this.originEnterMethod);
        out.writeString(this.previousPage);
    }
}
