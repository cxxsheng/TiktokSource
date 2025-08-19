package com.ss.android.ugc.aweme.feed.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OperationName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationName[] $VALUES;
    public static final OperationName INSERT;
    public static final OperationName MOVE;
    public static final OperationName REMOVE;

    public static EnumEntries<OperationName> getEntries() {
        return $ENTRIES;
    }

    public static OperationName[] values() {
        return (OperationName[]) $VALUES.clone();
    }

    static {
        OperationName operationName = new OperationName("INSERT", 0);
        INSERT = operationName;
        OperationName operationName2 = new OperationName("REMOVE", 1);
        REMOVE = operationName2;
        OperationName operationName3 = new OperationName("MOVE", 2);
        MOVE = operationName3;
        OperationName[] operationNameArr = {operationName, operationName2, operationName3};
        $VALUES = operationNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationNameArr);
    }

    public static OperationName valueOf(String str) {
        return (OperationName) Enum.valueOf(OperationName.class, str);
    }

    public OperationName(String str, int i) {
    }
}
