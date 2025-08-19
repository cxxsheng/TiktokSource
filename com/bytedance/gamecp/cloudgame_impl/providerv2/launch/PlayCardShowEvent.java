package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayCardShowEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayCardShowEvent[] $VALUES;
    public static final PlayCardShowEvent HIDE;
    public static final PlayCardShowEvent SHOW;

    public static EnumEntries<PlayCardShowEvent> getEntries() {
        return $ENTRIES;
    }

    public static PlayCardShowEvent[] values() {
        return (PlayCardShowEvent[]) $VALUES.clone();
    }

    static {
        PlayCardShowEvent playCardShowEvent = new PlayCardShowEvent("HIDE", 0);
        HIDE = playCardShowEvent;
        PlayCardShowEvent playCardShowEvent2 = new PlayCardShowEvent("SHOW", 1);
        SHOW = playCardShowEvent2;
        PlayCardShowEvent[] playCardShowEventArr = {playCardShowEvent, playCardShowEvent2};
        $VALUES = playCardShowEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playCardShowEventArr);
    }

    public static PlayCardShowEvent valueOf(String str) {
        return (PlayCardShowEvent) Enum.valueOf(PlayCardShowEvent.class, str);
    }

    public PlayCardShowEvent(String str, int i) {
    }
}
