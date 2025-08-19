package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class CommonTableExpression extends Identifier {
    public static native void configColumn(long j, long j2);

    public static native void configSelect(long j, long j2);

    public static native long createCPPObject(String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 20;
    }

    public CommonTableExpression(String str) {
        this.cppObj = createCPPObject(str);
    }

    public CommonTableExpression as(StatementSelect statementSelect) {
        configSelect(this.cppObj, CppObject.get((CppObject) statementSelect));
        return this;
    }

    public CommonTableExpression column(Column column) {
        configColumn(this.cppObj, CppObject.get((CppObject) column));
        return this;
    }
}
