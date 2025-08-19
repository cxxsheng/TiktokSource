package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementExplain extends Statement {
    public static native long createCppObj();

    public static native void explain(long j, long j2, boolean z);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 56;
    }

    public StatementExplain() {
        this.cppObj = createCppObj();
    }

    public StatementExplain explain(Statement statement) {
        explain(this.cppObj, CppObject.get((CppObject) statement), false);
        return this;
    }

    public StatementExplain explainQueryPlan(Statement statement) {
        explain(this.cppObj, CppObject.get((CppObject) statement), true);
        return this;
    }
}
