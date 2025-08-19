package com.tencent.wcdb.winq;

/* loaded from: classes37.dex */
public class StatementRollback extends Statement {
    public static native void configSavepoint(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 36;
    }

    public StatementRollback() {
        this.cppObj = createCppObj();
    }

    public StatementRollback rollbackTo(String str) {
        configSavepoint(this.cppObj, str);
        return this;
    }
}
