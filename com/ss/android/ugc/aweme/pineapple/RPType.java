package com.ss.android.ugc.aweme.pineapple;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RPType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RPType[] $VALUES;
    public static final RPType NIL;
    public static final RPType RP;
    public static final RPType RPM;

    public static EnumEntries<RPType> getEntries() {
        return $ENTRIES;
    }

    public static RPType[] values() {
        return (RPType[]) $VALUES.clone();
    }

    static {
        RPType rPType = new RPType("RP", 0);
        RP = rPType;
        RPType rPType2 = new RPType("RPM", 1);
        RPM = rPType2;
        RPType rPType3 = new RPType("NIL", 2);
        NIL = rPType3;
        RPType[] rPTypeArr = {rPType, rPType2, rPType3};
        $VALUES = rPTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rPTypeArr);
    }

    public static RPType valueOf(String str) {
        return (RPType) Enum.valueOf(RPType.class, str);
    }

    public RPType(String str, int i) {
    }
}
