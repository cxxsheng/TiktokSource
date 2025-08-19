package com.ss.android.ugc.aweme.port.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class InfiniSaveLocalType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniSaveLocalType[] $VALUES;
    public static final InfiniSaveLocalType ALL_PACKS_TO_LOCAL_VIDEO;
    public static final InfiniSaveLocalType NORMAL;
    public static final InfiniSaveLocalType OPTIMIZED_ALL_PACKS_TO_LOCAL_VIDEO;
    public final int value;

    public static EnumEntries<InfiniSaveLocalType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InfiniSaveLocalType[] values() {
        return (InfiniSaveLocalType[]) $VALUES.clone();
    }

    static {
        InfiniSaveLocalType infiniSaveLocalType = new InfiniSaveLocalType("NORMAL", 0, 1);
        NORMAL = infiniSaveLocalType;
        InfiniSaveLocalType infiniSaveLocalType2 = new InfiniSaveLocalType("ALL_PACKS_TO_LOCAL_VIDEO", 1, 2);
        ALL_PACKS_TO_LOCAL_VIDEO = infiniSaveLocalType2;
        InfiniSaveLocalType infiniSaveLocalType3 = new InfiniSaveLocalType("OPTIMIZED_ALL_PACKS_TO_LOCAL_VIDEO", 2, 3);
        OPTIMIZED_ALL_PACKS_TO_LOCAL_VIDEO = infiniSaveLocalType3;
        InfiniSaveLocalType[] infiniSaveLocalTypeArr = {infiniSaveLocalType, infiniSaveLocalType2, infiniSaveLocalType3};
        $VALUES = infiniSaveLocalTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniSaveLocalTypeArr);
    }

    public static InfiniSaveLocalType valueOf(String str) {
        return (InfiniSaveLocalType) Enum.valueOf(InfiniSaveLocalType.class, str);
    }

    public InfiniSaveLocalType(String str, int i, int i2) {
        this.value = i2;
    }
}
