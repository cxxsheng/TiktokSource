package com.bytedance.android.livesdkapi.message.minigame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ControlMessageSubType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ControlMessageSubType[] $VALUES;
    public static final ControlMessageSubType ACTION_END;
    public static final ControlMessageSubType ACTION_ROOM_BANNED;
    public final int code;

    public static EnumEntries<ControlMessageSubType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ControlMessageSubType[] values() {
        return (ControlMessageSubType[]) $VALUES.clone();
    }

    static {
        ControlMessageSubType controlMessageSubType = new ControlMessageSubType("ACTION_END", 0, 3);
        ACTION_END = controlMessageSubType;
        ControlMessageSubType controlMessageSubType2 = new ControlMessageSubType("ACTION_ROOM_BANNED", 1, 4);
        ACTION_ROOM_BANNED = controlMessageSubType2;
        ControlMessageSubType[] controlMessageSubTypeArr = {controlMessageSubType, controlMessageSubType2};
        $VALUES = controlMessageSubTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(controlMessageSubTypeArr);
    }

    public static ControlMessageSubType valueOf(String str) {
        return (ControlMessageSubType) Enum.valueOf(ControlMessageSubType.class, str);
    }

    public ControlMessageSubType(String str, int i, int i2) {
        this.code = i2;
    }
}
