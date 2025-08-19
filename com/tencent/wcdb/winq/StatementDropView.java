package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementDropView extends Statement {
    public static native void configIfExist(long j);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configView(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 52;
    }

    public StatementDropView ifExist() {
        configIfExist(this.cppObj);
        return this;
    }

    public StatementDropView() {
        this.cppObj = createCppObj();
    }

    public StatementDropView dropView(String str) {
        configView(this.cppObj, str);
        return this;
    }

    public StatementDropView of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDropView of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
