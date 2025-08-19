package com.ss.android.ugc.aweme.poi.ugc.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class OperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationType[] $VALUES;
    public static final OperationType BURY_RELATED;
    public static final OperationType DELETE;
    public static final OperationType DIGG_RELATED;
    public static final OperationType PAGE_CHANGE;
    public static final OperationType SET_ANONYMOUS;

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    static {
        OperationType operationType = new OperationType("DIGG_RELATED", 0);
        DIGG_RELATED = operationType;
        OperationType operationType2 = new OperationType("BURY_RELATED", 1);
        BURY_RELATED = operationType2;
        OperationType operationType3 = new OperationType("DELETE", 2);
        DELETE = operationType3;
        OperationType operationType4 = new OperationType("SET_ANONYMOUS", 3);
        SET_ANONYMOUS = operationType4;
        OperationType operationType5 = new OperationType("PAGE_CHANGE", 4);
        PAGE_CHANGE = operationType5;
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
