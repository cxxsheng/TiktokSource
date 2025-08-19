package com.ss.android.ugc.aweme.video.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class EventPlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventPlayType[] $VALUES;
    public static final EventPlayType AUDIO;
    public static final EventPlayType VIDEO;

    public static EnumEntries<EventPlayType> getEntries() {
        return $ENTRIES;
    }

    public static EventPlayType[] values() {
        return (EventPlayType[]) $VALUES.clone();
    }

    static {
        EventPlayType eventPlayType = new EventPlayType("VIDEO", 0);
        VIDEO = eventPlayType;
        EventPlayType eventPlayType2 = new EventPlayType("AUDIO", 1);
        AUDIO = eventPlayType2;
        EventPlayType[] eventPlayTypeArr = {eventPlayType, eventPlayType2};
        $VALUES = eventPlayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventPlayTypeArr);
    }

    public static EventPlayType valueOf(String str) {
        return (EventPlayType) Enum.valueOf(EventPlayType.class, str);
    }

    public EventPlayType(String str, int i) {
    }
}
