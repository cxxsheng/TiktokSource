package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MissCallSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MissCallSource[] $VALUES;
    public static final MissCallSource COLD_START;
    public static final MissCallSource PUSH;
    public final int value;

    public static EnumEntries<MissCallSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MissCallSource[] values() {
        return (MissCallSource[]) $VALUES.clone();
    }

    static {
        MissCallSource missCallSource = new MissCallSource("COLD_START", 0, 1);
        COLD_START = missCallSource;
        MissCallSource missCallSource2 = new MissCallSource("PUSH", 1, 2);
        PUSH = missCallSource2;
        MissCallSource[] missCallSourceArr = {missCallSource, missCallSource2};
        $VALUES = missCallSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(missCallSourceArr);
    }

    public static MissCallSource valueOf(String str) {
        return (MissCallSource) Enum.valueOf(MissCallSource.class, str);
    }

    public MissCallSource(String str, int i, int i2) {
        this.value = i2;
    }
}
