package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementAttach extends Statement {
    public static native void configKey(long j, int i, long j2, String str);

    public static native void configPath(long j, int i, long j2, String str);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 33;
    }

    public StatementAttach() {
        this.cppObj = createCppObj();
    }

    public StatementAttach as(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAttach attach(String str) {
        configPath(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAttach key(String str) {
        configKey(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementAttach as(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementAttach attach(BindParameter bindParameter) {
        configPath(this.cppObj, Identifier.getCppType((Identifier) bindParameter), CppObject.get((CppObject) bindParameter), null);
        return this;
    }

    public StatementAttach key(BindParameter bindParameter) {
        configKey(this.cppObj, Identifier.getCppType((Identifier) bindParameter), CppObject.get((CppObject) bindParameter), null);
        return this;
    }
}
