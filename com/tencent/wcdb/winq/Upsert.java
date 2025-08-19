package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class Upsert extends Identifier {
    public static native void configDoNothing(long j);

    public static native void configDoUpdate(long j);

    public static native void configIndexedColumn(long j, int i, long[] jArr, String[] strArr);

    public static native void configSetColumns(long j, int i, long[] jArr, String[] strArr);

    public static native void configToValue(long j, int i, long j2, double d, String str);

    public static native void configWhere(long j, long j2);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 23;
    }

    public Upsert onConflict() {
        return this;
    }

    public Upsert to(double d) {
        configToValue(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public Upsert doNoThing() {
        configDoNothing(this.cppObj);
        return this;
    }

    public Upsert doUpdate() {
        configDoUpdate(this.cppObj);
        return this;
    }

    public Upsert() {
        this.cppObj = createCppObj();
    }

    public Upsert indexedBy(String... strArr) {
        configIndexedColumn(this.cppObj, 6, null, strArr);
        return this;
    }

    public Upsert set(String... strArr) {
        configSetColumns(this.cppObj, 6, null, strArr);
        return this;
    }

    public Upsert to(byte b) {
        configToValue(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public Upsert where(Expression expression) {
        configWhere(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public Upsert to(short s) {
        configToValue(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public Upsert indexedBy(IndexedColumnConvertible... indexedColumnConvertibleArr) {
        if (indexedColumnConvertibleArr.length == 0) {
            return this;
        }
        long[] jArr = new long[indexedColumnConvertibleArr.length];
        for (int i = 0; i < indexedColumnConvertibleArr.length; i++) {
            jArr[i] = CppObject.get(indexedColumnConvertibleArr[i]);
        }
        configIndexedColumn(this.cppObj, Identifier.getCppType(indexedColumnConvertibleArr[0]), jArr, null);
        return this;
    }

    public Upsert set(Column... columnArr) {
        if (columnArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnArr.length];
        for (int i = 0; i < columnArr.length; i++) {
            jArr[i] = CppObject.get((CppObject) columnArr[i]);
        }
        configSetColumns(this.cppObj, Identifier.getCppType((Identifier) columnArr[0]), jArr, null);
        return this;
    }

    public Upsert to(int i) {
        configToValue(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public Upsert to(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        configToValue(j2, 2, j, 0.0d, null);
        return this;
    }

    public Upsert to(String str) {
        if (str != null) {
            configToValue(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        configToValue(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public Upsert to(ExpressionConvertible expressionConvertible) {
        configToValue(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public Upsert to(float f) {
        configToValue(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public Upsert to(long j) {
        configToValue(this.cppObj, 3, j, 0.0d, null);
        return this;
    }
}
