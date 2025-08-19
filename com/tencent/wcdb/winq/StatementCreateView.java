package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementCreateView extends Statement {
    public static native void configAs(long j, long j2);

    public static native void configColumns(long j, int i, long[] jArr, String[] strArr);

    public static native void configIfNotExist(long j);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTemp(long j);

    public static native void configView(long j, String str);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 46;
    }

    public StatementCreateView ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateView() {
        this.cppObj = createCppObj();
    }

    public StatementCreateView createView(String str) {
        configView(this.cppObj, str);
        return this;
    }

    public StatementCreateView as(StatementSelect statementSelect) {
        configAs(this.cppObj, CppObject.get((CppObject) statementSelect));
        return this;
    }

    public StatementCreateView createTempView(String str) {
        configView(this.cppObj, str);
        configTemp(this.cppObj);
        return this;
    }

    public StatementCreateView of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateView withColumns(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        configColumns(this.cppObj, 6, null, strArr);
        return this;
    }

    public StatementCreateView of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementCreateView withColumns(Column... columnArr) {
        if (columnArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnArr.length];
        for (int i = 0; i < columnArr.length; i++) {
            jArr[i] = CppObject.get((CppObject) columnArr[i]);
        }
        configColumns(this.cppObj, 7, jArr, null);
        return this;
    }
}
