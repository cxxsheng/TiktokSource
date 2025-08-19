package com.ss.android.ugc.aweme.music.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MusicDetailCollectBubbleDismissEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicDetailCollectBubbleDismissEvent[] $VALUES;
    public static final MusicDetailCollectBubbleDismissEvent Default;
    public static final MusicDetailCollectBubbleDismissEvent Pause;
    public static final MusicDetailCollectBubbleDismissEvent Scroll;
    public static final MusicDetailCollectBubbleDismissEvent Uncollected;

    public static EnumEntries<MusicDetailCollectBubbleDismissEvent> getEntries() {
        return $ENTRIES;
    }

    public static MusicDetailCollectBubbleDismissEvent[] values() {
        return (MusicDetailCollectBubbleDismissEvent[]) $VALUES.clone();
    }

    static {
        MusicDetailCollectBubbleDismissEvent musicDetailCollectBubbleDismissEvent = new MusicDetailCollectBubbleDismissEvent("Default", 0);
        Default = musicDetailCollectBubbleDismissEvent;
        MusicDetailCollectBubbleDismissEvent musicDetailCollectBubbleDismissEvent2 = new MusicDetailCollectBubbleDismissEvent("Scroll", 1);
        Scroll = musicDetailCollectBubbleDismissEvent2;
        MusicDetailCollectBubbleDismissEvent musicDetailCollectBubbleDismissEvent3 = new MusicDetailCollectBubbleDismissEvent("Pause", 2);
        Pause = musicDetailCollectBubbleDismissEvent3;
        MusicDetailCollectBubbleDismissEvent musicDetailCollectBubbleDismissEvent4 = new MusicDetailCollectBubbleDismissEvent("Uncollected", 3);
        Uncollected = musicDetailCollectBubbleDismissEvent4;
        MusicDetailCollectBubbleDismissEvent[] musicDetailCollectBubbleDismissEventArr = {musicDetailCollectBubbleDismissEvent, musicDetailCollectBubbleDismissEvent2, musicDetailCollectBubbleDismissEvent3, musicDetailCollectBubbleDismissEvent4};
        $VALUES = musicDetailCollectBubbleDismissEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicDetailCollectBubbleDismissEventArr);
    }

    public static MusicDetailCollectBubbleDismissEvent valueOf(String str) {
        return (MusicDetailCollectBubbleDismissEvent) Enum.valueOf(MusicDetailCollectBubbleDismissEvent.class, str);
    }

    public MusicDetailCollectBubbleDismissEvent(String str, int i) {
    }
}
