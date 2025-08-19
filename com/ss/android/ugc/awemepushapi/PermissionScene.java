package com.ss.android.ugc.awemepushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PermissionScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionScene[] $VALUES;
    public static final PermissionScene MSG_TAB_BANNER;
    public static final PermissionScene SCENE_AFTER_COMMENT;
    public static final PermissionScene SCENE_AFTER_CO_WATCH_EXIT;
    public static final PermissionScene SCENE_AFTER_LIVE_APPOINTMENT;
    public static final PermissionScene SCENE_AFTER_LIVE_COMMENT;
    public static final PermissionScene SCENE_AFTER_LIVE_FOLLOW;
    public static final PermissionScene SCENE_AFTER_LIVE_RESERVATION;
    public static final PermissionScene SCENE_AFTER_LOTTERY_CLOSE;
    public static final PermissionScene SCENE_AFTER_PUBLISH;
    public static final PermissionScene SCENE_AFTER_PUBLISH_DANMU;
    public static final PermissionScene SCENE_AFTER_RED_ENVELOPE_CLOSE;
    public static final PermissionScene SCENE_AFTER_SEND_GOLD_COIN;
    public static final PermissionScene SCENE_AFTER_SHARE_IM;
    public static final PermissionScene SCENE_AFTER_USER_FOLLOW;
    public static final PermissionScene SCENE_BACK_HOMEPAGE_MEDIUMVIDEO;
    public static final PermissionScene SCENE_BACK_TO_HOMEPAGEHOT;
    public static final PermissionScene SCENE_BACK_TO_MESSAGE_TAB_FROM_CHAT;
    public static final PermissionScene SCENE_BROWSER_COMMENT_LIST;
    public static final PermissionScene SCENE_CHAT_CALL_NOT_GET_MESSAGE;
    public static final PermissionScene SCENE_CHAT_INPUT_BOX;
    public static final PermissionScene SCENE_COLD_LAUNCH;
    public static final PermissionScene SCENE_DAILY_FIRST_ENTER_MESSAGE_TAB;
    public static final PermissionScene SCENE_DYNAMIC_CONTAINER;
    public static final PermissionScene SCENE_ENTER_FRIEND_TAB;
    public static final PermissionScene SCENE_ENTER_IM_CHAT;
    public static final PermissionScene SCENE_ENTER_MESSAGE_TAB;
    public static final PermissionScene SCENE_ENTER_ORDER_DETAIL;
    public static final PermissionScene SCENE_ENTER_SETTINGS;
    public static final PermissionScene SCENE_FESTIVAL_TASK_PACKAGE;
    public static final PermissionScene SCENE_FESTIVAL_VENUE_COLLECT_CARDS;
    public static final PermissionScene SCENE_FESTIVAL_VENUE_SIGN_IN;
    public static final PermissionScene SCENE_FESTIVAL_VENUE_SNAKE_CARD;
    public static final PermissionScene SCENE_FIRST_SEND_MESSAGE;
    public static final PermissionScene SCENE_HOMEPAGE_FOLLOW_DEPTH;
    public static final PermissionScene SCENE_KEFU_CHAT;
    public static final PermissionScene SCENE_NEW_DEVICE_COLD_LAUNCH;
    public static final PermissionScene SCENE_NEXT_FORCE_RESERVATION;
    public static final PermissionScene SCENE_OLYMPIC_GAMES;
    public static final PermissionScene SCENE_PLAY_SELF_VIDEO;
    public static final PermissionScene SCENE_PUSH_SETTINGS_BANNER;
    public static final PermissionScene SCENE_PUSH_SETTINGS_POPUP;
    public static final PermissionScene SCENE_SKIP_VIDEO;
    public static final PermissionScene SCENE_TASK_PAGE_COIN_INCOME;
    public static final PermissionScene SCENE_TASK_PAGE_FIRST_ENTER;
    public static final PermissionScene SCENE_VIDEO_REPLY_INPUT_BOX;
    public static final PermissionScene SCENE_VIEW_LOGISTIC_DETAIL;
    public static final PermissionScene SCENE_WARM_LAUNCH;
    public static final PermissionScene SCENE_WITH_DRAW_FIRST_ENTER;
    public static final PermissionScene SCENE_WITH_DRAW_TAKE_CASH;
    public String scene;

    public static EnumEntries<PermissionScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.scene;
    }

    public static PermissionScene[] values() {
        return (PermissionScene[]) $VALUES.clone();
    }

    static {
        PermissionScene permissionScene = new PermissionScene("SCENE_AFTER_PUBLISH", 0, "after_publish");
        SCENE_AFTER_PUBLISH = permissionScene;
        PermissionScene permissionScene2 = new PermissionScene("SCENE_AFTER_COMMENT", 1, "after_comment");
        SCENE_AFTER_COMMENT = permissionScene2;
        PermissionScene permissionScene3 = new PermissionScene("SCENE_AFTER_LIVE_FOLLOW", 2, "after_live_follow");
        SCENE_AFTER_LIVE_FOLLOW = permissionScene3;
        PermissionScene permissionScene4 = new PermissionScene("SCENE_AFTER_LOTTERY_CLOSE", 3, "after_live_opengift");
        SCENE_AFTER_LOTTERY_CLOSE = permissionScene4;
        PermissionScene permissionScene5 = new PermissionScene("SCENE_AFTER_RED_ENVELOPE_CLOSE", 4, "after_live_open_redbag");
        SCENE_AFTER_RED_ENVELOPE_CLOSE = permissionScene5;
        PermissionScene permissionScene6 = new PermissionScene("SCENE_AFTER_CO_WATCH_EXIT", 5, "after_live_watch_with_friends");
        SCENE_AFTER_CO_WATCH_EXIT = permissionScene6;
        PermissionScene permissionScene7 = new PermissionScene("SCENE_AFTER_LIVE_COMMENT", 6, "after_live_comment");
        SCENE_AFTER_LIVE_COMMENT = permissionScene7;
        PermissionScene permissionScene8 = new PermissionScene("SCENE_AFTER_USER_FOLLOW", 7, "after_user_follow");
        SCENE_AFTER_USER_FOLLOW = permissionScene8;
        PermissionScene permissionScene9 = new PermissionScene("SCENE_AFTER_SHARE_IM", 8, "after_share_im");
        SCENE_AFTER_SHARE_IM = permissionScene9;
        PermissionScene permissionScene10 = new PermissionScene("SCENE_AFTER_LIVE_APPOINTMENT", 9, "after_live_appointment");
        SCENE_AFTER_LIVE_APPOINTMENT = permissionScene10;
        PermissionScene permissionScene11 = new PermissionScene("SCENE_AFTER_LIVE_RESERVATION", 10, "after_live_reservation");
        SCENE_AFTER_LIVE_RESERVATION = permissionScene11;
        PermissionScene permissionScene12 = new PermissionScene("SCENE_COLD_LAUNCH", 11, "cold_launch");
        SCENE_COLD_LAUNCH = permissionScene12;
        PermissionScene permissionScene13 = new PermissionScene("SCENE_WARM_LAUNCH", 12, "warm_launch");
        SCENE_WARM_LAUNCH = permissionScene13;
        PermissionScene permissionScene14 = new PermissionScene("SCENE_SKIP_VIDEO", 13, "skip_video");
        SCENE_SKIP_VIDEO = permissionScene14;
        PermissionScene permissionScene15 = new PermissionScene("SCENE_BACK_TO_HOMEPAGEHOT", 14, "back_to_homepagehot");
        SCENE_BACK_TO_HOMEPAGEHOT = permissionScene15;
        PermissionScene permissionScene16 = new PermissionScene("SCENE_VIEW_LOGISTIC_DETAIL", 15, "view_logistic_detail");
        SCENE_VIEW_LOGISTIC_DETAIL = permissionScene16;
        PermissionScene permissionScene17 = new PermissionScene("SCENE_PUSH_SETTINGS_BANNER", 16, "push_settings_banner");
        SCENE_PUSH_SETTINGS_BANNER = permissionScene17;
        PermissionScene permissionScene18 = new PermissionScene("SCENE_PUSH_SETTINGS_POPUP", 17, "push_settings_popup");
        SCENE_PUSH_SETTINGS_POPUP = permissionScene18;
        PermissionScene permissionScene19 = new PermissionScene("SCENE_ENTER_SETTINGS", 18, "enter_settings");
        SCENE_ENTER_SETTINGS = permissionScene19;
        PermissionScene permissionScene20 = new PermissionScene("SCENE_ENTER_ORDER_DETAIL", 19, "enter_order_detail");
        SCENE_ENTER_ORDER_DETAIL = permissionScene20;
        PermissionScene permissionScene21 = new PermissionScene("SCENE_ENTER_MESSAGE_TAB", 20, "enter_message_tab");
        SCENE_ENTER_MESSAGE_TAB = permissionScene21;
        PermissionScene permissionScene22 = new PermissionScene("SCENE_DAILY_FIRST_ENTER_MESSAGE_TAB", 21, "daily_first_enter_message_tab");
        SCENE_DAILY_FIRST_ENTER_MESSAGE_TAB = permissionScene22;
        PermissionScene permissionScene23 = new PermissionScene("SCENE_ENTER_FRIEND_TAB", 22, "enter_friend_tab");
        SCENE_ENTER_FRIEND_TAB = permissionScene23;
        PermissionScene permissionScene24 = new PermissionScene("SCENE_BACK_TO_MESSAGE_TAB_FROM_CHAT", 23, "back_to_message_tab_from_chat");
        SCENE_BACK_TO_MESSAGE_TAB_FROM_CHAT = permissionScene24;
        PermissionScene permissionScene25 = new PermissionScene("SCENE_AFTER_SEND_GOLD_COIN", 24, "after_send_gold_coin");
        SCENE_AFTER_SEND_GOLD_COIN = permissionScene25;
        PermissionScene permissionScene26 = new PermissionScene("SCENE_PLAY_SELF_VIDEO", 25, "play_self_video");
        SCENE_PLAY_SELF_VIDEO = permissionScene26;
        PermissionScene permissionScene27 = new PermissionScene("SCENE_TASK_PAGE_FIRST_ENTER", 26, "task_page_first_enter");
        SCENE_TASK_PAGE_FIRST_ENTER = permissionScene27;
        PermissionScene permissionScene28 = new PermissionScene("SCENE_TASK_PAGE_COIN_INCOME", 27, "task_page_coin_income");
        SCENE_TASK_PAGE_COIN_INCOME = permissionScene28;
        PermissionScene permissionScene29 = new PermissionScene("SCENE_WITH_DRAW_FIRST_ENTER", 28, "withdraw_page_first_enter");
        SCENE_WITH_DRAW_FIRST_ENTER = permissionScene29;
        PermissionScene permissionScene30 = new PermissionScene("SCENE_WITH_DRAW_TAKE_CASH", 29, "withdraw_page_take_cash");
        SCENE_WITH_DRAW_TAKE_CASH = permissionScene30;
        PermissionScene permissionScene31 = new PermissionScene("SCENE_ENTER_IM_CHAT", 30, "enter_im_chat");
        SCENE_ENTER_IM_CHAT = permissionScene31;
        PermissionScene permissionScene32 = new PermissionScene("SCENE_CHAT_INPUT_BOX", 31, "friend_chat_input_box");
        SCENE_CHAT_INPUT_BOX = permissionScene32;
        PermissionScene permissionScene33 = new PermissionScene("SCENE_VIDEO_REPLY_INPUT_BOX", 32, "friend_video_reply_input_box");
        SCENE_VIDEO_REPLY_INPUT_BOX = permissionScene33;
        PermissionScene permissionScene34 = new PermissionScene("SCENE_FIRST_SEND_MESSAGE", 33, "first_send_message");
        SCENE_FIRST_SEND_MESSAGE = permissionScene34;
        PermissionScene permissionScene35 = new PermissionScene("SCENE_BROWSER_COMMENT_LIST", 34, "comment_stay");
        SCENE_BROWSER_COMMENT_LIST = permissionScene35;
        PermissionScene permissionScene36 = new PermissionScene("SCENE_CHAT_CALL_NOT_GET_MESSAGE", 35, "im_chat_stay");
        SCENE_CHAT_CALL_NOT_GET_MESSAGE = permissionScene36;
        PermissionScene permissionScene37 = new PermissionScene("MSG_TAB_BANNER", 36, "enter_message_tab_banner");
        MSG_TAB_BANNER = permissionScene37;
        PermissionScene permissionScene38 = new PermissionScene("SCENE_OLYMPIC_GAMES", 37, "scene_olympic_games");
        SCENE_OLYMPIC_GAMES = permissionScene38;
        PermissionScene permissionScene39 = new PermissionScene("SCENE_HOMEPAGE_FOLLOW_DEPTH", 38, "homepage_follow");
        SCENE_HOMEPAGE_FOLLOW_DEPTH = permissionScene39;
        PermissionScene permissionScene40 = new PermissionScene("SCENE_BACK_HOMEPAGE_MEDIUMVIDEO", 39, "back_homepage_mediumvideo");
        SCENE_BACK_HOMEPAGE_MEDIUMVIDEO = permissionScene40;
        PermissionScene permissionScene41 = new PermissionScene("SCENE_AFTER_PUBLISH_DANMU", 40, "after_danmu");
        SCENE_AFTER_PUBLISH_DANMU = permissionScene41;
        PermissionScene permissionScene42 = new PermissionScene("SCENE_FESTIVAL_TASK_PACKAGE", 41, "festival_task_package");
        SCENE_FESTIVAL_TASK_PACKAGE = permissionScene42;
        PermissionScene permissionScene43 = new PermissionScene("SCENE_FESTIVAL_VENUE_COLLECT_CARDS", 42, "festival_venue_collect_cards");
        SCENE_FESTIVAL_VENUE_COLLECT_CARDS = permissionScene43;
        PermissionScene permissionScene44 = new PermissionScene("SCENE_FESTIVAL_VENUE_SNAKE_CARD", 43, "festival_venue_snake_card");
        SCENE_FESTIVAL_VENUE_SNAKE_CARD = permissionScene44;
        PermissionScene permissionScene45 = new PermissionScene("SCENE_FESTIVAL_VENUE_SIGN_IN", 44, "festival_venue_sign_in");
        SCENE_FESTIVAL_VENUE_SIGN_IN = permissionScene45;
        PermissionScene permissionScene46 = new PermissionScene("SCENE_NEXT_FORCE_RESERVATION", 45, "next_force_push_reservation");
        SCENE_NEXT_FORCE_RESERVATION = permissionScene46;
        PermissionScene permissionScene47 = new PermissionScene("SCENE_KEFU_CHAT", 46, "kefu_chat");
        SCENE_KEFU_CHAT = permissionScene47;
        PermissionScene permissionScene48 = new PermissionScene("SCENE_NEW_DEVICE_COLD_LAUNCH", 47, "new_device_cold_launch");
        SCENE_NEW_DEVICE_COLD_LAUNCH = permissionScene48;
        PermissionScene permissionScene49 = new PermissionScene("SCENE_DYNAMIC_CONTAINER", 48, "dynamic_scene_container");
        SCENE_DYNAMIC_CONTAINER = permissionScene49;
        PermissionScene[] permissionSceneArr = {permissionScene, permissionScene2, permissionScene3, permissionScene4, permissionScene5, permissionScene6, permissionScene7, permissionScene8, permissionScene9, permissionScene10, permissionScene11, permissionScene12, permissionScene13, permissionScene14, permissionScene15, permissionScene16, permissionScene17, permissionScene18, permissionScene19, permissionScene20, permissionScene21, permissionScene22, permissionScene23, permissionScene24, permissionScene25, permissionScene26, permissionScene27, permissionScene28, permissionScene29, permissionScene30, permissionScene31, permissionScene32, permissionScene33, permissionScene34, permissionScene35, permissionScene36, permissionScene37, permissionScene38, permissionScene39, permissionScene40, permissionScene41, permissionScene42, permissionScene43, permissionScene44, permissionScene45, permissionScene46, permissionScene47, permissionScene48, permissionScene49};
        $VALUES = permissionSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionSceneArr);
    }

    public final void setScene(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scene = str;
    }

    public static PermissionScene valueOf(String str) {
        return (PermissionScene) Enum.valueOf(PermissionScene.class, str);
    }

    public PermissionScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
