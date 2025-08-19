package com.bytedance.android.livesdk.vscore_api.tab;

import X.C1888207Kz;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class MultiTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiTabType[] $VALUES;
    public static final MultiTabType ACTIVITY_TAB;
    public static final MultiTabType BROADCAST_TAB;
    public static final MultiTabType CHANNEL_CHAT_TAB;
    public static final C1888207Kz Companion;
    public static final MultiTabType FESTIVAL_TAB;
    public static final MultiTabType GAME_DATA_TAB;
    public static final MultiTabType HIGHLIGHTS_TAB;
    public static final MultiTabType HOTSPOT_TAB;
    public static final MultiTabType LINE_UP_TAB;
    public static final MultiTabType MEDAL_TAB;
    public static final MultiTabType NONE;
    public static final MultiTabType PREDICTED_TAB;
    public static final MultiTabType PUBLIC_INTERACT_TAB;
    public static final MultiTabType REPLAY_TAB;
    public static final MultiTabType SCHEDULE_TAB;
    public final String logParam;
    public final long tabId;
    public final String title;

    public static EnumEntries<MultiTabType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final MultiTabType getTabClassWithId(long j) {
        Companion.getClass();
        return C1888207Kz.LIZ(j);
    }

    public final String getLogParam() {
        return this.logParam;
    }

    public final long getTabId() {
        return this.tabId;
    }

    public final String getTitle() {
        return this.title;
    }

    public static MultiTabType[] values() {
        return (MultiTabType[]) $VALUES.clone();
    }

    static {
        MultiTabType multiTabType = new MultiTabType(0, 0L, "PUBLIC_INTERACT_TAB", "interactive", "直播");
        PUBLIC_INTERACT_TAB = multiTabType;
        MultiTabType multiTabType2 = new MultiTabType(1, 1L, "LINE_UP_TAB", "line_up", "阵容");
        LINE_UP_TAB = multiTabType2;
        MultiTabType multiTabType3 = new MultiTabType(2, 2L, "GAME_DATA_TAB", "game_data", "赛况");
        GAME_DATA_TAB = multiTabType3;
        MultiTabType multiTabType4 = new MultiTabType(3, 3L, "PREDICTED_TAB", "predicted", "预测");
        PREDICTED_TAB = multiTabType4;
        MultiTabType multiTabType5 = new MultiTabType(4, 4L, "HIGHLIGHTS_TAB", "highlights", "看点");
        HIGHLIGHTS_TAB = multiTabType5;
        MultiTabType multiTabType6 = new MultiTabType(5, 5L, "REPLAY_TAB", "replay", "回放");
        REPLAY_TAB = multiTabType6;
        MultiTabType multiTabType7 = new MultiTabType(6, 6L, "SCHEDULE_TAB", "yyh_game_schedule", "赛程");
        SCHEDULE_TAB = multiTabType7;
        MultiTabType multiTabType8 = new MultiTabType(7, 7L, "MEDAL_TAB", "yyh_medal", "奖牌");
        MEDAL_TAB = multiTabType8;
        MultiTabType multiTabType9 = new MultiTabType(8, 8L, "HOTSPOT_TAB", "yyh_hotspot", "热点");
        HOTSPOT_TAB = multiTabType9;
        MultiTabType multiTabType10 = new MultiTabType(9, 9L, "FESTIVAL_TAB", "vs_springfestival", "新春季");
        FESTIVAL_TAB = multiTabType10;
        MultiTabType multiTabType11 = new MultiTabType(10, 10L, "CHANNEL_CHAT_TAB", "chat", "聊天");
        CHANNEL_CHAT_TAB = multiTabType11;
        MultiTabType multiTabType12 = new MultiTabType(11, -1L, "NONE", "none", "无");
        NONE = multiTabType12;
        MultiTabType multiTabType13 = new MultiTabType(12, 500L, "ACTIVITY_TAB", "vs_activity", "活动");
        ACTIVITY_TAB = multiTabType13;
        MultiTabType multiTabType14 = new MultiTabType(13, 501L, "BROADCAST_TAB", "vs_more_live", "排播");
        BROADCAST_TAB = multiTabType14;
        MultiTabType[] multiTabTypeArr = {multiTabType, multiTabType2, multiTabType3, multiTabType4, multiTabType5, multiTabType6, multiTabType7, multiTabType8, multiTabType9, multiTabType10, multiTabType11, multiTabType12, multiTabType13, multiTabType14};
        $VALUES = multiTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiTabTypeArr);
        Companion = new C1888207Kz();
    }

    public static MultiTabType valueOf(String str) {
        return (MultiTabType) Enum.valueOf(MultiTabType.class, str);
    }

    public MultiTabType(int i, long j, String str, String str2, String str3) {
        this.tabId = j;
        this.logParam = str2;
        this.title = str3;
    }
}
