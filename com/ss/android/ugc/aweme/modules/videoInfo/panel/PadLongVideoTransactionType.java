package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PadLongVideoTransactionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadLongVideoTransactionType[] $VALUES;
    public static final PadLongVideoTransactionType OPEN;
    public static final PadLongVideoTransactionType REPLACE;

    public static EnumEntries<PadLongVideoTransactionType> getEntries() {
        return $ENTRIES;
    }

    public static PadLongVideoTransactionType[] values() {
        return (PadLongVideoTransactionType[]) $VALUES.clone();
    }

    static {
        PadLongVideoTransactionType padLongVideoTransactionType = new PadLongVideoTransactionType("OPEN", 0);
        OPEN = padLongVideoTransactionType;
        PadLongVideoTransactionType padLongVideoTransactionType2 = new PadLongVideoTransactionType("REPLACE", 1);
        REPLACE = padLongVideoTransactionType2;
        PadLongVideoTransactionType[] padLongVideoTransactionTypeArr = {padLongVideoTransactionType, padLongVideoTransactionType2};
        $VALUES = padLongVideoTransactionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padLongVideoTransactionTypeArr);
    }

    public static PadLongVideoTransactionType valueOf(String str) {
        return (PadLongVideoTransactionType) Enum.valueOf(PadLongVideoTransactionType.class, str);
    }

    public PadLongVideoTransactionType(String str, int i) {
    }
}
