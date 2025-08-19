package com.ss.android.ugc.aweme.dsp.luna.event;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DirectToLunaClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectToLunaClickArea[] $VALUES;
    public static final DirectToLunaClickArea ARTIST_LIST;
    public static final DirectToLunaClickArea BLANK;
    public static final DirectToLunaClickArea BUTTON;
    public static final DirectToLunaClickArea CANCEL;
    public static final DirectToLunaClickArea CLOSE;
    public static final DirectToLunaClickArea COMMENT;
    public static final DirectToLunaClickArea CONFIRM;
    public static final DirectToLunaClickArea CONFIRM_CANCEL_DOWNLOAD;
    public static final DirectToLunaClickArea DOWNLOAD;
    public static final DirectToLunaClickArea DOWNLOAD_PAUSE;
    public static final DirectToLunaClickArea DURATION_DOWNLOAD;
    public static final DirectToLunaClickArea EXIT;
    public static final DirectToLunaClickArea GUEST_OFF;
    public static final DirectToLunaClickArea GUEST_ON;
    public static final DirectToLunaClickArea INSTALL;
    public static final DirectToLunaClickArea LISTEN_IN_AWEME;
    public static final DirectToLunaClickArea PLAY;
    public static final DirectToLunaClickArea PLAY_ALL_SONGS;
    public static final DirectToLunaClickArea PLAY_SINGLE_SONG;
    public static final DirectToLunaClickArea SIMILAR_SONG;
    public static final DirectToLunaClickArea TOAST;
    public static final DirectToLunaClickArea TO_LUNA;
    public static final DirectToLunaClickArea TRY_MINI;
    public static final DirectToLunaClickArea VIP;
    public final String value;

    public static EnumEntries<DirectToLunaClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DirectToLunaClickArea[] values() {
        return (DirectToLunaClickArea[]) $VALUES.clone();
    }

    static {
        DirectToLunaClickArea directToLunaClickArea = new DirectToLunaClickArea("BUTTON", 0, "button");
        BUTTON = directToLunaClickArea;
        DirectToLunaClickArea directToLunaClickArea2 = new DirectToLunaClickArea("EXIT", 1, "exit");
        EXIT = directToLunaClickArea2;
        DirectToLunaClickArea directToLunaClickArea3 = new DirectToLunaClickArea("CANCEL", 2, "cancel");
        CANCEL = directToLunaClickArea3;
        DirectToLunaClickArea directToLunaClickArea4 = new DirectToLunaClickArea("CLOSE", 3, "close");
        CLOSE = directToLunaClickArea4;
        DirectToLunaClickArea directToLunaClickArea5 = new DirectToLunaClickArea("CONFIRM", 4, "confirm");
        CONFIRM = directToLunaClickArea5;
        DirectToLunaClickArea directToLunaClickArea6 = new DirectToLunaClickArea("TOAST", 5, "toast");
        TOAST = directToLunaClickArea6;
        DirectToLunaClickArea directToLunaClickArea7 = new DirectToLunaClickArea("BLANK", 6, "blank");
        BLANK = directToLunaClickArea7;
        DirectToLunaClickArea directToLunaClickArea8 = new DirectToLunaClickArea("VIP", 7, "vip");
        VIP = directToLunaClickArea8;
        DirectToLunaClickArea directToLunaClickArea9 = new DirectToLunaClickArea("PLAY", 8, "play");
        PLAY = directToLunaClickArea9;
        DirectToLunaClickArea directToLunaClickArea10 = new DirectToLunaClickArea("SIMILAR_SONG", 9, "similar_songs");
        SIMILAR_SONG = directToLunaClickArea10;
        DirectToLunaClickArea directToLunaClickArea11 = new DirectToLunaClickArea("INSTALL", 10, "install");
        INSTALL = directToLunaClickArea11;
        DirectToLunaClickArea directToLunaClickArea12 = new DirectToLunaClickArea("DOWNLOAD", 11, "download");
        DOWNLOAD = directToLunaClickArea12;
        DirectToLunaClickArea directToLunaClickArea13 = new DirectToLunaClickArea("DOWNLOAD_PAUSE", 12, "download_pause");
        DOWNLOAD_PAUSE = directToLunaClickArea13;
        DirectToLunaClickArea directToLunaClickArea14 = new DirectToLunaClickArea("DURATION_DOWNLOAD", 13, "duration_download");
        DURATION_DOWNLOAD = directToLunaClickArea14;
        DirectToLunaClickArea directToLunaClickArea15 = new DirectToLunaClickArea("CONFIRM_CANCEL_DOWNLOAD", 14, "confirm_cancel_download");
        CONFIRM_CANCEL_DOWNLOAD = directToLunaClickArea15;
        DirectToLunaClickArea directToLunaClickArea16 = new DirectToLunaClickArea("COMMENT", 15, UGCMonitor.EVENT_COMMENT);
        COMMENT = directToLunaClickArea16;
        DirectToLunaClickArea directToLunaClickArea17 = new DirectToLunaClickArea("TO_LUNA", 16, "to_luna");
        TO_LUNA = directToLunaClickArea17;
        DirectToLunaClickArea directToLunaClickArea18 = new DirectToLunaClickArea("TRY_MINI", 17, "try_mini");
        TRY_MINI = directToLunaClickArea18;
        DirectToLunaClickArea directToLunaClickArea19 = new DirectToLunaClickArea("GUEST_OFF", 18, "guest_off");
        GUEST_OFF = directToLunaClickArea19;
        DirectToLunaClickArea directToLunaClickArea20 = new DirectToLunaClickArea("LISTEN_IN_AWEME", 19, "listen_in_aweme_title");
        LISTEN_IN_AWEME = directToLunaClickArea20;
        DirectToLunaClickArea directToLunaClickArea21 = new DirectToLunaClickArea("GUEST_ON", 20, "guest_on");
        GUEST_ON = directToLunaClickArea21;
        DirectToLunaClickArea directToLunaClickArea22 = new DirectToLunaClickArea("PLAY_SINGLE_SONG", 21, "song_single");
        PLAY_SINGLE_SONG = directToLunaClickArea22;
        DirectToLunaClickArea directToLunaClickArea23 = new DirectToLunaClickArea("PLAY_ALL_SONGS", 22, "song_all");
        PLAY_ALL_SONGS = directToLunaClickArea23;
        DirectToLunaClickArea directToLunaClickArea24 = new DirectToLunaClickArea("ARTIST_LIST", 23, "artist_list");
        ARTIST_LIST = directToLunaClickArea24;
        DirectToLunaClickArea[] directToLunaClickAreaArr = {directToLunaClickArea, directToLunaClickArea2, directToLunaClickArea3, directToLunaClickArea4, directToLunaClickArea5, directToLunaClickArea6, directToLunaClickArea7, directToLunaClickArea8, directToLunaClickArea9, directToLunaClickArea10, directToLunaClickArea11, directToLunaClickArea12, directToLunaClickArea13, directToLunaClickArea14, directToLunaClickArea15, directToLunaClickArea16, directToLunaClickArea17, directToLunaClickArea18, directToLunaClickArea19, directToLunaClickArea20, directToLunaClickArea21, directToLunaClickArea22, directToLunaClickArea23, directToLunaClickArea24};
        $VALUES = directToLunaClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directToLunaClickAreaArr);
    }

    public static DirectToLunaClickArea valueOf(String str) {
        return (DirectToLunaClickArea) Enum.valueOf(DirectToLunaClickArea.class, str);
    }

    public DirectToLunaClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
