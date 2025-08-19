package com.ss.android.ugc.aweme.im.feedguide.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class PlayEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayEvent[] $VALUES;
    public static final PlayEvent DIGG;
    public static final PlayEvent PERSIST;
    public static final PlayEvent PLAYCOMPLETE;
    public static final PlayEvent PLAYXS;
    public final String value;

    public static EnumEntries<PlayEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlayEvent[] values() {
        return (PlayEvent[]) $VALUES.clone();
    }

    static {
        PlayEvent playEvent = new PlayEvent("DIGG", 0, "like");
        DIGG = playEvent;
        PlayEvent playEvent2 = new PlayEvent("PLAYXS", 1, "play_time");
        PLAYXS = playEvent2;
        PlayEvent playEvent3 = new PlayEvent("PLAYCOMPLETE", 2, "play_finish");
        PLAYCOMPLETE = playEvent3;
        PlayEvent playEvent4 = new PlayEvent("PERSIST", 3, "permanent");
        PERSIST = playEvent4;
        PlayEvent[] playEventArr = {playEvent, playEvent2, playEvent3, playEvent4};
        $VALUES = playEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playEventArr);
    }

    public static PlayEvent valueOf(String str) {
        return (PlayEvent) Enum.valueOf(PlayEvent.class, str);
    }

    public PlayEvent(String str, int i, String str2) {
        this.value = str2;
    }
}
