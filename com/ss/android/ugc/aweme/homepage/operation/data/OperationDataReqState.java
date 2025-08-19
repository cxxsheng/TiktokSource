package com.ss.android.ugc.aweme.homepage.operation.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class OperationDataReqState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationDataReqState[] $VALUES;
    public static final OperationDataReqState HANDLING;
    public static final OperationDataReqState NONE;
    public static final OperationDataReqState SUCCESS;
    public static final OperationDataReqState UPDATED;
    public static final OperationDataReqState VERIFY_FAILED;

    public static EnumEntries<OperationDataReqState> getEntries() {
        return $ENTRIES;
    }

    public static OperationDataReqState[] values() {
        return (OperationDataReqState[]) $VALUES.clone();
    }

    public final boolean isFinished() {
        if (this != VERIFY_FAILED && this != UPDATED) {
            return false;
        }
        return true;
    }

    static {
        OperationDataReqState operationDataReqState = new OperationDataReqState("NONE", 0);
        NONE = operationDataReqState;
        OperationDataReqState operationDataReqState2 = new OperationDataReqState("HANDLING", 1);
        HANDLING = operationDataReqState2;
        OperationDataReqState operationDataReqState3 = new OperationDataReqState("VERIFY_FAILED", 2);
        VERIFY_FAILED = operationDataReqState3;
        OperationDataReqState operationDataReqState4 = new OperationDataReqState("SUCCESS", 3);
        SUCCESS = operationDataReqState4;
        OperationDataReqState operationDataReqState5 = new OperationDataReqState("UPDATED", 4);
        UPDATED = operationDataReqState5;
        OperationDataReqState[] operationDataReqStateArr = {operationDataReqState, operationDataReqState2, operationDataReqState3, operationDataReqState4, operationDataReqState5};
        $VALUES = operationDataReqStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationDataReqStateArr);
    }

    public static OperationDataReqState valueOf(String str) {
        return (OperationDataReqState) Enum.valueOf(OperationDataReqState.class, str);
    }

    public OperationDataReqState(String str, int i) {
    }
}
