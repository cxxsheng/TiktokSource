package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LongPressPanelCellType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressPanelCellType[] $VALUES;
    public static final LongPressPanelCellType DOWNLOADING;

    public static EnumEntries<LongPressPanelCellType> getEntries() {
        return $ENTRIES;
    }

    public static LongPressPanelCellType[] values() {
        return (LongPressPanelCellType[]) $VALUES.clone();
    }

    static {
        LongPressPanelCellType longPressPanelCellType = new LongPressPanelCellType();
        DOWNLOADING = longPressPanelCellType;
        LongPressPanelCellType[] longPressPanelCellTypeArr = {longPressPanelCellType};
        $VALUES = longPressPanelCellTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressPanelCellTypeArr);
    }

    public static LongPressPanelCellType valueOf(String str) {
        return (LongPressPanelCellType) Enum.valueOf(LongPressPanelCellType.class, str);
    }
}
