package com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor;

import X.C1339290kqa;
import X.C1339300kqb;
import android.util.LruCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MusicAnchorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicAnchorType[] $VALUES;
    public static final C1339290kqa Companion;
    public static final MusicAnchorType FULL_SONG;
    public static final MusicAnchorType GO_DUET_SING;
    public static final MusicAnchorType MUSIC_ACTIVITY;
    public static final MusicAnchorType MUSIC_PROMOTION;
    public static final MusicAnchorType NORMAL;
    public static final MusicAnchorType QISHUI_MUSIC;
    public static final MusicAnchorType QISHUI_MUSIC_V2;
    public static final MusicAnchorType SICILY_SHOOT_POSITION;
    public static final LruCache<String, C1339300kqb> recordAnchorMap;

    public static EnumEntries<MusicAnchorType> getEntries() {
        return $ENTRIES;
    }

    public static MusicAnchorType[] values() {
        return (MusicAnchorType[]) $VALUES.clone();
    }

    static {
        MusicAnchorType musicAnchorType = new MusicAnchorType("MUSIC_ACTIVITY", 0);
        MUSIC_ACTIVITY = musicAnchorType;
        MusicAnchorType musicAnchorType2 = new MusicAnchorType("FULL_SONG", 1);
        FULL_SONG = musicAnchorType2;
        MusicAnchorType musicAnchorType3 = new MusicAnchorType("NORMAL", 2);
        NORMAL = musicAnchorType3;
        MusicAnchorType musicAnchorType4 = new MusicAnchorType("GO_DUET_SING", 3);
        GO_DUET_SING = musicAnchorType4;
        MusicAnchorType musicAnchorType5 = new MusicAnchorType("MUSIC_PROMOTION", 4);
        MUSIC_PROMOTION = musicAnchorType5;
        MusicAnchorType musicAnchorType6 = new MusicAnchorType("QISHUI_MUSIC", 5);
        QISHUI_MUSIC = musicAnchorType6;
        MusicAnchorType musicAnchorType7 = new MusicAnchorType("QISHUI_MUSIC_V2", 6);
        QISHUI_MUSIC_V2 = musicAnchorType7;
        MusicAnchorType musicAnchorType8 = new MusicAnchorType("SICILY_SHOOT_POSITION", 7);
        SICILY_SHOOT_POSITION = musicAnchorType8;
        MusicAnchorType[] musicAnchorTypeArr = {musicAnchorType, musicAnchorType2, musicAnchorType3, musicAnchorType4, musicAnchorType5, musicAnchorType6, musicAnchorType7, musicAnchorType8};
        $VALUES = musicAnchorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicAnchorTypeArr);
        Companion = new C1339290kqa();
        recordAnchorMap = new LruCache<>(3);
    }

    public static MusicAnchorType valueOf(String str) {
        return (MusicAnchorType) Enum.valueOf(MusicAnchorType.class, str);
    }

    public MusicAnchorType(String str, int i) {
    }
}
