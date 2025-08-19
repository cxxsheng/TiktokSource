package com.ss.android.ugc.aweme.musiccard;

import X.C2196931Aro;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MusicCardExtensionDialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicCardExtensionDialogType[] $VALUES;
    public static final MusicCardExtensionDialogType ALBUM;
    public static final C2196931Aro Companion;
    public static final MusicCardExtensionDialogType DAILY_PLAYLIST;
    public static final MusicCardExtensionDialogType LISTEN_LATER;
    public static final MusicCardExtensionDialogType LUNA_FAVOURITE;
    public static final MusicCardExtensionDialogType MUSIC_DETAIL_PLAYLIST;
    public static final MusicCardExtensionDialogType SOCIAL_RELATION;
    public final int type;

    public static EnumEntries<MusicCardExtensionDialogType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MusicCardExtensionDialogType[] values() {
        return (MusicCardExtensionDialogType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Aro] */
    static {
        MusicCardExtensionDialogType musicCardExtensionDialogType = new MusicCardExtensionDialogType("DAILY_PLAYLIST", 0, 1);
        DAILY_PLAYLIST = musicCardExtensionDialogType;
        MusicCardExtensionDialogType musicCardExtensionDialogType2 = new MusicCardExtensionDialogType("ALBUM", 1, 2);
        ALBUM = musicCardExtensionDialogType2;
        MusicCardExtensionDialogType musicCardExtensionDialogType3 = new MusicCardExtensionDialogType("LUNA_FAVOURITE", 2, 3);
        LUNA_FAVOURITE = musicCardExtensionDialogType3;
        MusicCardExtensionDialogType musicCardExtensionDialogType4 = new MusicCardExtensionDialogType("LISTEN_LATER", 3, 4);
        LISTEN_LATER = musicCardExtensionDialogType4;
        MusicCardExtensionDialogType musicCardExtensionDialogType5 = new MusicCardExtensionDialogType("MUSIC_DETAIL_PLAYLIST", 4, 5);
        MUSIC_DETAIL_PLAYLIST = musicCardExtensionDialogType5;
        MusicCardExtensionDialogType musicCardExtensionDialogType6 = new MusicCardExtensionDialogType("SOCIAL_RELATION", 5, 6);
        SOCIAL_RELATION = musicCardExtensionDialogType6;
        MusicCardExtensionDialogType[] musicCardExtensionDialogTypeArr = {musicCardExtensionDialogType, musicCardExtensionDialogType2, musicCardExtensionDialogType3, musicCardExtensionDialogType4, musicCardExtensionDialogType5, musicCardExtensionDialogType6};
        $VALUES = musicCardExtensionDialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicCardExtensionDialogTypeArr);
        Companion = new Object() { // from class: X.1Aro
        };
    }

    public static MusicCardExtensionDialogType valueOf(String str) {
        return (MusicCardExtensionDialogType) Enum.valueOf(MusicCardExtensionDialogType.class, str);
    }

    public MusicCardExtensionDialogType(String str, int i, int i2) {
        this.type = i2;
    }
}
