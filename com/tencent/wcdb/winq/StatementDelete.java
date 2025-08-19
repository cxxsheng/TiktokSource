package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class StatementDelete extends Statement {
    public static native void configCondition(long j, long j2);

    public static native void configLimitCount(long j, int i, long j2);

    public static native void configLimitRange(long j, int i, long j2, int i2, long j3);

    public static native void configOffset(long j, int i, long j2);

    public static native void configOrders(long j, long[] jArr);

    public static native void configRecursive(long j);

    public static native void configTable(long j, int i, long j2, String str);

    public static native void configWith(long j, long[] jArr);

    public static native long createCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 44;
    }

    public StatementDelete() {
        this.cppObj = createCppObj();
    }

    public StatementDelete limit(long j) {
        configLimitCount(this.cppObj, 3, j);
        return this;
    }

    public StatementDelete offset(long j) {
        configOffset(this.cppObj, 3, j);
        return this;
    }

    public StatementDelete deleteFrom(String str) {
        configTable(this.cppObj, 6, 0L, str);
        return this;
    }

    public StatementDelete limit(ExpressionConvertible expressionConvertible) {
        configLimitCount(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementDelete offset(ExpressionConvertible expressionConvertible) {
        configOffset(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementDelete where(Expression expression) {
        configCondition(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public StatementDelete deleteFrom(QualifiedTable qualifiedTable) {
        configTable(this.cppObj, Identifier.getCppType((Identifier) qualifiedTable), CppObject.get((CppObject) qualifiedTable), null);
        return this;
    }

    public StatementDelete orderBy(OrderingTerm... orderingTermArr) {
        if (orderingTermArr != null && orderingTermArr.length != 0) {
            long[] jArr = new long[orderingTermArr.length];
            for (int i = 0; i < orderingTermArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) orderingTermArr[i]);
            }
            configOrders(this.cppObj, jArr);
        }
        return this;
    }

    public StatementDelete with(CommonTableExpression... commonTableExpressionArr) {
        if (commonTableExpressionArr != null && commonTableExpressionArr.length != 0) {
            long[] jArr = new long[commonTableExpressionArr.length];
            for (int i = 0; i < commonTableExpressionArr.length; i++) {
                jArr[i] = CppObject.get((CppObject) commonTableExpressionArr[i]);
            }
            configWith(this.cppObj, jArr);
        }
        return this;
    }

    public StatementDelete withRecursive(CommonTableExpression... commonTableExpressionArr) {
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

    public StatementDelete limit(long j, long j2) {
        configLimitRange(this.cppObj, 3, j, 3, j2);
        return this;
    }

    public StatementDelete limit(long j, ExpressionConvertible expressionConvertible) {
        configLimitRange(this.cppObj, 3, j, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
        return this;
    }

    public StatementDelete limit(ExpressionConvertible expressionConvertible, long j) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 3, j);
        return this;
    }

    public StatementDelete limit(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        configLimitRange(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2));
        return this;
    }
}
