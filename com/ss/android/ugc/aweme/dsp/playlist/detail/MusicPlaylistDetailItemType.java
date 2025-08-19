package com.ss.android.ugc.aweme.dsp.playlist.detail;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class MusicPlaylistDetailItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicPlaylistDetailItemType[] $VALUES;
    public static final MusicPlaylistDetailItemType ITEM_HEAD;
    public static final MusicPlaylistDetailItemType ITEM_MUSIC;
    public static final MusicPlaylistDetailItemType ITEM_TEXT_HEAD;
    public final int value;

    public static EnumEntries<MusicPlaylistDetailItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicPlaylistDetailItemType[] values() {
        return (MusicPlaylistDetailItemType[]) $VALUES.clone();
    }

    static {
        MusicPlaylistDetailItemType musicPlaylistDetailItemType = new MusicPlaylistDetailItemType("ITEM_HEAD", 0, 100);
        ITEM_HEAD = musicPlaylistDetailItemType;
        MusicPlaylistDetailItemType musicPlaylistDetailItemType2 = new MusicPlaylistDetailItemType("ITEM_MUSIC", 1, CameraPositionSearchWaitTime.DEFAULT);
        ITEM_MUSIC = musicPlaylistDetailItemType2;
        MusicPlaylistDetailItemType musicPlaylistDetailItemType3 = new MusicPlaylistDetailItemType("ITEM_TEXT_HEAD", 2, 300);
        ITEM_TEXT_HEAD = musicPlaylistDetailItemType3;
        MusicPlaylistDetailItemType[] musicPlaylistDetailItemTypeArr = {musicPlaylistDetailItemType, musicPlaylistDetailItemType2, musicPlaylistDetailItemType3};
        $VALUES = musicPlaylistDetailItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicPlaylistDetailItemTypeArr);
    }

    public static MusicPlaylistDetailItemType valueOf(String str) {
        return (MusicPlaylistDetailItemType) Enum.valueOf(MusicPlaylistDetailItemType.class, str);
    }

    public MusicPlaylistDetailItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
