package com.ss.android.ugc.aweme.im.sdk.chat.longclick;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LongTouchEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongTouchEventType[] $VALUES;
    public static final LongTouchEventType EVENT_VALUE_INTERVAL;
    public static final LongTouchEventType EVENT_VALUE_UP;

    public static EnumEntries<LongTouchEventType> getEntries() {
        return $ENTRIES;
    }

    public static LongTouchEventType[] values() {
        return (LongTouchEventType[]) $VALUES.clone();
    }

    static {
        LongTouchEventType longTouchEventType = new LongTouchEventType("EVENT_VALUE_INTERVAL", 0);
        EVENT_VALUE_INTERVAL = longTouchEventType;
        LongTouchEventType longTouchEventType2 = new LongTouchEventType("EVENT_VALUE_UP", 1);
        EVENT_VALUE_UP = longTouchEventType2;
        LongTouchEventType[] longTouchEventTypeArr = {longTouchEventType, longTouchEventType2};
        $VALUES = longTouchEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longTouchEventTypeArr);
    }

    public static LongTouchEventType valueOf(String str) {
        return (LongTouchEventType) Enum.valueOf(LongTouchEventType.class, str);
    }

    public LongTouchEventType(String str, int i) {
    }
}
