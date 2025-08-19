package com.ss.android.ugc.aweme.memories;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class MemoriesEntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MemoriesEntranceType[] $VALUES;
    public static final MemoriesEntranceType CLOUD;
    public static final MemoriesEntranceType FLASHBACK;
    public static final MemoriesEntranceType HEADER;
    public static final MemoriesEntranceType LOCAL;
    public static final MemoriesEntranceType RECENT_DELETE;

    public static EnumEntries<MemoriesEntranceType> getEntries() {
        return $ENTRIES;
    }

    public static MemoriesEntranceType[] values() {
        return (MemoriesEntranceType[]) $VALUES.clone();
    }

    static {
        MemoriesEntranceType memoriesEntranceType = new MemoriesEntranceType("HEADER", 0);
        HEADER = memoriesEntranceType;
        MemoriesEntranceType memoriesEntranceType2 = new MemoriesEntranceType("LOCAL", 1);
        LOCAL = memoriesEntranceType2;
        MemoriesEntranceType memoriesEntranceType3 = new MemoriesEntranceType("CLOUD", 2);
        CLOUD = memoriesEntranceType3;
        MemoriesEntranceType memoriesEntranceType4 = new MemoriesEntranceType("FLASHBACK", 3);
        FLASHBACK = memoriesEntranceType4;
        MemoriesEntranceType memoriesEntranceType5 = new MemoriesEntranceType("RECENT_DELETE", 4);
        RECENT_DELETE = memoriesEntranceType5;
        MemoriesEntranceType[] memoriesEntranceTypeArr = {memoriesEntranceType, memoriesEntranceType2, memoriesEntranceType3, memoriesEntranceType4, memoriesEntranceType5};
        $VALUES = memoriesEntranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(memoriesEntranceTypeArr);
    }

    public static MemoriesEntranceType valueOf(String str) {
        return (MemoriesEntranceType) Enum.valueOf(MemoriesEntranceType.class, str);
    }

    public MemoriesEntranceType(String str, int i) {
    }
}
