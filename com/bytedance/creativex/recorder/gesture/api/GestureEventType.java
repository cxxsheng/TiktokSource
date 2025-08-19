package com.bytedance.creativex.recorder.gesture.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GestureEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GestureEventType[] $VALUES;
    public static final GestureEventType SCALE_END;

    public static EnumEntries<GestureEventType> getEntries() {
        return $ENTRIES;
    }

    public static GestureEventType[] values() {
        return (GestureEventType[]) $VALUES.clone();
    }

    static {
        GestureEventType gestureEventType = new GestureEventType();
        SCALE_END = gestureEventType;
        GestureEventType[] gestureEventTypeArr = {gestureEventType};
        $VALUES = gestureEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gestureEventTypeArr);
    }

    public static GestureEventType valueOf(String str) {
        return (GestureEventType) Enum.valueOf(GestureEventType.class, str);
    }
}
