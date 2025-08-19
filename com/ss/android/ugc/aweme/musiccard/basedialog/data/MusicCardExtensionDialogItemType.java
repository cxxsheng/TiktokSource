package com.ss.android.ugc.aweme.musiccard.basedialog.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MusicCardExtensionDialogItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicCardExtensionDialogItemType[] $VALUES;
    public static final MusicCardExtensionDialogItemType ITEM_ALBUM_MUSIC;
    public static final MusicCardExtensionDialogItemType ITEM_DAILY_PLAYLIST_MUSIC;
    public static final MusicCardExtensionDialogItemType ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI;
    public static final MusicCardExtensionDialogItemType ITEM_MUSIC_DETAIL_PLAYLIST_MUSIC;
    public static final MusicCardExtensionDialogItemType ITEM_PLAYLIST_MUSIC;
    public static final MusicCardExtensionDialogItemType ITEM_SOCIAL_RELATION_MUSIC;
    public static final MusicCardExtensionDialogItemType TYPE_ALBUM_HEAD;
    public static final MusicCardExtensionDialogItemType TYPE_DAILY_PLAYLIST_HEAD;
    public static final MusicCardExtensionDialogItemType TYPE_EMPTY_V1_ITEM;
    public static final MusicCardExtensionDialogItemType TYPE_EMPTY_V2_ITEM;
    public static final MusicCardExtensionDialogItemType TYPE_LISTEN_LATER_HEAD;
    public static final MusicCardExtensionDialogItemType TYPE_LUNA_FAVOURITE_HEAD;
    public static final MusicCardExtensionDialogItemType TYPE_MUSIC_DETAIL_PLAYLIST_HEAD;
    public static final MusicCardExtensionDialogItemType TYPE_MUSIC_SOCIAL_RELATION_HEAD;
    public final int value;

    public static EnumEntries<MusicCardExtensionDialogItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicCardExtensionDialogItemType[] values() {
        return (MusicCardExtensionDialogItemType[]) $VALUES.clone();
    }

    static {
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = new MusicCardExtensionDialogItemType("TYPE_LUNA_FAVOURITE_HEAD", 0, 1);
        TYPE_LUNA_FAVOURITE_HEAD = musicCardExtensionDialogItemType;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType2 = new MusicCardExtensionDialogItemType("TYPE_LISTEN_LATER_HEAD", 1, 2);
        TYPE_LISTEN_LATER_HEAD = musicCardExtensionDialogItemType2;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType3 = new MusicCardExtensionDialogItemType("TYPE_DAILY_PLAYLIST_HEAD", 2, 3);
        TYPE_DAILY_PLAYLIST_HEAD = musicCardExtensionDialogItemType3;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType4 = new MusicCardExtensionDialogItemType("TYPE_ALBUM_HEAD", 3, 4);
        TYPE_ALBUM_HEAD = musicCardExtensionDialogItemType4;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType5 = new MusicCardExtensionDialogItemType("TYPE_MUSIC_DETAIL_PLAYLIST_HEAD", 4, 5);
        TYPE_MUSIC_DETAIL_PLAYLIST_HEAD = musicCardExtensionDialogItemType5;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType6 = new MusicCardExtensionDialogItemType("TYPE_MUSIC_SOCIAL_RELATION_HEAD", 5, 6);
        TYPE_MUSIC_SOCIAL_RELATION_HEAD = musicCardExtensionDialogItemType6;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType7 = new MusicCardExtensionDialogItemType("TYPE_EMPTY_V1_ITEM", 6, 100);
        TYPE_EMPTY_V1_ITEM = musicCardExtensionDialogItemType7;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType8 = new MusicCardExtensionDialogItemType("TYPE_EMPTY_V2_ITEM", 7, 101);
        TYPE_EMPTY_V2_ITEM = musicCardExtensionDialogItemType8;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType9 = new MusicCardExtensionDialogItemType("ITEM_PLAYLIST_MUSIC", 8, 201);
        ITEM_PLAYLIST_MUSIC = musicCardExtensionDialogItemType9;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType10 = new MusicCardExtensionDialogItemType("ITEM_DAILY_PLAYLIST_MUSIC", 9, 202);
        ITEM_DAILY_PLAYLIST_MUSIC = musicCardExtensionDialogItemType10;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType11 = new MusicCardExtensionDialogItemType("ITEM_ALBUM_MUSIC", 10, 203);
        ITEM_ALBUM_MUSIC = musicCardExtensionDialogItemType11;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType12 = new MusicCardExtensionDialogItemType("ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI", 11, 204);
        ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI = musicCardExtensionDialogItemType12;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType13 = new MusicCardExtensionDialogItemType("ITEM_SOCIAL_RELATION_MUSIC", 12, 205);
        ITEM_SOCIAL_RELATION_MUSIC = musicCardExtensionDialogItemType13;
        MusicCardExtensionDialogItemType musicCardExtensionDialogItemType14 = new MusicCardExtensionDialogItemType("ITEM_MUSIC_DETAIL_PLAYLIST_MUSIC", 13, 300);
        ITEM_MUSIC_DETAIL_PLAYLIST_MUSIC = musicCardExtensionDialogItemType14;
        MusicCardExtensionDialogItemType[] musicCardExtensionDialogItemTypeArr = {musicCardExtensionDialogItemType, musicCardExtensionDialogItemType2, musicCardExtensionDialogItemType3, musicCardExtensionDialogItemType4, musicCardExtensionDialogItemType5, musicCardExtensionDialogItemType6, musicCardExtensionDialogItemType7, musicCardExtensionDialogItemType8, musicCardExtensionDialogItemType9, musicCardExtensionDialogItemType10, musicCardExtensionDialogItemType11, musicCardExtensionDialogItemType12, musicCardExtensionDialogItemType13, musicCardExtensionDialogItemType14};
        $VALUES = musicCardExtensionDialogItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicCardExtensionDialogItemTypeArr);
    }

    public static MusicCardExtensionDialogItemType valueOf(String str) {
        return (MusicCardExtensionDialogItemType) Enum.valueOf(MusicCardExtensionDialogItemType.class, str);
    }

    public MusicCardExtensionDialogItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
