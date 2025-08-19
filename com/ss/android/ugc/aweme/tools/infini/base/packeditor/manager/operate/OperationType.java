package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class OperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType AUTO;
    public static final OperationType MANUAL;
    public static final OperationType UNKNOWN;

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    static {
        OperationType operationType = new OperationType("MANUAL", 0);
        MANUAL = operationType;
        OperationType operationType2 = new OperationType("AUTO", 1);
        AUTO = operationType2;
        OperationType operationType3 = new OperationType("UNKNOWN", 2);
        UNKNOWN = operationType3;
        OperationType[] operationTypeArr = {operationType, operationType2, operationType3};
        $VALUES = operationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public OperationType(String str, int i) {
    }
}
