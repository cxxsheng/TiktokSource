package com.ss.android.ugc.aweme.playlet.cinema.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class OperatorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperatorType[] $VALUES;
    public static final OperatorType APPEND;
    public static final OperatorType REPLACE;

    public static EnumEntries<OperatorType> getEntries() {
        return $ENTRIES;
    }

    public static OperatorType[] values() {
        return (OperatorType[]) $VALUES.clone();
    }

    static {
        OperatorType operatorType = new OperatorType("APPEND", 0);
        APPEND = operatorType;
        OperatorType operatorType2 = new OperatorType("REPLACE", 1);
        REPLACE = operatorType2;
        OperatorType[] operatorTypeArr = {operatorType, operatorType2};
        $VALUES = operatorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operatorTypeArr);
    }

    public static OperatorType valueOf(String str) {
        return (OperatorType) Enum.valueOf(OperatorType.class, str);
    }

    public OperatorType(String str, int i) {
    }
}
