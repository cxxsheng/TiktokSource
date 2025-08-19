package com.ss.android.ugc.aweme.player.queue;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class PlayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayMode[] $VALUES;
    public static final PlayMode LIST_LOOP;
    public static final PlayMode SEQUENCE;
    public static final PlayMode SHUFFLE;
    public static final PlayMode SINGLE_LOOP;

    public static EnumEntries<PlayMode> getEntries() {
        return $ENTRIES;
    }

    public static PlayMode[] values() {
        return (PlayMode[]) $VALUES.clone();
    }

    static {
        PlayMode playMode = new PlayMode("SEQUENCE", 0);
        SEQUENCE = playMode;
        PlayMode playMode2 = new PlayMode("LIST_LOOP", 1);
        LIST_LOOP = playMode2;
        PlayMode playMode3 = new PlayMode("SINGLE_LOOP", 2);
        SINGLE_LOOP = playMode3;
        PlayMode playMode4 = new PlayMode("SHUFFLE", 3);
        SHUFFLE = playMode4;
        PlayMode[] playModeArr = {playMode, playMode2, playMode3, playMode4};
        $VALUES = playModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playModeArr);
    }

    public static PlayMode valueOf(String str) {
        return (PlayMode) Enum.valueOf(PlayMode.class, str);
    }

    public PlayMode(String str, int i) {
    }
}
