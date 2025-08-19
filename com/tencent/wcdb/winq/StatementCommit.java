package com.tencent.wcdb.winq;

/* loaded from: classes37.dex */
public class StatementCommit extends Statement {
    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 35;
    }

    public StatementCommit() {
        this.cppObj = createCppObj();
    }
}
