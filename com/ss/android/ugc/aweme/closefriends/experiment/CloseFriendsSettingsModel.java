package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C1120000f8t;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes19.dex */
public final class CloseFriendsSettingsModel {

    @SerializedName("moment_below_mark_friends_disabled")
    public final boolean momentBelowMarkFriendDisable;

    @SerializedName("moment_vibrator_enable")
    public final boolean momentVibratorEnable;

    @SerializedName("new_moment_video_tutorial_config")
    public final JsonObject newMomentVideoTutorialConfig;

    @SerializedName("not_support_request_pin_model")
    public final boolean notSupportRequestPinModel;

    @SerializedName("not_support_system_widget")
    public final boolean notSupportSystemWidget;

    @SerializedName("widget_create_guide_day_interval")
    public final int widgetCreateGuideDayInterval = 5;

    @SerializedName("widget_close_friends_list_guide_limit")
    public final int widgetCloseFriendsListGuideLimit = 5;

    @SerializedName("close_friends_guide_video_res")
    public final List<String> widgetCloseGuideVideoRes = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguide/familiar_close_friends_guide_video/close_friends_widget_guide_1.mp4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguide/familiar_close_friends_guide_video/close_friends_widget_guide_2.mp4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguide/familiar_close_friends_guide_video/close_friends_widget_guide_3.mp4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguide/familiar_close_friends_guide_video/close_friends_widget_guide_4.mp4"});

    @SerializedName("close_friends_guide_video_res_v2")
    public final List<String> widgetCloseGuideVideoResV2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguidev2/familiar_close_friends_guide_video_v2/close_friends_widget_guide_v2_1.mp4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguidev2/familiar_close_friends_guide_video_v2/close_friends_widget_guide_v2_2.mp4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguidev2/familiar_close_friends_guide_video_v2/close_friends_widget_guide_v2_3.mp4", "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/familiar/closefriends/widgetguidev2/familiar_close_friends_guide_video_v2/close_friends_widget_guide_v2_4.mp4"});

    @SerializedName("close_friends_float_guide_video")
    public final List<C1120000f8t> widgetFloatGuideVideoRes = CollectionsKt__CollectionsJVMKt.listOf(C1120000f8t.LJII);

    @SerializedName("max_check_install_count")
    public final int maxCheckInstallCount = 3;

    @SerializedName("check_time_interval")
    public final long checkTimeInterval = 200;

    @SerializedName("new_journey_bg_color")
    public final String newJourneyBgColor = "#6730F7";

    @SerializedName("new_journey_bg_color_v2")
    public final String newJourneyBgColorV2 = "#0d0d0d";

    @SerializedName("new_journey_video_name")
    public final String newJourneyVideoName = "close_friends_new_journey_guide_popular.mp4";

    @SerializedName("new_journey_video_name_v2")
    public final String newJourneyVideoNameV2 = "close_friends_new_journey_guide_v2.mp4";

    @SerializedName("new_journey_video_width")
    public final int newJourneyVideoWidth = 1080;

    @SerializedName("new_journey_video_height")
    public final int newJourneyVideoHeight = 1920;

    @SerializedName("new_journey_button_text")
    public final String newJourneyButtonText = "我知道了";

    @SerializedName("new_journey_button_text_im")
    public final String newJourneyButtonTextIm = "进入抖音{social_brand}";

    @SerializedName("moment_list_animation_enable")
    public final boolean momentListAnimationEnable = true;

    @SerializedName("enable_load_widget_store_when_init")
    public final boolean enableLoadWidgetStoreWhenInit = true;

    @SerializedName("msg_pull_guide_show_count")
    public final int msgPullGuideShowCount = 3;

    @SerializedName("familiar_pull_guide_show_count")
    public final int familiarPullGuideShowCount = 3;

    @SerializedName("bugfix_show_first_big_picture")
    public final boolean bugfixShowFirstBigPicture = true;

    @SerializedName("top_bar_image_url")
    public final String topBarLogoUrl = "";

    @SerializedName("new_moment_recommend_show_needed_count")
    public final int newMomentRecommendShowNeededCount = 2;

    @SerializedName("new_moment_recommend_show_invalid_period")
    public final int newMomentRecommendShowInvalidPeriod = 7;

    @SerializedName("new_moment_recommend_show_source")
    public final List<Integer> newMomentRecommendShowSource = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 4, 5, 8});

    @SerializedName("new_moment_widget_guide_show_needed_count")
    public final int newMomentWidgetGuideShowNeededCount = 5;

    @SerializedName("new_moment_recommend_hide_empty")
    public final boolean newMomentRecommendHideEmpty = true;

    @SerializedName("new_moment_guide_view_all_read")
    public final String newMomentGuideViewAllRead = "密友{social_brand}";

    @SerializedName("new_moment_guide_view_unread")
    public final String newMomentGuideViewUnRead = "个密友{social_brand}";

    @SerializedName("new_moment_tutorial_enter_from_black_list")
    public final List<String> newMomentTutorialEnterFromBlackList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_homepage_tab", "others_homepage_tab", "notification_notice_circle"});

    public final boolean getBugfixShowFirstBigPicture() {
        return this.bugfixShowFirstBigPicture;
    }

    public final long getCheckTimeInterval() {
        return this.checkTimeInterval;
    }

    public final boolean getEnableLoadWidgetStoreWhenInit() {
        return this.enableLoadWidgetStoreWhenInit;
    }

    public final int getFamiliarPullGuideShowCount() {
        return this.familiarPullGuideShowCount;
    }

    public final int getMaxCheckInstallCount() {
        return this.maxCheckInstallCount;
    }

    public final boolean getMomentBelowMarkFriendDisable() {
        return this.momentBelowMarkFriendDisable;
    }

    public final boolean getMomentListAnimationEnable() {
        return this.momentListAnimationEnable;
    }

    public final boolean getMomentVibratorEnable() {
        return this.momentVibratorEnable;
    }

    public final int getMsgPullGuideShowCount() {
        return this.msgPullGuideShowCount;
    }

    public final String getNewJourneyBgColor() {
        return this.newJourneyBgColor;
    }

    public final String getNewJourneyBgColorV2() {
        return this.newJourneyBgColorV2;
    }

    public final int getNewJourneyVideoHeight() {
        return this.newJourneyVideoHeight;
    }

    public final String getNewJourneyVideoName() {
        return this.newJourneyVideoName;
    }

    public final String getNewJourneyVideoNameV2() {
        return this.newJourneyVideoNameV2;
    }

    public final int getNewJourneyVideoWidth() {
        return this.newJourneyVideoWidth;
    }

    public final boolean getNewMomentRecommendHideEmpty() {
        return this.newMomentRecommendHideEmpty;
    }

    public final int getNewMomentRecommendShowInvalidPeriod() {
        return this.newMomentRecommendShowInvalidPeriod;
    }

    public final int getNewMomentRecommendShowNeededCount() {
        return this.newMomentRecommendShowNeededCount;
    }

    public final List<Integer> getNewMomentRecommendShowSource() {
        return this.newMomentRecommendShowSource;
    }

    public final List<String> getNewMomentTutorialEnterFromBlackList() {
        return this.newMomentTutorialEnterFromBlackList;
    }

    public final JsonObject getNewMomentVideoTutorialConfig() {
        return this.newMomentVideoTutorialConfig;
    }

    public final int getNewMomentWidgetGuideShowNeededCount() {
        return this.newMomentWidgetGuideShowNeededCount;
    }

    public final boolean getNotSupportRequestPinModel() {
        return this.notSupportRequestPinModel;
    }

    public final boolean getNotSupportSystemWidget() {
        return this.notSupportSystemWidget;
    }

    public final String getTopBarLogoUrl() {
        return this.topBarLogoUrl;
    }

    public final int getWidgetCloseFriendsListGuideLimit() {
        return this.widgetCloseFriendsListGuideLimit;
    }

    public final List<String> getWidgetCloseGuideVideoRes() {
        return this.widgetCloseGuideVideoRes;
    }

    public final List<String> getWidgetCloseGuideVideoResV2() {
        return this.widgetCloseGuideVideoResV2;
    }

    public final int getWidgetCreateGuideDayInterval() {
        return this.widgetCreateGuideDayInterval;
    }

    public final List<C1120000f8t> getWidgetFloatGuideVideoRes() {
        return this.widgetFloatGuideVideoRes;
    }

    public final String getNewJourneyButtonText() {
        MomentService momentService = MomentService.INSTANCE;
        return momentService.replaceBrand(this.newJourneyButtonText, momentService.getDefaultMapForMoment());
    }

    public final String getNewJourneyButtonTextIm() {
        MomentService momentService = MomentService.INSTANCE;
        return momentService.replaceBrand(this.newJourneyButtonTextIm, momentService.getDefaultMapForMoment());
    }

    public final String getNewMomentGuideViewAllRead() {
        MomentService momentService = MomentService.INSTANCE;
        return momentService.replaceBrand(this.newMomentGuideViewAllRead, momentService.getDefaultMapForMoment());
    }

    public final String getNewMomentGuideViewUnRead() {
        MomentService momentService = MomentService.INSTANCE;
        return momentService.replaceBrand(this.newMomentGuideViewUnRead, momentService.getDefaultMapForMoment());
    }
}
