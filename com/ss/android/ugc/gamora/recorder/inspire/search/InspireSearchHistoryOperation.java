package com.ss.android.ugc.gamora.recorder.inspire.search;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InspireSearchHistoryOperation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InspireSearchHistoryOperation[] $VALUES;
    public static final InspireSearchHistoryOperation ADD;
    public static final InspireSearchHistoryOperation CLEAR;
    public static final InspireSearchHistoryOperation DELETE;

    public static EnumEntries<InspireSearchHistoryOperation> getEntries() {
        return $ENTRIES;
    }

    public static InspireSearchHistoryOperation[] values() {
        return (InspireSearchHistoryOperation[]) $VALUES.clone();
    }

    static {
        InspireSearchHistoryOperation inspireSearchHistoryOperation = new InspireSearchHistoryOperation("ADD", 0);
        ADD = inspireSearchHistoryOperation;
        InspireSearchHistoryOperation inspireSearchHistoryOperation2 = new InspireSearchHistoryOperation("DELETE", 1);
        DELETE = inspireSearchHistoryOperation2;
        InspireSearchHistoryOperation inspireSearchHistoryOperation3 = new InspireSearchHistoryOperation("CLEAR", 2);
        CLEAR = inspireSearchHistoryOperation3;
        InspireSearchHistoryOperation[] inspireSearchHistoryOperationArr = {inspireSearchHistoryOperation, inspireSearchHistoryOperation2, inspireSearchHistoryOperation3};
        $VALUES = inspireSearchHistoryOperationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inspireSearchHistoryOperationArr);
    }

    public static InspireSearchHistoryOperation valueOf(String str) {
        return (InspireSearchHistoryOperation) Enum.valueOf(InspireSearchHistoryOperation.class, str);
    }

    public InspireSearchHistoryOperation(String str, int i) {
    }
}
