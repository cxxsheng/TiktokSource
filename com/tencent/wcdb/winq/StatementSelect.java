package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;
import java.util.Arrays;

/* loaded from: classes37.dex */
public class StatementSelect extends Statement implements TableOrSubqueryConvertible {
    public static native void configCondition(long j, long j2);

    public static native void configDistinct(long j);

    public static native void configExcept(long j);

    public static native void configGroups(long j, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    public static native void configHaving(long j, long j2);

    public static native void configIntersect(long j);

    public static native void configLimitCount(long j, int i, long j2);

    public static native void configLimitRange(long j, int i, long j2, int i2, long j3);

    public static native void configOffset(long j, int i, long j2);

    public static native void configOrders(long j, long[] jArr);

    public static native void configRecursive(long j);

    public static native void configResultColumns(long j, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    public static native void configTableOrSubqueries(long j, int[] iArr, long[] jArr, double[] dArr, String[] strArr);

    public static native void configUnion(long j);

    public static native void configUnionAll(long j);

    public static native void configWith(long j, long[] jArr);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 42;
    }

    public StatementSelect distinct() {
        configDistinct(this.cppObj);
        return this;
    }

    public StatementSelect except() {
        configExcept(this.cppObj);
        return this;
    }

    public StatementSelect intersect() {
        configIntersect(this.cppObj);
        return this;
    }

    public StatementSelect union() {
        configUnion(this.cppObj);
        return this;
    }

    public StatementSelect unionAll() {
        configUnionAll(this.cppObj);
        return this;
    }

    public StatementSelect() {
        this.cppObj = createCppObj();
    }

    public StatementSelect limit(long j) {
        configLimitCount(this.cppObj, 3, j);
        return this;
    }

    public StatementSelect offset(long j) {
        configOffset(this.cppObj, 3, j);
        return this;
    }

    public StatementSelect having(Expression expression) {
        configHaving(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementSelect limit(ExpressionConvertible expressionConvertible) {
        configLimitCount(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementSelect offset(ExpressionConvertible expressionConvertible) {
        configOffset(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementSelect where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementSelect from(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        int[] iArr = new int[strArr.length];
        Arrays.fill(iArr, 6);
        configTableOrSubqueries(this.cppObj, iArr, null, null, strArr);
        return this;
    }

    public StatementSelect groupBy(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            int[] iArr = new int[strArr.length];
            Arrays.fill(iArr, 6);
            configGroups(this.cppObj, iArr, null, null, strArr);
        }
        return this;
    }

    public StatementSelect orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i = 0; i < orderingTermArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) orderingTermArr[i]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public StatementSelect select(String... strArr) {
        if (strArr.length == 0) {
            return this;
        }
        int[] iArr = new int[strArr.length];
        Arrays.fill(iArr, 6);
        configResultColumns(this.cppObj, iArr, null, null, strArr);
        return this;
    }

    public StatementSelect with(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i = 0; i < commonTableExpressionArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) commonTableExpressionArr[i]);
            }
            configWith(this.cppObj, jArr);
        }
        return this;
    }

    public StatementSelect from(TableOrSubqueryConvertible... tableOrSubqueryConvertibleArr) {
        if (tableOrSubqueryConvertibleArr.length == 0) {
            return this;
        }
        int length = tableOrSubqueryConvertibleArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = Identifier.getCppType(tableOrSubqueryConvertibleArr[i]);
            jArr[i] = CppObject.get(tableOrSubqueryConvertibleArr[i]);
        }
        configTableOrSubqueries(this.cppObj, iArr, jArr, null, null);
        return this;
    }

    public StatementSelect groupBy(ExpressionConvertible... expressionConvertibleArr) {
        if (expressionConvertibleArr != null && expressionConvertibleArr.length != 0) {
            int length = expressionConvertibleArr.length;
            int[] iArr = new int[length];
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = Identifier.getCppType(expressionConvertibleArr[i]);
                jArr[i] = CppObject.get(expressionConvertibleArr[i]);
            }
            configGroups(this.cppObj, iArr, jArr, null, null);
        }
        return this;
    }

    public StatementSelect select(ResultColumnConvertible... resultColumnConvertibleArr) {
        if (resultColumnConvertibleArr.length == 0) {
            return this;
        }
        int length = resultColumnConvertibleArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = Identifier.getCppType(resultColumnConvertibleArr[i]);
            jArr[i] = CppObject.get(resultColumnConvertibleArr[i]);
        }
        configResultColumns(this.cppObj, iArr, jArr, null, null);
        return this;
    }

    public StatementSelect withRecursive(CommonTableExpression... commonTableExpressionArr) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public StatementSelect from(Object... objArr) {
        if (objArr.length == 0) {
            return this;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        String[] strArr = new String[length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = objArr[i3];
            if (obj instanceof String) {
                iArr[i3] = 6;
                strArr[i] = obj;
                i++;
            } else if (obj instanceof TableOrSubqueryConvertible) {
                IdentifierConvertible identifierConvertible = (IdentifierConvertible) obj;
                iArr[i3] = Identifier.getCppType(identifierConvertible);
                jArr[i2] = CppObject.get(identifierConvertible);
                i2++;
            }
        }
        String[] strArr2 = strArr;
        if (length * 0.75d > i) {
            if (i == 0) {
                strArr2 = null;
            } else {
                strArr2 = (String[]) Arrays.copyOf(strArr, i);
            }
        }
        configTableOrSubqueries(this.cppObj, iArr, jArr, null, strArr2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StatementSelect groupBy(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            int length = objArr.length;
            int[] iArr = new int[length];
            long[] jArr = new long[length];
            String[] strArr = new String[length];
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                Object obj = objArr[i3];
                if (obj instanceof String) {
                    iArr[i3] = 6;
                    strArr[i] = obj;
                    i++;
                } else if (obj instanceof ExpressionConvertible) {
                    IdentifierConvertible identifierConvertible = (IdentifierConvertible) obj;
                    iArr[i3] = Identifier.getCppType(identifierConvertible);
                    jArr[i2] = CppObject.get(identifierConvertible);
                    i2++;
                }
            }
            String[] strArr2 = strArr;
            if (length * 0.75d > i) {
                if (i == 0) {
                    strArr2 = null;
                } else {
                    strArr2 = (String[]) Arrays.copyOf(strArr, i);
                }
            }
            configGroups(this.cppObj, iArr, jArr, null, strArr2);
            return this;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StatementSelect select(Object... objArr) {
        if (objArr.length == 0) {
            return this;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        long[] jArr = new long[length];
        String[] strArr = new String[length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = objArr[i3];
            if (obj instanceof String) {
                iArr[i3] = 6;
                strArr[i] = obj;
                i++;
            } else if (obj instanceof ResultColumnConvertible) {
                IdentifierConvertible identifierConvertible = (IdentifierConvertible) obj;
                iArr[i3] = Identifier.getCppType(identifierConvertible);
                jArr[i2] = CppObject.get(identifierConvertible);
                i2++;
            }
        }
        String[] strArr2 = strArr;
        if (length * 0.75d > i) {
            if (i == 0) {
                strArr2 = null;
            } else {
                strArr2 = (String[]) Arrays.copyOf(strArr, i);
            }
        }
        configResultColumns(this.cppObj, iArr, jArr, null, strArr2);
        return this;
    }

    public StatementSelect limit(long j, long j2) {
        configLimitRange(this.cppObj, 3, j, 3, j2);
        return this;
    }

    public StatementSelect limit(long j, ExpressionConvertible expressionConvertible) {
        configLimitRange(this.cppObj, 3, j, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementSelect limit(ExpressionConvertible expressionConvertible, long j) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 3, j);
        return this;
    }

    public StatementSelect limit(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2));
        return this;
    }
}
