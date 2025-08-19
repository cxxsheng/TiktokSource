package com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PendantType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantType[] $VALUES;
    public static final PendantType TYPE_LYNX;
    public static final PendantType TYPE_NATIVE;
    public static final PendantType TYPE_SLICE;

    public static EnumEntries<PendantType> getEntries() {
        return $ENTRIES;
    }

    public static PendantType[] values() {
        return (PendantType[]) $VALUES.clone();
    }

    static {
        PendantType pendantType = new PendantType("TYPE_NATIVE", 0);
        TYPE_NATIVE = pendantType;
        PendantType pendantType2 = new PendantType("TYPE_SLICE", 1);
        TYPE_SLICE = pendantType2;
        PendantType pendantType3 = new PendantType("TYPE_LYNX", 2);
        TYPE_LYNX = pendantType3;
        PendantType[] pendantTypeArr = {pendantType, pendantType2, pendantType3};
        $VALUES = pendantTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantTypeArr);
    }

    public static PendantType valueOf(String str) {
        return (PendantType) Enum.valueOf(PendantType.class, str);
    }

    public PendantType(String str, int i) {
    }
}
