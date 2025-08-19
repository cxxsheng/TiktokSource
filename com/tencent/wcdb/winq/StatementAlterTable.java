package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementAlterTable extends Statement {
    public static native void configAddColumn(long j, long j2);

    public static native void configRenameColumn(long j, int i, long j2, String str);

    public static native void configRenameToColumn(long j, int i, long j2, String str);

    public static native void configRenameToTable(long j, String str);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTable(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 31;
    }

    public StatementAlterTable() {
        this.cppObj = createCppObj();
    }

    public StatementAlterTable alterTable(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementAlterTable renameTo(String str) {
        configRenameToTable(this.cppObj, str);
        return this;
    }

    public StatementAlterTable addColumn(ColumnDef columnDef) {
        configAddColumn(this.cppObj, CppObject.get((CppObject) columnDef));
        return this;
    }

    public StatementAlterTable of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAlterTable renameColumn(String str) {
        configRenameColumn(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAlterTable toColumn(String str) {
        configRenameToColumn(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAlterTable of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementAlterTable renameColumn(Column column) {
        configRenameColumn(this.cppObj, Identifier.getCppType((Identifier) column), CppObject.get((CppObject) column), null);
        return this;
    }

    public StatementAlterTable toColumn(Column column) {
        configRenameToColumn(this.cppObj, Identifier.getCppType((Identifier) column), CppObject.get((CppObject) column), null);
        return this;
    }
}
