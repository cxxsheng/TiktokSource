package com.bytedance.im.core.internal.task.db;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class DbOperation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DbOperation[] $VALUES;
    public static final DbOperation READ;
    public static final DbOperation TABLE;
    public static final DbOperation UNKNOWN;
    public static final DbOperation WRITE;

    public static EnumEntries<DbOperation> getEntries() {
        return $ENTRIES;
    }

    public static DbOperation[] values() {
        return (DbOperation[]) $VALUES.clone();
    }

    static {
        DbOperation dbOperation = new DbOperation("WRITE", 0);
        WRITE = dbOperation;
        DbOperation dbOperation2 = new DbOperation("READ", 1);
        READ = dbOperation2;
        DbOperation dbOperation3 = new DbOperation("TABLE", 2);
        TABLE = dbOperation3;
        DbOperation dbOperation4 = new DbOperation("UNKNOWN", 3);
        UNKNOWN = dbOperation4;
        DbOperation[] dbOperationArr = {dbOperation, dbOperation2, dbOperation3, dbOperation4};
        $VALUES = dbOperationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dbOperationArr);
    }

    public static DbOperation valueOf(String str) {
        return (DbOperation) Enum.valueOf(DbOperation.class, str);
    }

    public DbOperation(String str, int i) {
    }
}
