package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementCreateVirtualTable extends Statement {
    public static native void configArguments(long j, String[] strArr);

    public static native void configIfNotExist(long j);

    public static native void configModule(long j, String str);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTable(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 47;
    }

    public StatementCreateVirtualTable ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateVirtualTable() {
        this.cppObj = createCppObj();
    }

    public StatementCreateVirtualTable arguments(String... strArr) {
        configArguments(this.cppObj, strArr);
        return this;
    }

    public StatementCreateVirtualTable createVirtualTable(String str) {
        configTable(this.cppObj, str);
        return this;
    }

    public StatementCreateVirtualTable usingModule(String str) {
        configModule(this.cppObj, str);
        return this;
    }

    public StatementCreateVirtualTable of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateVirtualTable of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
