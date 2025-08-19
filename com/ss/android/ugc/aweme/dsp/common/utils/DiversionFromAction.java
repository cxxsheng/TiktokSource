package com.ss.android.ugc.aweme.dsp.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DiversionFromAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiversionFromAction[] $VALUES;
    public static final DiversionFromAction BUTTON;
    public static final DiversionFromAction COMMENT_LIKE;
    public static final DiversionFromAction DEFAULT;
    public static final DiversionFromAction MINI_ANNUAL_ACTIVITY;
    public static final DiversionFromAction MINI_COPYRIGHT_POP;
    public static final DiversionFromAction MINI_DAILY_PLAYLIST;
    public static final DiversionFromAction MINI_FRIEND_ANCHOR;
    public static final DiversionFromAction MINI_INTERCEPT_PLAY_GUIDE_DIALOG;
    public static final DiversionFromAction MINI_LUNA_FREE_VIP_POPUP;
    public static final DiversionFromAction MINI_LUNA_VIP_INTERCEPT_POPUP;
    public static final DiversionFromAction MINI_PLAY_BOTTOM_BAR;
    public static final DiversionFromAction MINI_REGULAR_ANCHOR;
    public static final DiversionFromAction MINI_REGULAR_POP;
    public static final DiversionFromAction MINI_VIP_REGULAR_ANCHOR;
    public static final DiversionFromAction MUSIC_CARD;
    public static final DiversionFromAction TO_LUNA;
    public static final DiversionFromAction TO_LUNA_PLAY_MORE;
    public static final DiversionFromAction TO_LUNA_PLAY_MORE_BTN;
    public static final DiversionFromAction TO_LUNA_PLAY_MORE_SONG;
    public static final DiversionFromAction VIP_SONG;
    public final String from;

    public static EnumEntries<DiversionFromAction> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static DiversionFromAction[] values() {
        return (DiversionFromAction[]) $VALUES.clone();
    }

    static {
        DiversionFromAction diversionFromAction = new DiversionFromAction("DEFAULT", 0, "");
        DEFAULT = diversionFromAction;
        DiversionFromAction diversionFromAction2 = new DiversionFromAction("BUTTON", 1, "btn");
        BUTTON = diversionFromAction2;
        DiversionFromAction diversionFromAction3 = new DiversionFromAction("COMMENT_LIKE", 2, "comment_like");
        COMMENT_LIKE = diversionFromAction3;
        DiversionFromAction diversionFromAction4 = new DiversionFromAction("VIP_SONG", 3, "vip_song");
        VIP_SONG = diversionFromAction4;
        DiversionFromAction diversionFromAction5 = new DiversionFromAction("MINI_REGULAR_ANCHOR", 4, "mini_regular_anchor");
        MINI_REGULAR_ANCHOR = diversionFromAction5;
        DiversionFromAction diversionFromAction6 = new DiversionFromAction("MINI_VIP_REGULAR_ANCHOR", 5, "mini_vip_regular_anchor");
        MINI_VIP_REGULAR_ANCHOR = diversionFromAction6;
        DiversionFromAction diversionFromAction7 = new DiversionFromAction("TO_LUNA_PLAY_MORE_BTN", 6, "to_luna_play_more_btn");
        TO_LUNA_PLAY_MORE_BTN = diversionFromAction7;
        DiversionFromAction diversionFromAction8 = new DiversionFromAction("TO_LUNA_PLAY_MORE_SONG", 7, "to_luna_play_more_song");
        TO_LUNA_PLAY_MORE_SONG = diversionFromAction8;
        DiversionFromAction diversionFromAction9 = new DiversionFromAction("TO_LUNA_PLAY_MORE", 8, "to_luna_play_more");
        TO_LUNA_PLAY_MORE = diversionFromAction9;
        DiversionFromAction diversionFromAction10 = new DiversionFromAction("MINI_REGULAR_POP", 9, "mini_regular_pop");
        MINI_REGULAR_POP = diversionFromAction10;
        DiversionFromAction diversionFromAction11 = new DiversionFromAction("TO_LUNA", 10, "to_luna");
        TO_LUNA = diversionFromAction11;
        DiversionFromAction diversionFromAction12 = new DiversionFromAction("MINI_COPYRIGHT_POP", 11, "mini_copyright_pop");
        MINI_COPYRIGHT_POP = diversionFromAction12;
        DiversionFromAction diversionFromAction13 = new DiversionFromAction("MINI_PLAY_BOTTOM_BAR", 12, "bottom_guide_bar");
        MINI_PLAY_BOTTOM_BAR = diversionFromAction13;
        DiversionFromAction diversionFromAction14 = new DiversionFromAction("MUSIC_CARD", 13, "music_card");
        MUSIC_CARD = diversionFromAction14;
        DiversionFromAction diversionFromAction15 = new DiversionFromAction("MINI_DAILY_PLAYLIST", 14, "mini_daily_playlist");
        MINI_DAILY_PLAYLIST = diversionFromAction15;
        DiversionFromAction diversionFromAction16 = new DiversionFromAction("MINI_LUNA_VIP_INTERCEPT_POPUP", 15, "mini_luna_vip_intercept_popup");
        MINI_LUNA_VIP_INTERCEPT_POPUP = diversionFromAction16;
        DiversionFromAction diversionFromAction17 = new DiversionFromAction("MINI_LUNA_FREE_VIP_POPUP", 16, "mini_luna_free_vip_popup");
        MINI_LUNA_FREE_VIP_POPUP = diversionFromAction17;
        DiversionFromAction diversionFromAction18 = new DiversionFromAction("MINI_ANNUAL_ACTIVITY", 17, "year_end_2024");
        MINI_ANNUAL_ACTIVITY = diversionFromAction18;
        DiversionFromAction diversionFromAction19 = new DiversionFromAction("MINI_FRIEND_ANCHOR", 18, "mini_friend_playlist");
        MINI_FRIEND_ANCHOR = diversionFromAction19;
        DiversionFromAction diversionFromAction20 = new DiversionFromAction("MINI_INTERCEPT_PLAY_GUIDE_DIALOG", 19, "im_share_mini_player_pop");
        MINI_INTERCEPT_PLAY_GUIDE_DIALOG = diversionFromAction20;
        DiversionFromAction[] diversionFromActionArr = {diversionFromAction, diversionFromAction2, diversionFromAction3, diversionFromAction4, diversionFromAction5, diversionFromAction6, diversionFromAction7, diversionFromAction8, diversionFromAction9, diversionFromAction10, diversionFromAction11, diversionFromAction12, diversionFromAction13, diversionFromAction14, diversionFromAction15, diversionFromAction16, diversionFromAction17, diversionFromAction18, diversionFromAction19, diversionFromAction20};
        $VALUES = diversionFromActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diversionFromActionArr);
    }

    public static DiversionFromAction valueOf(String str) {
        return (DiversionFromAction) Enum.valueOf(DiversionFromAction.class, str);
    }

    public DiversionFromAction(String str, int i, String str2) {
        this.from = str2;
    }
}
