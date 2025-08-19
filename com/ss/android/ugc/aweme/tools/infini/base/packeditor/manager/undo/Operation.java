package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class Operation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Operation[] $VALUES;
    public static final Operation REDO;
    public static final Operation UNDO;

    public static EnumEntries<Operation> getEntries() {
        return $ENTRIES;
    }

    public static Operation[] values() {
        return (Operation[]) $VALUES.clone();
    }

    static {
        Operation operation = new Operation("UNDO", 0);
        UNDO = operation;
        Operation operation2 = new Operation("REDO", 1);
        REDO = operation2;
        Operation[] operationArr = {operation, operation2};
        $VALUES = operationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationArr);
    }

    public static Operation valueOf(String str) {
        return (Operation) Enum.valueOf(Operation.class, str);
    }

    public Operation(String str, int i) {
    }
}
