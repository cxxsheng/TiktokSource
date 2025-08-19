package com.ss.android.ugc.aweme.pineapple;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RPType4FE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RPType4FE[] $VALUES;
    public static final RPType4FE RP;
    public final int value = 0;

    public static EnumEntries<RPType4FE> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RPType4FE[] values() {
        return (RPType4FE[]) $VALUES.clone();
    }

    static {
        RPType4FE rPType4FE = new RPType4FE();
        RP = rPType4FE;
        RPType4FE[] rPType4FEArr = {rPType4FE};
        $VALUES = rPType4FEArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rPType4FEArr);
    }

    public static RPType4FE valueOf(String str) {
        return (RPType4FE) Enum.valueOf(RPType4FE.class, str);
    }
}
