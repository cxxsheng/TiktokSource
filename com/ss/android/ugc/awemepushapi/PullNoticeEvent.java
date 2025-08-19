package com.ss.android.ugc.awemepushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class PullNoticeEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PullNoticeEvent[] $VALUES;
    public static final PullNoticeEvent SCREEN_ON;
    public final String eventName = "screen_on";

    public static EnumEntries<PullNoticeEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public static PullNoticeEvent[] values() {
        return (PullNoticeEvent[]) $VALUES.clone();
    }

    static {
        PullNoticeEvent pullNoticeEvent = new PullNoticeEvent();
        SCREEN_ON = pullNoticeEvent;
        PullNoticeEvent[] pullNoticeEventArr = {pullNoticeEvent};
        $VALUES = pullNoticeEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pullNoticeEventArr);
    }

    public static PullNoticeEvent valueOf(String str) {
        return (PullNoticeEvent) Enum.valueOf(PullNoticeEvent.class, str);
    }
}
