package com.bytedance.creativex.recorder.beauty.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BeautyEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BeautyEventType[] $VALUES;
    public static final BeautyEventType BEAUTY_ON_OFF;

    public static EnumEntries<BeautyEventType> getEntries() {
        return $ENTRIES;
    }

    public static BeautyEventType[] values() {
        return (BeautyEventType[]) $VALUES.clone();
    }

    static {
        BeautyEventType beautyEventType = new BeautyEventType();
        BEAUTY_ON_OFF = beautyEventType;
        BeautyEventType[] beautyEventTypeArr = {beautyEventType};
        $VALUES = beautyEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(beautyEventTypeArr);
    }

    public static BeautyEventType valueOf(String str) {
        return (BeautyEventType) Enum.valueOf(BeautyEventType.class, str);
    }
}
