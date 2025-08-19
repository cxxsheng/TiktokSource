package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementAnalyze extends Statement {
    public static native void configIndex(long j, String str);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTable(long j, String str);

    public static native void configToAnalyze(long j);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 32;
    }

    public StatementAnalyze analyze() {
        configToAnalyze(this.cppObj);
        return this;
    }

    public StatementAnalyze() {
        this.cppObj = createCppObj();
    }

    public StatementAnalyze index(String str) {
        configIndex(this.cppObj, str);
        return this;
    }

    public StatementAnalyze table(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementAnalyze schema(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAnalyze schema(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
