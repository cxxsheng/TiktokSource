package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class MemoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MemoryType[] $VALUES;
    public static final MemoryType LOCAL = new MemoryType("LOCAL", 0);
    public static final MemoryType AWEME = new MemoryType("AWEME", 1);

    public static final /* synthetic */ MemoryType[] $values() {
        return new MemoryType[]{LOCAL, AWEME};
    }

    public static EnumEntries<MemoryType> getEntries() {
        return $ENTRIES;
    }

    public static MemoryType[] values() {
        return (MemoryType[]) $VALUES.clone();
    }

    static {
        MemoryType[] memoryTypeArr$values = $values();
        $VALUES = memoryTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(memoryTypeArr$values);
    }

    public static MemoryType valueOf(String str) {
        return (MemoryType) Enum.valueOf(MemoryType.class, str);
    }

    public MemoryType(String str, int i) {
    }
}
