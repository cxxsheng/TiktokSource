package com.ss.android.ugc.aweme.tools.draft.clean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class OperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType FILE_DELETE;
    public static final OperationType FILE_RECOVER;
    public static final OperationType FILE_SOFT_DELETE;
    public static final OperationType NOTHING;

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    static {
        OperationType operationType = new OperationType("FILE_SOFT_DELETE", 0);
        FILE_SOFT_DELETE = operationType;
        OperationType operationType2 = new OperationType("FILE_RECOVER", 1);
        FILE_RECOVER = operationType2;
        OperationType operationType3 = new OperationType("FILE_DELETE", 2);
        FILE_DELETE = operationType3;
        OperationType operationType4 = new OperationType("NOTHING", 3);
        NOTHING = operationType4;
        OperationType[] operationTypeArr = {operationType, operationType2, operationType3, operationType4};
        $VALUES = operationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
    }

    public static OperationType valueOf(String str) {
        return (OperationType) Enum.valueOf(OperationType.class, str);
    }

    public OperationType(String str, int i) {
    }
}
