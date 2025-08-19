package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class EPSeekbarTrackEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EPSeekbarTrackEvent[] $VALUES;
    public static final EPSeekbarTrackEvent END_TOUCH;
    public static final EPSeekbarTrackEvent START_TOUCH;

    public static EnumEntries<EPSeekbarTrackEvent> getEntries() {
        return $ENTRIES;
    }

    public static EPSeekbarTrackEvent[] values() {
        return (EPSeekbarTrackEvent[]) $VALUES.clone();
    }

    static {
        EPSeekbarTrackEvent ePSeekbarTrackEvent = new EPSeekbarTrackEvent("START_TOUCH", 0);
        START_TOUCH = ePSeekbarTrackEvent;
        EPSeekbarTrackEvent ePSeekbarTrackEvent2 = new EPSeekbarTrackEvent("END_TOUCH", 1);
        END_TOUCH = ePSeekbarTrackEvent2;
        EPSeekbarTrackEvent[] ePSeekbarTrackEventArr = {ePSeekbarTrackEvent, ePSeekbarTrackEvent2};
        $VALUES = ePSeekbarTrackEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ePSeekbarTrackEventArr);
    }

    public static EPSeekbarTrackEvent valueOf(String str) {
        return (EPSeekbarTrackEvent) Enum.valueOf(EPSeekbarTrackEvent.class, str);
    }

    public EPSeekbarTrackEvent(String str, int i) {
    }
}
