package com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QuantityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuantityType[] $VALUES;
    public static final QuantityType ADD;
    public static final QuantityType DELETE;

    public static EnumEntries<QuantityType> getEntries() {
        return $ENTRIES;
    }

    public static QuantityType[] values() {
        return (QuantityType[]) $VALUES.clone();
    }

    static {
        QuantityType quantityType = new QuantityType("ADD", 0);
        ADD = quantityType;
        QuantityType quantityType2 = new QuantityType("DELETE", 1);
        DELETE = quantityType2;
        QuantityType[] quantityTypeArr = {quantityType, quantityType2};
        $VALUES = quantityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quantityTypeArr);
    }

    public static QuantityType valueOf(String str) {
        return (QuantityType) Enum.valueOf(QuantityType.class, str);
    }

    public QuantityType(String str, int i) {
    }
}
