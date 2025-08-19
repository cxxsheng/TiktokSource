package com.ss.android.ugc.aweme.im.service.relations;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class UserActiveFetchScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserActiveFetchScene[] $VALUES;
    public static final UserActiveFetchScene CHAT_HEARTBEAT;
    public static final UserActiveFetchScene CHAT_PULL;
    public static final UserActiveFetchScene COMMENT_MENTION_LIST;
    public static final UserActiveFetchScene FAMILIAR_FEED_IM_GREET;
    public static final UserActiveFetchScene FEED_FAMILIAR_PULL;
    public static final UserActiveFetchScene FEED_FOLLOW_PULL;
    public static final UserActiveFetchScene FEED_RECOMMEND_PULL;
    public static final UserActiveFetchScene FOLLOWER_LIST_PULL;
    public static final UserActiveFetchScene FOLLOWING_LIST_PULL;
    public static final UserActiveFetchScene FOLLOW_CHANGE_PULL;
    public static final UserActiveFetchScene FRIEND_LIST;
    public static final UserActiveFetchScene FRONTIER_REFRESH;
    public static final UserActiveFetchScene LIVE_MENTION;
    public static final UserActiveFetchScene LOCAL_CONFIG_CHANGE;
    public static final UserActiveFetchScene LOCAL_OFFLINE;
    public static final UserActiveFetchScene LOCAL_UPDATE;
    public static final UserActiveFetchScene LONG_PRESS_PULL;
    public static final UserActiveFetchScene LONG_PRESS_PULL_IMITEM;
    public static final UserActiveFetchScene PAD_FEED_WATCH_TOGETHER_GUIDE;
    public static final UserActiveFetchScene PAD_LONG_VIDEO_WATCH_TOGETHER_GUIDE;
    public static final UserActiveFetchScene PUSH_PULL;
    public static final UserActiveFetchScene QUICK_SHARE_AT;
    public static final UserActiveFetchScene RECEIVE_MSG;
    public static final UserActiveFetchScene RECOMMEND_USER_DIALOG;
    public static final UserActiveFetchScene SELECT_FRIEND_PULL;
    public static final UserActiveFetchScene SESSION_GUIDE_ONLINE;
    public static final UserActiveFetchScene SESSION_HEARTBEAT;
    public static final UserActiveFetchScene SESSION_PULL;
    public static final UserActiveFetchScene SHARE_PANEL_PULL;
    public static final UserActiveFetchScene SHARE_PULL;
    public static final UserActiveFetchScene SOCIAL_HEARTBEAT;
    public static final UserActiveFetchScene USER_CALL_ICON;
    public static final UserActiveFetchScene USER_HEADER_HEARTBEAT;
    public static final UserActiveFetchScene USER_HEADER_PULL;
    public static final UserActiveFetchScene VISITOR_LIST;
    public static final UserActiveFetchScene VOIP;
    public final String value;

    public static EnumEntries<UserActiveFetchScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UserActiveFetchScene[] values() {
        return (UserActiveFetchScene[]) $VALUES.clone();
    }

    static {
        UserActiveFetchScene userActiveFetchScene = new UserActiveFetchScene("SHARE_PULL", 0, "share");
        SHARE_PULL = userActiveFetchScene;
        UserActiveFetchScene userActiveFetchScene2 = new UserActiveFetchScene("SESSION_PULL", 1, "session_list");
        SESSION_PULL = userActiveFetchScene2;
        UserActiveFetchScene userActiveFetchScene3 = new UserActiveFetchScene("SESSION_HEARTBEAT", 2, "heartbeat");
        SESSION_HEARTBEAT = userActiveFetchScene3;
        UserActiveFetchScene userActiveFetchScene4 = new UserActiveFetchScene("CHAT_PULL", 3, "chat");
        CHAT_PULL = userActiveFetchScene4;
        UserActiveFetchScene userActiveFetchScene5 = new UserActiveFetchScene("CHAT_HEARTBEAT", 4, "chat_heartbeat");
        CHAT_HEARTBEAT = userActiveFetchScene5;
        UserActiveFetchScene userActiveFetchScene6 = new UserActiveFetchScene("LONG_PRESS_PULL", 5, "long_press_list");
        LONG_PRESS_PULL = userActiveFetchScene6;
        UserActiveFetchScene userActiveFetchScene7 = new UserActiveFetchScene("LIVE_MENTION", 6, "live_mention");
        LIVE_MENTION = userActiveFetchScene7;
        UserActiveFetchScene userActiveFetchScene8 = new UserActiveFetchScene("COMMENT_MENTION_LIST", 7, "comment_mention_list");
        COMMENT_MENTION_LIST = userActiveFetchScene8;
        UserActiveFetchScene userActiveFetchScene9 = new UserActiveFetchScene("FEED_RECOMMEND_PULL", 8, "feed_suggest");
        FEED_RECOMMEND_PULL = userActiveFetchScene9;
        UserActiveFetchScene userActiveFetchScene10 = new UserActiveFetchScene("FEED_FOLLOW_PULL", 9, "feed_follow");
        FEED_FOLLOW_PULL = userActiveFetchScene10;
        UserActiveFetchScene userActiveFetchScene11 = new UserActiveFetchScene("FEED_FAMILIAR_PULL", 10, "feed_friend");
        FEED_FAMILIAR_PULL = userActiveFetchScene11;
        UserActiveFetchScene userActiveFetchScene12 = new UserActiveFetchScene("USER_HEADER_PULL", 11, "other_profile");
        USER_HEADER_PULL = userActiveFetchScene12;
        UserActiveFetchScene userActiveFetchScene13 = new UserActiveFetchScene("USER_CALL_ICON", 12, "user_call_icon");
        USER_CALL_ICON = userActiveFetchScene13;
        UserActiveFetchScene userActiveFetchScene14 = new UserActiveFetchScene("USER_HEADER_HEARTBEAT", 13, "other_profile_heartbeat");
        USER_HEADER_HEARTBEAT = userActiveFetchScene14;
        UserActiveFetchScene userActiveFetchScene15 = new UserActiveFetchScene("FOLLOWING_LIST_PULL", 14, "following_list");
        FOLLOWING_LIST_PULL = userActiveFetchScene15;
        UserActiveFetchScene userActiveFetchScene16 = new UserActiveFetchScene("FOLLOWER_LIST_PULL", 15, "follower_list");
        FOLLOWER_LIST_PULL = userActiveFetchScene16;
        UserActiveFetchScene userActiveFetchScene17 = new UserActiveFetchScene("PUSH_PULL", 16, "push");
        PUSH_PULL = userActiveFetchScene17;
        UserActiveFetchScene userActiveFetchScene18 = new UserActiveFetchScene("VOIP", 17, "voip");
        VOIP = userActiveFetchScene18;
        UserActiveFetchScene userActiveFetchScene19 = new UserActiveFetchScene("VISITOR_LIST", 18, "visitor_list");
        VISITOR_LIST = userActiveFetchScene19;
        UserActiveFetchScene userActiveFetchScene20 = new UserActiveFetchScene("FRIEND_LIST", 19, "friend_list");
        FRIEND_LIST = userActiveFetchScene20;
        UserActiveFetchScene userActiveFetchScene21 = new UserActiveFetchScene("SOCIAL_HEARTBEAT", 20, "social_heartbeat");
        SOCIAL_HEARTBEAT = userActiveFetchScene21;
        UserActiveFetchScene userActiveFetchScene22 = new UserActiveFetchScene("FAMILIAR_FEED_IM_GREET", 21, "familiar_feed_im_greet");
        FAMILIAR_FEED_IM_GREET = userActiveFetchScene22;
        UserActiveFetchScene userActiveFetchScene23 = new UserActiveFetchScene("RECEIVE_MSG", 22, "receive_msg");
        RECEIVE_MSG = userActiveFetchScene23;
        UserActiveFetchScene userActiveFetchScene24 = new UserActiveFetchScene("PAD_FEED_WATCH_TOGETHER_GUIDE", 23, "pad_feed_watch_together_guide");
        PAD_FEED_WATCH_TOGETHER_GUIDE = userActiveFetchScene24;
        UserActiveFetchScene userActiveFetchScene25 = new UserActiveFetchScene("PAD_LONG_VIDEO_WATCH_TOGETHER_GUIDE", 24, "pad_long_video_watch_together_guide");
        PAD_LONG_VIDEO_WATCH_TOGETHER_GUIDE = userActiveFetchScene25;
        UserActiveFetchScene userActiveFetchScene26 = new UserActiveFetchScene("RECOMMEND_USER_DIALOG", 25, "recommend_user_dialog");
        RECOMMEND_USER_DIALOG = userActiveFetchScene26;
        UserActiveFetchScene userActiveFetchScene27 = new UserActiveFetchScene("FRONTIER_REFRESH", 26, "frontier_refresh");
        FRONTIER_REFRESH = userActiveFetchScene27;
        UserActiveFetchScene userActiveFetchScene28 = new UserActiveFetchScene("SESSION_GUIDE_ONLINE", 27, "session_guide_online");
        SESSION_GUIDE_ONLINE = userActiveFetchScene28;
        UserActiveFetchScene userActiveFetchScene29 = new UserActiveFetchScene("SHARE_PANEL_PULL", 28, "share_panel_pull");
        SHARE_PANEL_PULL = userActiveFetchScene29;
        UserActiveFetchScene userActiveFetchScene30 = new UserActiveFetchScene("SELECT_FRIEND_PULL", 29, "select_friend_pull");
        SELECT_FRIEND_PULL = userActiveFetchScene30;
        UserActiveFetchScene userActiveFetchScene31 = new UserActiveFetchScene("LONG_PRESS_PULL_IMITEM", 30, "long_press_list_imitem");
        LONG_PRESS_PULL_IMITEM = userActiveFetchScene31;
        UserActiveFetchScene userActiveFetchScene32 = new UserActiveFetchScene("FOLLOW_CHANGE_PULL", 31, "follow_change_pull");
        FOLLOW_CHANGE_PULL = userActiveFetchScene32;
        UserActiveFetchScene userActiveFetchScene33 = new UserActiveFetchScene("LOCAL_UPDATE", 32, "local_update");
        LOCAL_UPDATE = userActiveFetchScene33;
        UserActiveFetchScene userActiveFetchScene34 = new UserActiveFetchScene("LOCAL_OFFLINE", 33, "local_offline");
        LOCAL_OFFLINE = userActiveFetchScene34;
        UserActiveFetchScene userActiveFetchScene35 = new UserActiveFetchScene("LOCAL_CONFIG_CHANGE", 34, "local_config_change");
        LOCAL_CONFIG_CHANGE = userActiveFetchScene35;
        UserActiveFetchScene userActiveFetchScene36 = new UserActiveFetchScene("QUICK_SHARE_AT", 35, "quick_share_at");
        QUICK_SHARE_AT = userActiveFetchScene36;
        UserActiveFetchScene[] userActiveFetchSceneArr = {userActiveFetchScene, userActiveFetchScene2, userActiveFetchScene3, userActiveFetchScene4, userActiveFetchScene5, userActiveFetchScene6, userActiveFetchScene7, userActiveFetchScene8, userActiveFetchScene9, userActiveFetchScene10, userActiveFetchScene11, userActiveFetchScene12, userActiveFetchScene13, userActiveFetchScene14, userActiveFetchScene15, userActiveFetchScene16, userActiveFetchScene17, userActiveFetchScene18, userActiveFetchScene19, userActiveFetchScene20, userActiveFetchScene21, userActiveFetchScene22, userActiveFetchScene23, userActiveFetchScene24, userActiveFetchScene25, userActiveFetchScene26, userActiveFetchScene27, userActiveFetchScene28, userActiveFetchScene29, userActiveFetchScene30, userActiveFetchScene31, userActiveFetchScene32, userActiveFetchScene33, userActiveFetchScene34, userActiveFetchScene35, userActiveFetchScene36};
        $VALUES = userActiveFetchSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userActiveFetchSceneArr);
    }

    public static UserActiveFetchScene valueOf(String str) {
        return (UserActiveFetchScene) Enum.valueOf(UserActiveFetchScene.class, str);
    }

    public UserActiveFetchScene(String str, int i, String str2) {
        this.value = str2;
    }
}
