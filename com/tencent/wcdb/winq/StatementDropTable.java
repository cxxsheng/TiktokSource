package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementDropTable extends Statement {
    public static native void configIfExist(long j);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTableName(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 50;
    }

    public StatementDropTable ifExist() {
        configIfExist(this.cppObj);
        return this;
    }

    public StatementDropTable() {
        this.cppObj = createCppObj();
    }

    public StatementDropTable dropTable(String str) {
        configTableName(this.cppObj, str);
        return this;
    }

    public StatementDropTable of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDropTable of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
