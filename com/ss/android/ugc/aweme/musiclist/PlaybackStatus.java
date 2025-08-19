package com.ss.android.ugc.aweme.musiclist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlaybackStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaybackStatus[] $VALUES;
    public static final PlaybackStatus PAUSE;
    public static final PlaybackStatus PLAYING;
    public static final PlaybackStatus PREPARE;
    public static final PlaybackStatus START;
    public static final PlaybackStatus STOPPED;

    public static EnumEntries<PlaybackStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlaybackStatus[] values() {
        return (PlaybackStatus[]) $VALUES.clone();
    }

    static {
        PlaybackStatus playbackStatus = new PlaybackStatus("PREPARE", 0);
        PREPARE = playbackStatus;
        PlaybackStatus playbackStatus2 = new PlaybackStatus("START", 1);
        START = playbackStatus2;
        PlaybackStatus playbackStatus3 = new PlaybackStatus("PLAYING", 2);
        PLAYING = playbackStatus3;
        PlaybackStatus playbackStatus4 = new PlaybackStatus("PAUSE", 3);
        PAUSE = playbackStatus4;
        PlaybackStatus playbackStatus5 = new PlaybackStatus("STOPPED", 4);
        STOPPED = playbackStatus5;
        PlaybackStatus[] playbackStatusArr = {playbackStatus, playbackStatus2, playbackStatus3, playbackStatus4, playbackStatus5};
        $VALUES = playbackStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playbackStatusArr);
    }

    public static PlaybackStatus valueOf(String str) {
        return (PlaybackStatus) Enum.valueOf(PlaybackStatus.class, str);
    }

    public PlaybackStatus(String str, int i) {
    }
}
