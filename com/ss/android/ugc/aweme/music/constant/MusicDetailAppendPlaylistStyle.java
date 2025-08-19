package com.ss.android.ugc.aweme.music.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MusicDetailAppendPlaylistStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicDetailAppendPlaylistStyle[] $VALUES;
    public static final MusicDetailAppendPlaylistStyle PLAYLIST;
    public static final MusicDetailAppendPlaylistStyle SINGLE_SONG;

    public static EnumEntries<MusicDetailAppendPlaylistStyle> getEntries() {
        return $ENTRIES;
    }

    public static MusicDetailAppendPlaylistStyle[] values() {
        return (MusicDetailAppendPlaylistStyle[]) $VALUES.clone();
    }

    static {
        MusicDetailAppendPlaylistStyle musicDetailAppendPlaylistStyle = new MusicDetailAppendPlaylistStyle("SINGLE_SONG", 0);
        SINGLE_SONG = musicDetailAppendPlaylistStyle;
        MusicDetailAppendPlaylistStyle musicDetailAppendPlaylistStyle2 = new MusicDetailAppendPlaylistStyle("PLAYLIST", 1);
        PLAYLIST = musicDetailAppendPlaylistStyle2;
        MusicDetailAppendPlaylistStyle[] musicDetailAppendPlaylistStyleArr = {musicDetailAppendPlaylistStyle, musicDetailAppendPlaylistStyle2};
        $VALUES = musicDetailAppendPlaylistStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicDetailAppendPlaylistStyleArr);
    }

    public static MusicDetailAppendPlaylistStyle valueOf(String str) {
        return (MusicDetailAppendPlaylistStyle) Enum.valueOf(MusicDetailAppendPlaylistStyle.class, str);
    }

    public MusicDetailAppendPlaylistStyle(String str, int i) {
    }
}
