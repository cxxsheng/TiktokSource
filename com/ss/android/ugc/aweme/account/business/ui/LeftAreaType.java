package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LeftAreaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LeftAreaType[] $VALUES;
    public static final LeftAreaType BACK;
    public static final LeftAreaType CLOSE;
    public static final LeftAreaType NONE;
    public static final LeftAreaType SKIP;
    public static final LeftAreaType UNKNOWN;
    public final int value;

    public static EnumEntries<LeftAreaType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LeftAreaType[] values() {
        return (LeftAreaType[]) $VALUES.clone();
    }

    static {
        LeftAreaType leftAreaType = new LeftAreaType("UNKNOWN", 0, -1);
        UNKNOWN = leftAreaType;
        LeftAreaType leftAreaType2 = new LeftAreaType("NONE", 1, 0);
        NONE = leftAreaType2;
        LeftAreaType leftAreaType3 = new LeftAreaType("CLOSE", 2, 1);
        CLOSE = leftAreaType3;
        LeftAreaType leftAreaType4 = new LeftAreaType("BACK", 3, 2);
        BACK = leftAreaType4;
        LeftAreaType leftAreaType5 = new LeftAreaType("SKIP", 4, 3);
        SKIP = leftAreaType5;
        LeftAreaType[] leftAreaTypeArr = {leftAreaType, leftAreaType2, leftAreaType3, leftAreaType4, leftAreaType5};
        $VALUES = leftAreaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(leftAreaTypeArr);
    }

    public static LeftAreaType valueOf(String str) {
        return (LeftAreaType) Enum.valueOf(LeftAreaType.class, str);
    }

    public LeftAreaType(String str, int i, int i2) {
        this.value = i2;
    }
}
