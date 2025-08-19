package com.ss.android.ugc.aweme.dsp.playlist.dispatch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlaylistChangeActionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaylistChangeActionEnum[] $VALUES;
    public static final PlaylistChangeActionEnum BASE_INFO;
    public static final PlaylistChangeActionEnum COLLECT_STATUS_CHANGE;
    public static final PlaylistChangeActionEnum COVER_CHANGE;
    public static final PlaylistChangeActionEnum DETAIL_INFO_POST;

    public static EnumEntries<PlaylistChangeActionEnum> getEntries() {
        return $ENTRIES;
    }

    public static PlaylistChangeActionEnum[] values() {
        return (PlaylistChangeActionEnum[]) $VALUES.clone();
    }

    static {
        PlaylistChangeActionEnum playlistChangeActionEnum = new PlaylistChangeActionEnum("COLLECT_STATUS_CHANGE", 0);
        COLLECT_STATUS_CHANGE = playlistChangeActionEnum;
        PlaylistChangeActionEnum playlistChangeActionEnum2 = new PlaylistChangeActionEnum("COVER_CHANGE", 1);
        COVER_CHANGE = playlistChangeActionEnum2;
        PlaylistChangeActionEnum playlistChangeActionEnum3 = new PlaylistChangeActionEnum("BASE_INFO", 2);
        BASE_INFO = playlistChangeActionEnum3;
        PlaylistChangeActionEnum playlistChangeActionEnum4 = new PlaylistChangeActionEnum("DETAIL_INFO_POST", 3);
        DETAIL_INFO_POST = playlistChangeActionEnum4;
        PlaylistChangeActionEnum[] playlistChangeActionEnumArr = {playlistChangeActionEnum, playlistChangeActionEnum2, playlistChangeActionEnum3, playlistChangeActionEnum4};
        $VALUES = playlistChangeActionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playlistChangeActionEnumArr);
    }

    public static PlaylistChangeActionEnum valueOf(String str) {
        return (PlaylistChangeActionEnum) Enum.valueOf(PlaylistChangeActionEnum.class, str);
    }

    public PlaylistChangeActionEnum(String str, int i) {
    }
}
