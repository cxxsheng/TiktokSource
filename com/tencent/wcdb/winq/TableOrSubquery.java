package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class TableOrSubquery extends Identifier implements TableOrSubqueryConvertible {
    public static native void argument(long j, int i, long j2, double d, String str);

    public static native void as(long j, String str);

    public static native long createCppObj(int i, long j, String str);

    public static native long createCppObj(int i, long[] jArr, String[] strArr);

    public static native long createWithFunction(String str);

    public static native void indexedBy(long j, String str);

    public static native void notIndexed(long j);

    public static native void schema(long j, int i, long j2, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 26;
    }

    public TableOrSubquery() {
    }

    public TableOrSubquery argument(double d) {
        argument(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public TableOrSubquery notIndexd() {
        notIndexed(this.cppObj);
        return this;
    }

    public TableOrSubquery as(String str) {
        as(this.cppObj, str);
        return this;
    }

    public TableOrSubquery indexedBy(String str) {
        indexedBy(this.cppObj, str);
        return this;
    }

    public TableOrSubquery(String str) {
        this.cppObj = createCppObj(6, 0L, str);
    }

    public static TableOrSubquery function(String str) {
        TableOrSubquery tableOrSubquery = new TableOrSubquery();
        tableOrSubquery.cppObj = createWithFunction(str);
        return tableOrSubquery;
    }

    public TableOrSubquery argument(byte b) {
        argument(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public TableOrSubquery schema(String str) {
        schema(this.cppObj, 6, 0L, str);
        return this;
    }

    public TableOrSubquery(TableOrSubqueryConvertible tableOrSubqueryConvertible) {
        this.cppObj = createCppObj(Identifier.getCppType(tableOrSubqueryConvertible), CppObject.get(tableOrSubqueryConvertible), (String) null);
    }

    public TableOrSubquery argument(int i) {
        argument(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public TableOrSubquery schema(Schema schema) {
        schema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public TableOrSubquery(String... strArr) {
        this.cppObj = createCppObj(6, (long[]) null, strArr);
    }

    public TableOrSubquery argument(short s) {
        argument(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public TableOrSubquery(TableOrSubqueryConvertible... tableOrSubqueryConvertibleArr) {
        if (tableOrSubqueryConvertibleArr.length == 0) {
            this.cppObj = createCppObj(6, new long[0], (String[]) null);
            return;
        }
        long[] jArr = new long[tableOrSubqueryConvertibleArr.length];
        for (int i = 0; i < tableOrSubqueryConvertibleArr.length; i++) {
            jArr[i] = CppObject.get(tableOrSubqueryConvertibleArr[i]);
        }
        this.cppObj = createCppObj(Identifier.getCppType(tableOrSubqueryConvertibleArr[0]), jArr, (String[]) null);
    }

    public TableOrSubquery argument(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        argument(j2, 2, j, 0.0d, null);
        return this;
    }

    public TableOrSubquery argument(String str) {
        if (str != null) {
            argument(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        argument(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public TableOrSubquery argument(ExpressionConvertible expressionConvertible) {
        argument(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public TableOrSubquery argument(float f) {
        argument(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public TableOrSubquery argument(long j) {
        argument(this.cppObj, 3, j, 0.0d, null);
        return this;
    }
}
