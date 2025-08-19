package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MissCallType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MissCallType[] $VALUES;
    public static final MissCallType AUIDO;
    public static final MissCallType INVALID;
    public static final MissCallType VIDEO;
    public int value;

    public static EnumEntries<MissCallType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MissCallType[] values() {
        return (MissCallType[]) $VALUES.clone();
    }

    static {
        MissCallType missCallType = new MissCallType("INVALID", 0, 0);
        INVALID = missCallType;
        MissCallType missCallType2 = new MissCallType("AUIDO", 1, 1);
        AUIDO = missCallType2;
        MissCallType missCallType3 = new MissCallType("VIDEO", 2, 2);
        VIDEO = missCallType3;
        MissCallType[] missCallTypeArr = {missCallType, missCallType2, missCallType3};
        $VALUES = missCallTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(missCallTypeArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static MissCallType valueOf(String str) {
        return (MissCallType) Enum.valueOf(MissCallType.class, str);
    }

    public MissCallType(String str, int i, int i2) {
        this.value = i2;
    }
}
