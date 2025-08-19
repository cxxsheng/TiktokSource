package com.ss.android.ugc.aweme.im.streak.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class StreakSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StreakSceneType[] $VALUES;
    public static final StreakSceneType STREAK_SCENE_CAMERA_EDIT_PAGE_SHARE;
    public static final StreakSceneType STREAK_SCENE_CHATROOM_TITLE;
    public static final StreakSceneType STREAK_SCENE_CHAT_SETTING_INVITE;
    public static final StreakSceneType STREAK_SCENE_CLOSE_FRIEND_MOMENT;
    public static final StreakSceneType STREAK_SCENE_CREATE_GROUP;
    public static final StreakSceneType STREAK_SCENE_FRIEND_LIST;
    public static final StreakSceneType STREAK_SCENE_HAS_JOIN_GROUP;
    public static final StreakSceneType STREAK_SCENE_INNER_PUSH;
    public static final StreakSceneType STREAK_SCENE_LONG_PRESS_PANEL;
    public static final StreakSceneType STREAK_SCENE_MESSAGE_PRESS_PANEL;
    public static final StreakSceneType STREAK_SCENE_MESSAGE_SEARCH;
    public static final StreakSceneType STREAK_SCENE_NOTIFICATION;
    public static final StreakSceneType STREAK_SCENE_PROFILE_VISIT;
    public static final StreakSceneType STREAK_SCENE_SESSION_CELL;
    public static final StreakSceneType STREAK_SCENE_SESSION_SETTING;
    public static final StreakSceneType STREAK_SCENE_SHARE_PANEL;
    public final int type;

    public static EnumEntries<StreakSceneType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static StreakSceneType[] values() {
        return (StreakSceneType[]) $VALUES.clone();
    }

    static {
        StreakSceneType streakSceneType = new StreakSceneType("STREAK_SCENE_CHATROOM_TITLE", 0, 0);
        STREAK_SCENE_CHATROOM_TITLE = streakSceneType;
        StreakSceneType streakSceneType2 = new StreakSceneType("STREAK_SCENE_SESSION_CELL", 1, 1);
        STREAK_SCENE_SESSION_CELL = streakSceneType2;
        StreakSceneType streakSceneType3 = new StreakSceneType("STREAK_SCENE_MESSAGE_SEARCH", 2, 2);
        STREAK_SCENE_MESSAGE_SEARCH = streakSceneType3;
        StreakSceneType streakSceneType4 = new StreakSceneType("STREAK_SCENE_CHAT_SETTING_INVITE", 3, 3);
        STREAK_SCENE_CHAT_SETTING_INVITE = streakSceneType4;
        StreakSceneType streakSceneType5 = new StreakSceneType("STREAK_SCENE_CAMERA_EDIT_PAGE_SHARE", 4, 4);
        STREAK_SCENE_CAMERA_EDIT_PAGE_SHARE = streakSceneType5;
        StreakSceneType streakSceneType6 = new StreakSceneType("STREAK_SCENE_HAS_JOIN_GROUP", 5, 5);
        STREAK_SCENE_HAS_JOIN_GROUP = streakSceneType6;
        StreakSceneType streakSceneType7 = new StreakSceneType("STREAK_SCENE_CREATE_GROUP", 6, 6);
        STREAK_SCENE_CREATE_GROUP = streakSceneType7;
        StreakSceneType streakSceneType8 = new StreakSceneType("STREAK_SCENE_MESSAGE_PRESS_PANEL", 7, 7);
        STREAK_SCENE_MESSAGE_PRESS_PANEL = streakSceneType8;
        StreakSceneType streakSceneType9 = new StreakSceneType("STREAK_SCENE_PROFILE_VISIT", 8, 8);
        STREAK_SCENE_PROFILE_VISIT = streakSceneType9;
        StreakSceneType streakSceneType10 = new StreakSceneType("STREAK_SCENE_CLOSE_FRIEND_MOMENT", 9, 9);
        STREAK_SCENE_CLOSE_FRIEND_MOMENT = streakSceneType10;
        StreakSceneType streakSceneType11 = new StreakSceneType("STREAK_SCENE_FRIEND_LIST", 10, 10);
        STREAK_SCENE_FRIEND_LIST = streakSceneType11;
        StreakSceneType streakSceneType12 = new StreakSceneType("STREAK_SCENE_NOTIFICATION", 11, 11);
        STREAK_SCENE_NOTIFICATION = streakSceneType12;
        StreakSceneType streakSceneType13 = new StreakSceneType("STREAK_SCENE_INNER_PUSH", 12, 12);
        STREAK_SCENE_INNER_PUSH = streakSceneType13;
        StreakSceneType streakSceneType14 = new StreakSceneType("STREAK_SCENE_LONG_PRESS_PANEL", 13, 13);
        STREAK_SCENE_LONG_PRESS_PANEL = streakSceneType14;
        StreakSceneType streakSceneType15 = new StreakSceneType("STREAK_SCENE_SHARE_PANEL", 14, 14);
        STREAK_SCENE_SHARE_PANEL = streakSceneType15;
        StreakSceneType streakSceneType16 = new StreakSceneType("STREAK_SCENE_SESSION_SETTING", 15, 15);
        STREAK_SCENE_SESSION_SETTING = streakSceneType16;
        StreakSceneType[] streakSceneTypeArr = {streakSceneType, streakSceneType2, streakSceneType3, streakSceneType4, streakSceneType5, streakSceneType6, streakSceneType7, streakSceneType8, streakSceneType9, streakSceneType10, streakSceneType11, streakSceneType12, streakSceneType13, streakSceneType14, streakSceneType15, streakSceneType16};
        $VALUES = streakSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(streakSceneTypeArr);
    }

    public static StreakSceneType valueOf(String str) {
        return (StreakSceneType) Enum.valueOf(StreakSceneType.class, str);
    }

    public StreakSceneType(String str, int i, int i2) {
        this.type = i2;
    }
}
