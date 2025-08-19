package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementReindex extends Statement {
    public static native void configCollation(long j, String str);

    public static native void configIndex(long j, String str);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTable(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 54;
    }

    public StatementReindex() {
        this.cppObj = createCppObj();
    }

    public StatementReindex reindex(String str) {
        configIndex(this.cppObj, str);
        return this;
    }

    public StatementReindex reindexCollation(String str) {
        configCollation(this.cppObj, str);
        return this;
    }

    public StatementReindex reindexTable(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementReindex of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementReindex of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
