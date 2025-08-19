package com.ss.android.ugc.aweme.experiment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LongPressPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressPanelType[] $VALUES;
    public static final LongPressPanelType DEFAULT;
    public static final LongPressPanelType NEW;
    public static final LongPressPanelType SOCIAL;

    public static EnumEntries<LongPressPanelType> getEntries() {
        return $ENTRIES;
    }

    public static LongPressPanelType[] values() {
        return (LongPressPanelType[]) $VALUES.clone();
    }

    static {
        LongPressPanelType longPressPanelType = new LongPressPanelType("DEFAULT", 0);
        DEFAULT = longPressPanelType;
        LongPressPanelType longPressPanelType2 = new LongPressPanelType("SOCIAL", 1);
        SOCIAL = longPressPanelType2;
        LongPressPanelType longPressPanelType3 = new LongPressPanelType("NEW", 2);
        NEW = longPressPanelType3;
        LongPressPanelType[] longPressPanelTypeArr = {longPressPanelType, longPressPanelType2, longPressPanelType3};
        $VALUES = longPressPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressPanelTypeArr);
    }

    public static LongPressPanelType valueOf(String str) {
        return (LongPressPanelType) Enum.valueOf(LongPressPanelType.class, str);
    }

    public LongPressPanelType(String str, int i) {
    }
}
