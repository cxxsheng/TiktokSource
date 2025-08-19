package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementDropIndex extends Statement {
    public static native void configIfExist(long j);

    public static native void configIndex(long j, String str);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 49;
    }

    public StatementDropIndex ifExist() {
        configIfExist(this.cppObj);
        return this;
    }

    public StatementDropIndex() {
        this.cppObj = createCppObj();
    }

    public StatementDropIndex dropIndex(String str) {
        configIndex(this.cppObj, str);
        return this;
    }

    public StatementDropIndex of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDropIndex of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
