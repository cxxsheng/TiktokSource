package com.ss.android.ugc.aweme.music.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MusicDetailClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicDetailClickArea[] $VALUES;
    public static final MusicDetailClickArea Arrow;
    public static final MusicDetailClickArea Author;
    public static final MusicDetailClickArea Blank;
    public static final MusicDetailClickArea HotChart;
    public static final MusicDetailClickArea MatchedSong;
    public static final MusicDetailClickArea PlayIcon;
    public static final MusicDetailClickArea SongCover;
    public static final MusicDetailClickArea SongTitle;
    public final String value;

    public static EnumEntries<MusicDetailClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MusicDetailClickArea[] values() {
        return (MusicDetailClickArea[]) $VALUES.clone();
    }

    static {
        MusicDetailClickArea musicDetailClickArea = new MusicDetailClickArea("SongCover", 0, "song_cover");
        SongCover = musicDetailClickArea;
        MusicDetailClickArea musicDetailClickArea2 = new MusicDetailClickArea("PlayIcon", 1, "play_icon");
        PlayIcon = musicDetailClickArea2;
        MusicDetailClickArea musicDetailClickArea3 = new MusicDetailClickArea("SongTitle", 2, "song_title");
        SongTitle = musicDetailClickArea3;
        MusicDetailClickArea musicDetailClickArea4 = new MusicDetailClickArea("Author", 3, "author");
        Author = musicDetailClickArea4;
        MusicDetailClickArea musicDetailClickArea5 = new MusicDetailClickArea("HotChart", 4, "hot_chart");
        HotChart = musicDetailClickArea5;
        MusicDetailClickArea musicDetailClickArea6 = new MusicDetailClickArea("Arrow", 5, "arrow");
        Arrow = musicDetailClickArea6;
        MusicDetailClickArea musicDetailClickArea7 = new MusicDetailClickArea("Blank", 6, "blank");
        Blank = musicDetailClickArea7;
        MusicDetailClickArea musicDetailClickArea8 = new MusicDetailClickArea("MatchedSong", 7, "matched_song");
        MatchedSong = musicDetailClickArea8;
        MusicDetailClickArea[] musicDetailClickAreaArr = {musicDetailClickArea, musicDetailClickArea2, musicDetailClickArea3, musicDetailClickArea4, musicDetailClickArea5, musicDetailClickArea6, musicDetailClickArea7, musicDetailClickArea8};
        $VALUES = musicDetailClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicDetailClickAreaArr);
    }

    public static MusicDetailClickArea valueOf(String str) {
        return (MusicDetailClickArea) Enum.valueOf(MusicDetailClickArea.class, str);
    }

    public MusicDetailClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
