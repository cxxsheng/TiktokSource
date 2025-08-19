package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementUpdate extends Statement {
    public static native void configColumns(long j, int i, long[] jArr, String[] strArr);

    public static native void configColumnsToBindParameters(long j, int i, long[] jArr, String[] strArr);

    public static native void configColumnsToValues(long j, int i, long[] jArr, String[] strArr, int[] iArr, long[] jArr2, double[] dArr, String[] strArr2);

    public static native void configCondition(long j, long j2);

    public static native void configConflictAction(long j, int i);

    public static native void configLimitCount(long j, int i, long j2);

    public static native void configLimitRange(long j, int i, long j2, int i2, long j3);

    public static native void configOffset(long j, int i, long j2);

    public static native void configOrders(long j, long[] jArr);

    public static native void configRecursive(long j);

    public static native void configTable(long j, int i, long j2, String str);

    public static native void configToValue(long j, int i, long j2, double d, String str);

    public static native void configWith(long j, long[] jArr);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 45;
    }

    public StatementUpdate to(double d) {
        configToValue(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public StatementUpdate() {
        this.cppObj = createCppObj();
    }

    public StatementUpdate orAbort() {
        configConflictAction(this.cppObj, ConflictAction.Abort.ordinal());
        return this;
    }

    public StatementUpdate orFail() {
        configConflictAction(this.cppObj, ConflictAction.Fail.ordinal());
        return this;
    }

    public StatementUpdate orIgnore() {
        configConflictAction(this.cppObj, ConflictAction.Ignore.ordinal());
        return this;
    }

    public StatementUpdate orReplace() {
        configConflictAction(this.cppObj, ConflictAction.Replace.ordinal());
        return this;
    }

    public StatementUpdate orRollback() {
        configConflictAction(this.cppObj, ConflictAction.Rollback.ordinal());
        return this;
    }

    public StatementUpdate limit(long j) {
        configLimitCount(this.cppObj, 3, j);
        return this;
    }

    public StatementUpdate offset(long j) {
        configOffset(this.cppObj, 3, j);
        return this;
    }

    public StatementUpdate limit(ExpressionConvertible expressionConvertible) {
        configLimitCount(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementUpdate offset(ExpressionConvertible expressionConvertible) {
        configOffset(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementUpdate set(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        configColumns(this.cppObj, 6, null, strArr);
        return this;
    }

    public StatementUpdate setColumnsToBindParameters(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        configColumnsToBindParameters(this.cppObj, 6, null, strArr);
        return this;
    }

    public StatementUpdate to(int i) {
        configToValue(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public StatementUpdate update(String str) {
        configTable(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementUpdate where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementUpdate orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i = 0; i < orderingTermArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) orderingTermArr[i]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public StatementUpdate set(Column... columnArr) {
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

    public StatementUpdate setColumnsToBindParameters(Column... columnArr) {
        if (columnArr.length == 0) {
            return this;
        }
        long[] jArr = new long[columnArr.length];
        for (int i = 0; i < columnArr.length; i++) {
            jArr[i] = CppObject.get((CppObject) columnArr[i]);
        }
        configColumnsToBindParameters(this.cppObj, 7, jArr, null);
        return this;
    }

    public StatementUpdate to(short s) {
        configToValue(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public StatementUpdate update(QualifiedTable qualifiedTable) {
        configTable(this.cppObj, Identifier.getCppType((Identifier) qualifiedTable), CppObject.get((CppObject) qualifiedTable), null);
        return this;
    }

    public StatementUpdate with(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i = 0; i < commonTableExpressionArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) commonTableExpressionArr[i]);
            }
            configWith(this.cppObj, jArr);
        }
        return this;
    }

    public StatementUpdate to(byte b) {
        configToValue(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public StatementUpdate withRecursive(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i = 0; i < commonTableExpressionArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) commonTableExpressionArr[i]);
            }
            configWith(this.cppObj, jArr);
            configRecursive(this.cppObj);
        }
        return this;
    }

    public StatementUpdate to(boolean z) {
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

    public StatementUpdate to(String str) {
        if (str != null) {
            configToValue(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        configToValue(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public StatementUpdate to(ExpressionConvertible expressionConvertible) {
        configToValue(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public StatementUpdate to(float f) {
        configToValue(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public StatementUpdate to(long j) {
        configToValue(this.cppObj, 3, j, 0.0d, null);
        return this;
    }

    public StatementUpdate limit(long j, long j2) {
        configLimitRange(this.cppObj, 3, j, 3, j2);
        return this;
    }

    public StatementUpdate setColumnsToValues(String[] strArr, Object[] objArr) {
        if (strArr.length != 0 && objArr.length != 0) {
            MultiTypeArray multiTypeArray = new MultiTypeArray(objArr);
            configColumnsToValues(this.cppObj, 6, null, strArr, multiTypeArray.types, multiTypeArray.longValues, multiTypeArray.doubleValues, multiTypeArray.stringValues);
        }
        return this;
    }

    public StatementUpdate limit(long j, ExpressionConvertible expressionConvertible) {
        configLimitRange(this.cppObj, 3, j, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementUpdate setColumnsToValues(Column[] columnArr, Object[] objArr) {
        if (columnArr.length != 0 && objArr.length != 0) {
            long[] jArr = new long[columnArr.length];
            for (int i = 0; i < columnArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) columnArr[i]);
            }
            MultiTypeArray multiTypeArray = new MultiTypeArray(objArr);
            configColumnsToValues(this.cppObj, 7, jArr, null, multiTypeArray.types, multiTypeArray.longValues, multiTypeArray.doubleValues, multiTypeArray.stringValues);
        }
        return this;
    }

    public StatementUpdate limit(ExpressionConvertible expressionConvertible, long j) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 3, j);
        return this;
    }

    public StatementUpdate limit(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2));
        return this;
    }
}
