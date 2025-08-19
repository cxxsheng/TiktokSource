package com.bytedance.ies.ugc.aweme.cube;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class OperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType OPERATION_GET_DELEGATE;
    public static final OperationType OPERATION_GET_PRELOADED_DELEGATE;
    public static final OperationType OPERATION_GET_PRE_CREATED_DELEGATE;
    public static final OperationType OPERATION_PRE_CREATE;
    public static final OperationType OPERATION_PRE_LOAD;

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    static {
        OperationType operationType = new OperationType("OPERATION_PRE_CREATE", 0);
        OPERATION_PRE_CREATE = operationType;
        OperationType operationType2 = new OperationType("OPERATION_PRE_LOAD", 1);
        OPERATION_PRE_LOAD = operationType2;
        OperationType operationType3 = new OperationType("OPERATION_GET_DELEGATE", 2);
        OPERATION_GET_DELEGATE = operationType3;
        OperationType operationType4 = new OperationType("OPERATION_GET_PRELOADED_DELEGATE", 3);
        OPERATION_GET_PRELOADED_DELEGATE = operationType4;
        OperationType operationType5 = new OperationType("OPERATION_GET_PRE_CREATED_DELEGATE", 4);
        OPERATION_GET_PRE_CREATED_DELEGATE = operationType5;
        OperationType[] operationTypeArr = {operationType, operationType2, operationType3, operationType4, operationType5};
        $VALUES = operationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public OperationType(String str, int i) {
    }
}
