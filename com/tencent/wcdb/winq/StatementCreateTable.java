package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementCreateTable extends Statement {
    public static native void configAs(long j, long j2);

    public static native void configColumn(long j, long j2);

    public static native void configColumns(long j, long[] jArr);

    public static native void configConstraints(long j, long[] jArr);

    public static native void configIfNotExist(long j);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTableName(long j, String str);

    public static native void configTemp(long j);

    public static native void configWithoutRowid(long j);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 40;
    }

    public StatementCreateTable ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateTable withoutRowid() {
        configWithoutRowid(this.cppObj);
        return this;
    }

    public StatementCreateTable() {
        this.cppObj = createCppObj();
    }

    public StatementCreateTable createTable(String str) {
        configTableName(this.cppObj, str);
        return this;
    }

    public StatementCreateTable as(StatementSelect statementSelect) {
        configAs(this.cppObj, CppObject.get((CppObject) statementSelect));
        return this;
    }

    public StatementCreateTable constraint(TableConstraint tableConstraint) {
        configConstraints(this.cppObj, new long[]{CppObject.get((CppObject) tableConstraint)});
        return this;
    }

    public StatementCreateTable createTempTable(String str) {
        configTableName(this.cppObj, str);
        configTemp(this.cppObj);
        return this;
    }

    public StatementCreateTable define(ColumnDef columnDef) {
        configColumn(this.cppObj, CppObject.get((CppObject) columnDef));
        return this;
    }

    public StatementCreateTable of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateTable constraint(TableConstraint... tableConstraintArr) {
        if (tableConstraintArr != null && tableConstraintArr.length != 0) {
            long[] jArr = new long[tableConstraintArr.length];
            for (int i = 0; i < tableConstraintArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) tableConstraintArr[i]);
            }
            configConstraints(this.cppObj, jArr);
        }
        return this;
    }

    public StatementCreateTable define(ColumnDef... columnDefArr) {
        if (columnDefArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnDefArr.length];
        for (int i = 0; i < columnDefArr.length; i++) {
            jArr[i] = CppObject.get((CppObject) columnDefArr[i]);
        }
        configColumns(this.cppObj, jArr);
        return this;
    }

    public StatementCreateTable of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
