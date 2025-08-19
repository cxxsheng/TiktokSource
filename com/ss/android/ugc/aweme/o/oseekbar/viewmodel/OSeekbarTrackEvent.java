package com.ss.android.ugc.aweme.o.oseekbar.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class OSeekbarTrackEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OSeekbarTrackEvent[] $VALUES;
    public static final OSeekbarTrackEvent END_TOUCH;
    public static final OSeekbarTrackEvent START_TOUCH;

    public static EnumEntries<OSeekbarTrackEvent> getEntries() {
        return $ENTRIES;
    }

    public static OSeekbarTrackEvent[] values() {
        return (OSeekbarTrackEvent[]) $VALUES.clone();
    }

    static {
        OSeekbarTrackEvent oSeekbarTrackEvent = new OSeekbarTrackEvent("START_TOUCH", 0);
        START_TOUCH = oSeekbarTrackEvent;
        OSeekbarTrackEvent oSeekbarTrackEvent2 = new OSeekbarTrackEvent("END_TOUCH", 1);
        END_TOUCH = oSeekbarTrackEvent2;
        OSeekbarTrackEvent[] oSeekbarTrackEventArr = {oSeekbarTrackEvent, oSeekbarTrackEvent2};
        $VALUES = oSeekbarTrackEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oSeekbarTrackEventArr);
    }

    public static OSeekbarTrackEvent valueOf(String str) {
        return (OSeekbarTrackEvent) Enum.valueOf(OSeekbarTrackEvent.class, str);
    }

    public OSeekbarTrackEvent(String str, int i) {
    }
}
