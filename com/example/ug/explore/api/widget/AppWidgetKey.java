package com.example.ug.explore.api.widget;

import X.C454460HlB;
import com.google.common.base.Enums;
import com.google.common.base.Optional;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class AppWidgetKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AppWidgetKey[] $VALUES;
    public static final AppWidgetKey CAMERA_APP_WIDGET;
    public static final AppWidgetKey CLOSE_FRIEND_WIDGET;
    public static final C454460HlB Companion;
    public static final AppWidgetKey DEFAULT_VALUE;
    public static final AppWidgetKey DESKTOP_ICON_CCM;
    public static final AppWidgetKey DESKTOP_ICON_FOLLOW;
    public static final AppWidgetKey DESKTOP_ICON_HANGOUT;
    public static final AppWidgetKey DESKTOP_ICON_LIFE_GROUPON;
    public static final AppWidgetKey DESKTOP_ICON_LIVE;
    public static final AppWidgetKey DESKTOP_ICON_MESSAGE;
    public static final AppWidgetKey DESKTOP_ICON_PLAYLET_CENTER;
    public static final AppWidgetKey DESKTOP_ICON_PLAYLET_CENTER_22;
    public static final AppWidgetKey DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42;
    public static final AppWidgetKey DESKTOP_ICON_PLAYLET_CENTER_RANK_42;
    public static final AppWidgetKey DESKTOP_ICON_SHOPPING;
    public static final AppWidgetKey DESKTOP_WIDGET_HANGOUT_22;
    public static final AppWidgetKey DESKTOP_WIDGET_HANGOUT_42;
    public static final AppWidgetKey DESKTOP_WIDGET_HANGOUT_44;
    public static final AppWidgetKey FAKE_ICON;
    public static final AppWidgetKey FEED_MIUI_WIDGET;
    public static final AppWidgetKey FRIEND_WIDGET;
    public static final AppWidgetKey HOMEPAGE_FOLLOW_BIG_WIDGET;
    public static final AppWidgetKey HOMEPAGE_FOLLOW_SMALL_WIDGET;
    public static final AppWidgetKey HOTSOPT_SEARCH_WIDGET;
    public static final AppWidgetKey IM_FRIEND_WIDGET;
    public static final AppWidgetKey LEGO_COIN_WIDGET_22;
    public static final AppWidgetKey LIVE_MEDIUM_APP_WIDGET;
    public static final AppWidgetKey LIVE_MIUI_SMALL_WPP_WIDGET;
    public static final AppWidgetKey LIVE_SMALL_APP_WIDGET;
    public static final AppWidgetKey LIVE_WIDGET;
    public static final AppWidgetKey MALL_MIUI_WIDGET;
    public static final AppWidgetKey MICRO_APP_WIDGET_11;
    public static final AppWidgetKey MICRO_GAME_WIDGET_11;
    public static final AppWidgetKey ML_VIDEO_WIDGET_11;
    public static final AppWidgetKey MY_COLLECTION_WIDGET;
    public static final AppWidgetKey PUBLISH_GUIDE_WIDGET;
    public static final AppWidgetKey SEARCH_AI_WIDGET_11;
    public static final AppWidgetKey SEARCH_MIUI_WIDGET;
    public static final AppWidgetKey SEARCH_WORDS_WITH_TOOLS_WIDGET;
    public static final AppWidgetKey SEARCH_WORD_WITH_HOTSPOT_WIDGET;
    public static final AppWidgetKey SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
    public static final AppWidgetKey SHOPPING_APP_WIDGET;
    public static final AppWidgetKey STREAK_PET_WIDGET;
    public static final AppWidgetKey TASK_PAGE_APP_WIDGET;
    public static final AppWidgetKey TASK_PAGE_APP_WIDGET_11;
    public static final AppWidgetKey TASK_PAGE_APP_WIDGET_41;
    public static final AppWidgetKey TASK_PAGE_MIUI_WIDGET;
    public static final AppWidgetKey TASK_PAGE_WEATHER_WIDGET_22;
    public static final AppWidgetKey UG_AWEME_WIDGET_22;
    public static final AppWidgetKey UG_AWEME_WIDGET_24;
    public final String value;

    public static EnumEntries<AppWidgetKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AppWidgetKey[] values() {
        return (AppWidgetKey[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v102, types: [X.0HlB] */
    static {
        AppWidgetKey appWidgetKey = new AppWidgetKey("DEFAULT_VALUE", 0, "default");
        DEFAULT_VALUE = appWidgetKey;
        AppWidgetKey appWidgetKey2 = new AppWidgetKey("FAKE_ICON", 1, "fake_icon");
        FAKE_ICON = appWidgetKey2;
        AppWidgetKey appWidgetKey3 = new AppWidgetKey("SHOPPING_APP_WIDGET", 2, "ug_ecom_widget");
        SHOPPING_APP_WIDGET = appWidgetKey3;
        AppWidgetKey appWidgetKey4 = new AppWidgetKey("MALL_MIUI_WIDGET", 3, "mall_miui_widget");
        MALL_MIUI_WIDGET = appWidgetKey4;
        AppWidgetKey appWidgetKey5 = new AppWidgetKey("TASK_PAGE_APP_WIDGET", 4, "lite_coin_widget");
        TASK_PAGE_APP_WIDGET = appWidgetKey5;
        AppWidgetKey appWidgetKey6 = new AppWidgetKey("TASK_PAGE_APP_WIDGET_11", 5, "lite_coin_widget_11");
        TASK_PAGE_APP_WIDGET_11 = appWidgetKey6;
        AppWidgetKey appWidgetKey7 = new AppWidgetKey("TASK_PAGE_APP_WIDGET_41", 6, "lite_coin_widget_41");
        TASK_PAGE_APP_WIDGET_41 = appWidgetKey7;
        AppWidgetKey appWidgetKey8 = new AppWidgetKey("TASK_PAGE_MIUI_WIDGET", 7, "lite_coin_widget_miui");
        TASK_PAGE_MIUI_WIDGET = appWidgetKey8;
        AppWidgetKey appWidgetKey9 = new AppWidgetKey("TASK_PAGE_WEATHER_WIDGET_22", 8, "lite_coin_weather_widget_22");
        TASK_PAGE_WEATHER_WIDGET_22 = appWidgetKey9;
        AppWidgetKey appWidgetKey10 = new AppWidgetKey("LEGO_COIN_WIDGET_22", 9, "lego_coin_widget");
        LEGO_COIN_WIDGET_22 = appWidgetKey10;
        AppWidgetKey appWidgetKey11 = new AppWidgetKey("LIVE_SMALL_APP_WIDGET", 10, "live_widget_small");
        LIVE_SMALL_APP_WIDGET = appWidgetKey11;
        AppWidgetKey appWidgetKey12 = new AppWidgetKey("LIVE_MEDIUM_APP_WIDGET", 11, "live_widget_medium");
        LIVE_MEDIUM_APP_WIDGET = appWidgetKey12;
        AppWidgetKey appWidgetKey13 = new AppWidgetKey("LIVE_WIDGET", 12, "live_widget");
        LIVE_WIDGET = appWidgetKey13;
        AppWidgetKey appWidgetKey14 = new AppWidgetKey("LIVE_MIUI_SMALL_WPP_WIDGET", 13, "live_miui_widget_22");
        LIVE_MIUI_SMALL_WPP_WIDGET = appWidgetKey14;
        AppWidgetKey appWidgetKey15 = new AppWidgetKey("SEARCH_WORDS_WITH_TOOLS_WIDGET", 14, "search_widget_with_tools_widget");
        SEARCH_WORDS_WITH_TOOLS_WIDGET = appWidgetKey15;
        AppWidgetKey appWidgetKey16 = new AppWidgetKey("SEARCH_WORD_WITH_TOOLS_WIDGET_V2", 15, "search_widget_with_tools_widget_v2");
        SEARCH_WORD_WITH_TOOLS_WIDGET_V2 = appWidgetKey16;
        AppWidgetKey appWidgetKey17 = new AppWidgetKey("SEARCH_WORD_WITH_HOTSPOT_WIDGET", 16, "search_widget_with_hotspot_widget");
        SEARCH_WORD_WITH_HOTSPOT_WIDGET = appWidgetKey17;
        AppWidgetKey appWidgetKey18 = new AppWidgetKey("SEARCH_MIUI_WIDGET", 17, "search_widget");
        SEARCH_MIUI_WIDGET = appWidgetKey18;
        AppWidgetKey appWidgetKey19 = new AppWidgetKey("SEARCH_AI_WIDGET_11", 18, "search_ai_widget_11");
        SEARCH_AI_WIDGET_11 = appWidgetKey19;
        AppWidgetKey appWidgetKey20 = new AppWidgetKey("HOTSOPT_SEARCH_WIDGET", 19, "hot_trend_widget");
        HOTSOPT_SEARCH_WIDGET = appWidgetKey20;
        AppWidgetKey appWidgetKey21 = new AppWidgetKey("CLOSE_FRIEND_WIDGET", 20, "close_friends_widget");
        CLOSE_FRIEND_WIDGET = appWidgetKey21;
        AppWidgetKey appWidgetKey22 = new AppWidgetKey("HOMEPAGE_FOLLOW_BIG_WIDGET", 21, "homepage_follow_24");
        HOMEPAGE_FOLLOW_BIG_WIDGET = appWidgetKey22;
        AppWidgetKey appWidgetKey23 = new AppWidgetKey("HOMEPAGE_FOLLOW_SMALL_WIDGET", 22, "homepage_follow");
        HOMEPAGE_FOLLOW_SMALL_WIDGET = appWidgetKey23;
        AppWidgetKey appWidgetKey24 = new AppWidgetKey("IM_FRIEND_WIDGET", 23, "friend_message_widget");
        IM_FRIEND_WIDGET = appWidgetKey24;
        AppWidgetKey appWidgetKey25 = new AppWidgetKey("MY_COLLECTION_WIDGET", 24, "homepage_favourite_widget");
        MY_COLLECTION_WIDGET = appWidgetKey25;
        AppWidgetKey appWidgetKey26 = new AppWidgetKey("STREAK_PET_WIDGET", 25, "streak_pet_elf_widget_22");
        STREAK_PET_WIDGET = appWidgetKey26;
        AppWidgetKey appWidgetKey27 = new AppWidgetKey("DESKTOP_WIDGET_HANGOUT_22", 26, "hangout_widget_22");
        DESKTOP_WIDGET_HANGOUT_22 = appWidgetKey27;
        AppWidgetKey appWidgetKey28 = new AppWidgetKey("DESKTOP_WIDGET_HANGOUT_42", 27, "hangout_widget_42");
        DESKTOP_WIDGET_HANGOUT_42 = appWidgetKey28;
        AppWidgetKey appWidgetKey29 = new AppWidgetKey("DESKTOP_WIDGET_HANGOUT_44", 28, "hangout_widget_44");
        DESKTOP_WIDGET_HANGOUT_44 = appWidgetKey29;
        AppWidgetKey appWidgetKey30 = new AppWidgetKey("PUBLISH_GUIDE_WIDGET", 29, "props_post");
        PUBLISH_GUIDE_WIDGET = appWidgetKey30;
        AppWidgetKey appWidgetKey31 = new AppWidgetKey("DESKTOP_ICON_PLAYLET_CENTER", 30, "playlet_widget_11");
        DESKTOP_ICON_PLAYLET_CENTER = appWidgetKey31;
        AppWidgetKey appWidgetKey32 = new AppWidgetKey("DESKTOP_ICON_PLAYLET_CENTER_22", 31, "playlet_widget_22");
        DESKTOP_ICON_PLAYLET_CENTER_22 = appWidgetKey32;
        AppWidgetKey appWidgetKey33 = new AppWidgetKey("DESKTOP_ICON_PLAYLET_CENTER_RANK_42", 32, "playlet_rank_widget_42");
        DESKTOP_ICON_PLAYLET_CENTER_RANK_42 = appWidgetKey33;
        AppWidgetKey appWidgetKey34 = new AppWidgetKey("DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42", 33, "playlet_gold_coin_widget_42");
        DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42 = appWidgetKey34;
        AppWidgetKey appWidgetKey35 = new AppWidgetKey("FEED_MIUI_WIDGET", 34, "feed_widget");
        FEED_MIUI_WIDGET = appWidgetKey35;
        AppWidgetKey appWidgetKey36 = new AppWidgetKey("UG_AWEME_WIDGET_22", 35, "ug_aweme_widget_22");
        UG_AWEME_WIDGET_22 = appWidgetKey36;
        AppWidgetKey appWidgetKey37 = new AppWidgetKey("UG_AWEME_WIDGET_24", 36, "ug_aweme_widget_24");
        UG_AWEME_WIDGET_24 = appWidgetKey37;
        AppWidgetKey appWidgetKey38 = new AppWidgetKey("DESKTOP_ICON_FOLLOW", 37, "follow_small_widget");
        DESKTOP_ICON_FOLLOW = appWidgetKey38;
        AppWidgetKey appWidgetKey39 = new AppWidgetKey("DESKTOP_ICON_MESSAGE", 38, "message_small_widget");
        DESKTOP_ICON_MESSAGE = appWidgetKey39;
        AppWidgetKey appWidgetKey40 = new AppWidgetKey("DESKTOP_ICON_SHOPPING", 39, "ecom_shopping_icon");
        DESKTOP_ICON_SHOPPING = appWidgetKey40;
        AppWidgetKey appWidgetKey41 = new AppWidgetKey("DESKTOP_ICON_LIFE_GROUPON", 40, "life_groupon_icon");
        DESKTOP_ICON_LIFE_GROUPON = appWidgetKey41;
        AppWidgetKey appWidgetKey42 = new AppWidgetKey("DESKTOP_ICON_LIVE", 41, "live_widget_icon");
        DESKTOP_ICON_LIVE = appWidgetKey42;
        AppWidgetKey appWidgetKey43 = new AppWidgetKey("DESKTOP_ICON_HANGOUT", 42, "hangout_widget_11");
        DESKTOP_ICON_HANGOUT = appWidgetKey43;
        AppWidgetKey appWidgetKey44 = new AppWidgetKey("ML_VIDEO_WIDGET_11", 43, "medium_video_widget_11");
        ML_VIDEO_WIDGET_11 = appWidgetKey44;
        AppWidgetKey appWidgetKey45 = new AppWidgetKey("CAMERA_APP_WIDGET", 44, "camera_app_widget");
        CAMERA_APP_WIDGET = appWidgetKey45;
        AppWidgetKey appWidgetKey46 = new AppWidgetKey("FRIEND_WIDGET", 45, "friend_icon");
        FRIEND_WIDGET = appWidgetKey46;
        AppWidgetKey appWidgetKey47 = new AppWidgetKey("DESKTOP_ICON_CCM", 46, "cjccm_widget_11");
        DESKTOP_ICON_CCM = appWidgetKey47;
        AppWidgetKey appWidgetKey48 = new AppWidgetKey("MICRO_GAME_WIDGET_11", 47, "micro_game_widget_11");
        MICRO_GAME_WIDGET_11 = appWidgetKey48;
        AppWidgetKey appWidgetKey49 = new AppWidgetKey("MICRO_APP_WIDGET_11", 48, "micro_app_widget_11");
        MICRO_APP_WIDGET_11 = appWidgetKey49;
        AppWidgetKey[] appWidgetKeyArr = {appWidgetKey, appWidgetKey2, appWidgetKey3, appWidgetKey4, appWidgetKey5, appWidgetKey6, appWidgetKey7, appWidgetKey8, appWidgetKey9, appWidgetKey10, appWidgetKey11, appWidgetKey12, appWidgetKey13, appWidgetKey14, appWidgetKey15, appWidgetKey16, appWidgetKey17, appWidgetKey18, appWidgetKey19, appWidgetKey20, appWidgetKey21, appWidgetKey22, appWidgetKey23, appWidgetKey24, appWidgetKey25, appWidgetKey26, appWidgetKey27, appWidgetKey28, appWidgetKey29, appWidgetKey30, appWidgetKey31, appWidgetKey32, appWidgetKey33, appWidgetKey34, appWidgetKey35, appWidgetKey36, appWidgetKey37, appWidgetKey38, appWidgetKey39, appWidgetKey40, appWidgetKey41, appWidgetKey42, appWidgetKey43, appWidgetKey44, appWidgetKey45, appWidgetKey46, appWidgetKey47, appWidgetKey48, appWidgetKey49};
        $VALUES = appWidgetKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(appWidgetKeyArr);
        Companion = new Object() { // from class: X.0HlB
        };
    }

    public static AppWidgetKey valueOf(String str) {
        return (AppWidgetKey) Enum.valueOf(AppWidgetKey.class, str);
    }

    @JvmStatic
    public static final AppWidgetKey getEnumIfPresent(String str) {
        Companion.getClass();
        Optional ifPresent = Enums.getIfPresent(AppWidgetKey.class, str);
        if (ifPresent != null) {
            return (AppWidgetKey) ifPresent.orNull();
        }
        return null;
    }

    public AppWidgetKey(String str, int i, String str2) {
        this.value = str2;
    }
}
