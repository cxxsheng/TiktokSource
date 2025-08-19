package com.ss.android.ugc.aweme.localize.core.storage.db;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class DbOperateMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DbOperateMethod[] $VALUES;
    public static final DbOperateMethod COUNT;
    public static final DbOperateMethod DELETE_ALL;
    public static final DbOperateMethod DELETE_BY_ID;
    public static final DbOperateMethod DELETE_CONDITION;
    public static final DbOperateMethod EXECUTE_SQL;
    public static final DbOperateMethod FIND_AND_MODIFY;
    public static final DbOperateMethod OVERWRITE;
    public static final DbOperateMethod QUERY;
    public static final DbOperateMethod QUERY_BY_ID;
    public static final DbOperateMethod QUERY_BY_SQL;
    public static final DbOperateMethod QUERY_COLUMNS;
    public static final DbOperateMethod REPLACE;
    public static final DbOperateMethod UPDATE_COLUMN;
    public static final DbOperateMethod UPDATE_CONFLICT;
    public final boolean isWrite;
    public final String methodName;

    public static EnumEntries<DbOperateMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getMethodName() {
        return this.methodName;
    }

    public final boolean isWrite() {
        return this.isWrite;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.methodName;
    }

    public static DbOperateMethod[] values() {
        return (DbOperateMethod[]) $VALUES.clone();
    }

    static {
        DbOperateMethod dbOperateMethod = new DbOperateMethod("QUERY_BY_ID", 0, "query_by_id", false);
        QUERY_BY_ID = dbOperateMethod;
        DbOperateMethod dbOperateMethod2 = new DbOperateMethod("QUERY", 1, "query", false);
        QUERY = dbOperateMethod2;
        DbOperateMethod dbOperateMethod3 = new DbOperateMethod("QUERY_COLUMNS", 2, "query_columns", false);
        QUERY_COLUMNS = dbOperateMethod3;
        DbOperateMethod dbOperateMethod4 = new DbOperateMethod("QUERY_BY_SQL", 3, "query_by_sql", false);
        QUERY_BY_SQL = dbOperateMethod4;
        DbOperateMethod dbOperateMethod5 = new DbOperateMethod("COUNT", 4, "count", false);
        COUNT = dbOperateMethod5;
        DbOperateMethod dbOperateMethod6 = new DbOperateMethod("REPLACE", 5, "replace", true);
        REPLACE = dbOperateMethod6;
        DbOperateMethod dbOperateMethod7 = new DbOperateMethod("UPDATE_CONFLICT", 6, "update_conflict", true);
        UPDATE_CONFLICT = dbOperateMethod7;
        DbOperateMethod dbOperateMethod8 = new DbOperateMethod("UPDATE_COLUMN", 7, "update_column", true);
        UPDATE_COLUMN = dbOperateMethod8;
        DbOperateMethod dbOperateMethod9 = new DbOperateMethod("FIND_AND_MODIFY", 8, "find_and_modify", true);
        FIND_AND_MODIFY = dbOperateMethod9;
        DbOperateMethod dbOperateMethod10 = new DbOperateMethod("OVERWRITE", 9, "overwrite", true);
        OVERWRITE = dbOperateMethod10;
        DbOperateMethod dbOperateMethod11 = new DbOperateMethod("EXECUTE_SQL", 10, "execute_sql", true);
        EXECUTE_SQL = dbOperateMethod11;
        DbOperateMethod dbOperateMethod12 = new DbOperateMethod("DELETE_ALL", 11, "delete_all", true);
        DELETE_ALL = dbOperateMethod12;
        DbOperateMethod dbOperateMethod13 = new DbOperateMethod("DELETE_CONDITION", 12, "delete_condition", true);
        DELETE_CONDITION = dbOperateMethod13;
        DbOperateMethod dbOperateMethod14 = new DbOperateMethod("DELETE_BY_ID", 13, "delete_by_id", true);
        DELETE_BY_ID = dbOperateMethod14;
        DbOperateMethod[] dbOperateMethodArr = {dbOperateMethod, dbOperateMethod2, dbOperateMethod3, dbOperateMethod4, dbOperateMethod5, dbOperateMethod6, dbOperateMethod7, dbOperateMethod8, dbOperateMethod9, dbOperateMethod10, dbOperateMethod11, dbOperateMethod12, dbOperateMethod13, dbOperateMethod14};
        $VALUES = dbOperateMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dbOperateMethodArr);
    }

    public static DbOperateMethod valueOf(String str) {
        return (DbOperateMethod) Enum.valueOf(DbOperateMethod.class, str);
    }

    public DbOperateMethod(String str, int i, String str2, boolean z) {
        this.methodName = str2;
        this.isWrite = z;
    }
}
