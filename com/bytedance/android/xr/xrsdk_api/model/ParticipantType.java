package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ParticipantType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParticipantType[] $VALUES;
    public final int value;
    public static final ParticipantType USER = new ParticipantType("USER", 0, 1);
    public static final ParticipantType SYSTEM = new ParticipantType("SYSTEM", 1, 2);

    public static final /* synthetic */ ParticipantType[] $values() {
        return new ParticipantType[]{USER, SYSTEM};
    }

    public static EnumEntries<ParticipantType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ParticipantType[] values() {
        return (ParticipantType[]) $VALUES.clone();
    }

    static {
        ParticipantType[] participantTypeArr$values = $values();
        $VALUES = participantTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(participantTypeArr$values);
    }

    public static ParticipantType valueOf(String str) {
        return (ParticipantType) Enum.valueOf(ParticipantType.class, str);
    }

    public ParticipantType(String str, int i, int i2) {
        this.value = i2;
    }
}
