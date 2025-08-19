package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementCreateIndex extends Statement {
    public static native void configCondition(long j, long j2);

    public static native void configIfNotExist(long j);

    public static native void configIndexedColumns(long j, int i, long[] jArr, String[] strArr);

    public static native void configSchema(long j, int i, long j2, String str);

    public static native void configTableName(long j, String str);

    public static native void configUnique(long j);

    public static native long createCppObj();

    public static native void createIndex(long j, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 39;
    }

    public StatementCreateIndex ifNotExist() {
        configIfNotExist(this.cppObj);
        return this;
    }

    public StatementCreateIndex unique() {
        configUnique(this.cppObj);
        return this;
    }

    public StatementCreateIndex() {
        this.cppObj = createCppObj();
    }

    public StatementCreateIndex createIndex(String str) {
        createIndex(this.cppObj, str);
        return this;
    }

    public StatementCreateIndex indexedBy(String... strArr) {
        configIndexedColumns(this.cppObj, 6, null, strArr);
        return this;
    }

    public StatementCreateIndex on(String str) {
        configTableName(this.cppObj, str);
        return this;
    }

    public StatementCreateIndex of(String str) {
        configSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementCreateIndex where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementCreateIndex of(Schema schema) {
        configSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public StatementCreateIndex indexedBy(IndexedColumnConvertible... indexedColumnConvertibleArr) {
        if (indexedColumnConvertibleArr.length == 0) {
            return this;
        }
        long[] jArr = new long[indexedColumnConvertibleArr.length];
        for (int i = 0; i < indexedColumnConvertibleArr.length; i++) {
            jArr[i] = CppObject.get(indexedColumnConvertibleArr[i]);
        }
        configIndexedColumns(this.cppObj, Identifier.getCppType(indexedColumnConvertibleArr[0]), jArr, null);
        return this;
    }
}
