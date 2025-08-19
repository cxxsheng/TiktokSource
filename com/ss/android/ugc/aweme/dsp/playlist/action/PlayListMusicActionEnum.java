package com.ss.android.ugc.aweme.dsp.playlist.action;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PlayListMusicActionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayListMusicActionEnum[] $VALUES;
    public static final PlayListMusicActionEnum Add;
    public static final PlayListMusicActionEnum Del;
    public final int value;

    public static EnumEntries<PlayListMusicActionEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayListMusicActionEnum[] values() {
        return (PlayListMusicActionEnum[]) $VALUES.clone();
    }

    static {
        PlayListMusicActionEnum playListMusicActionEnum = new PlayListMusicActionEnum("Add", 0, 0);
        Add = playListMusicActionEnum;
        PlayListMusicActionEnum playListMusicActionEnum2 = new PlayListMusicActionEnum("Del", 1, 1);
        Del = playListMusicActionEnum2;
        PlayListMusicActionEnum[] playListMusicActionEnumArr = {playListMusicActionEnum, playListMusicActionEnum2};
        $VALUES = playListMusicActionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playListMusicActionEnumArr);
    }

    public static PlayListMusicActionEnum valueOf(String str) {
        return (PlayListMusicActionEnum) Enum.valueOf(PlayListMusicActionEnum.class, str);
    }

    public PlayListMusicActionEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
