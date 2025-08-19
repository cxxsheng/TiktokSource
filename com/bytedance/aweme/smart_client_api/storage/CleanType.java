package com.bytedance.aweme.smart_client_api.storage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CleanType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CleanType[] $VALUES;
    public static final CleanType EXTREME_LOW_STORAGE;
    public static final CleanType NORMAL_CLEAN;

    public static EnumEntries<CleanType> getEntries() {
        return $ENTRIES;
    }

    public static CleanType[] values() {
        return (CleanType[]) $VALUES.clone();
    }

    static {
        CleanType cleanType = new CleanType("EXTREME_LOW_STORAGE", 0);
        EXTREME_LOW_STORAGE = cleanType;
        CleanType cleanType2 = new CleanType("NORMAL_CLEAN", 1);
        NORMAL_CLEAN = cleanType2;
        CleanType[] cleanTypeArr = {cleanType, cleanType2};
        $VALUES = cleanTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cleanTypeArr);
    }

    public static CleanType valueOf(String str) {
        return (CleanType) Enum.valueOf(CleanType.class, str);
    }

    public CleanType(String str, int i) {
    }
}
