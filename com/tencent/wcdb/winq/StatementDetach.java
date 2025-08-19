package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementDetach extends Statement {
    public static native void configSchema(long j, int i, long j2, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 48;
    }

    public StatementDetach() {
        this.cppObj = createCppObj();
    }

    public StatementDetach detach(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDetach detach(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
