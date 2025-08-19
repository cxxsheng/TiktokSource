package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RightAreaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RightAreaType[] $VALUES;
    public static final RightAreaType CLOSE;
    public static final RightAreaType HELP;
    public static final RightAreaType NONE;
    public static final RightAreaType SKIP;
    public static final RightAreaType UNKNOWN;
    public final int value;

    public static EnumEntries<RightAreaType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RightAreaType[] values() {
        return (RightAreaType[]) $VALUES.clone();
    }

    static {
        RightAreaType rightAreaType = new RightAreaType("UNKNOWN", 0, -1);
        UNKNOWN = rightAreaType;
        RightAreaType rightAreaType2 = new RightAreaType("NONE", 1, 0);
        NONE = rightAreaType2;
        RightAreaType rightAreaType3 = new RightAreaType("CLOSE", 2, 1);
        CLOSE = rightAreaType3;
        RightAreaType rightAreaType4 = new RightAreaType("SKIP", 3, 2);
        SKIP = rightAreaType4;
        RightAreaType rightAreaType5 = new RightAreaType("HELP", 4, 3);
        HELP = rightAreaType5;
        RightAreaType[] rightAreaTypeArr = {rightAreaType, rightAreaType2, rightAreaType3, rightAreaType4, rightAreaType5};
        $VALUES = rightAreaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rightAreaTypeArr);
    }

    public static RightAreaType valueOf(String str) {
        return (RightAreaType) Enum.valueOf(RightAreaType.class, str);
    }

    public RightAreaType(String str, int i, int i2) {
        this.value = i2;
    }
}
