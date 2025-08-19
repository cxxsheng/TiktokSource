package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class Expression extends ExpressionOperable implements IndexedColumnConvertible, ResultColumnConvertible {
    public static native void argument(long j, int i, long j2, double d, String str);

    public static native long as(long j, String str);

    public static native void as(long j, int i);

    public static native long caseWithExp(int i, long j, String str);

    public static native long cast(int i, long j, String str);

    public static native long createCppObj(int i, long j);

    public static native long createWithExistStatement(long j);

    public static native long createWithFunction(String str);

    public static native long createWithNotExistStatement(long j);

    public static native long createWithWindowFunction(String str);

    public static native void distinct(long j);

    public static native void escape(long j, String str);

    public static native void filter(long j, long j2);

    public static native void invoke(long j);

    public static native void invokeAll(long j);

    public static native void overWindow(long j, String str);

    public static native void overWindowDef(long j, long j2);

    public static native void schema(long j, int i, long j2, String str);

    public static native void setWithElseExp(long j, int i, long j2, double d, String str);

    public static native void setWithThenExp(long j, int i, long j2, double d, String str);

    public static native void setWithWhenExp(long j, int i, long j2, double d, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 11;
    }

    public Expression() {
    }

    public Expression argument(double d) {
        argument(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public Expression when(double d) {
        setWithWhenExp(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public Expression then(double d) {
        setWithThenExp(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public Expression else_(double d) {
        setWithElseExp(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public Expression distinct() {
        distinct(this.cppObj);
        return this;
    }

    public Expression invoke() {
        invoke(this.cppObj);
        return this;
    }

    public Expression invokeAll() {
        invokeAll(this.cppObj);
        return this;
    }

    public static Expression case_() {
        Expression expression = new Expression();
        expression.cppObj = caseWithExp(0, 0L, null);
        return expression;
    }

    public Expression escape(String str) {
        escape(this.cppObj, str);
        return this;
    }

    public Expression filter(Expression expression) {
        filter(this.cppObj, expression.cppObj);
        return this;
    }

    public Expression over(String str) {
        overWindow(this.cppObj, str);
        return this;
    }

    public static Expression cast(String str) {
        Expression expression = new Expression();
        expression.cppObj = cast(6, 0L, str);
        return expression;
    }

    public static Expression exists(StatementSelect statementSelect) {
        Expression expression = new Expression();
        expression.cppObj = createWithExistStatement(CppObject.get((CppObject) statementSelect));
        return expression;
    }

    public static Expression function(String str) {
        return ExpressionOperable.createExpression(createWithFunction(str));
    }

    public static Expression notExists(StatementSelect statementSelect) {
        Expression expression = new Expression();
        expression.cppObj = createWithNotExistStatement(CppObject.get((CppObject) statementSelect));
        return expression;
    }

    public static Expression windowFunction(String str) {
        Expression expression = new Expression();
        expression.cppObj = createWithWindowFunction(str);
        return expression;
    }

    public Expression argument(short s) {
        argument(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public ResultColumn as(String str) {
        return new ResultColumn(as(this.cppObj, str));
    }

    public Expression else_(short s) {
        setWithElseExp(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public Expression over(WindowDef windowDef) {
        overWindowDef(this.cppObj, CppObject.get((CppObject) windowDef));
        return this;
    }

    public Expression schema(String str) {
        schema(this.cppObj, 6, 0L, str);
        return this;
    }

    public Expression then(byte b) {
        setWithThenExp(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public Expression when(byte b) {
        setWithWhenExp(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public Expression(BindParameter bindParameter) {
        this.cppObj = createCppObj(Identifier.getCppType((Identifier) bindParameter), CppObject.get((CppObject) bindParameter));
    }

    public static Expression case_(String str) {
        if (str == null) {
            return case_();
        }
        Expression expression = new Expression();
        expression.cppObj = caseWithExp(6, 0L, str);
        return expression;
    }

    public static Expression cast(ExpressionConvertible expressionConvertible) {
        Expression expression = new Expression();
        expression.cppObj = cast(Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), null);
        return expression;
    }

    public Expression argument(int i) {
        argument(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public Expression as(ColumnType columnType) {
        as(this.cppObj, columnType.ordinal());
        return this;
    }

    public Expression else_(byte b) {
        setWithElseExp(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public Expression schema(Schema schema) {
        schema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public Expression then(short s) {
        setWithThenExp(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public Expression when(short s) {
        setWithWhenExp(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public Expression(Column column) {
        this.cppObj = createCppObj(Identifier.getCppType((Identifier) column), CppObject.get((CppObject) column));
    }

    public static Expression case_(ExpressionConvertible expressionConvertible) {
        Expression expression = new Expression();
        expression.cppObj = caseWithExp(Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), null);
        return expression;
    }

    public Expression argument(byte b) {
        argument(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public Expression else_(int i) {
        setWithElseExp(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public Expression then(int i) {
        setWithThenExp(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public Expression when(int i) {
        setWithWhenExp(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public Expression(StatementSelect statementSelect) {
        this.cppObj = createCppObj(Identifier.getCppType((Identifier) statementSelect), CppObject.get((CppObject) statementSelect));
    }

    public Expression argument(boolean z) {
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

    public Expression else_(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        setWithElseExp(j2, 2, j, 0.0d, null);
        return this;
    }

    public Expression then(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        setWithThenExp(j2, 2, j, 0.0d, null);
        return this;
    }

    public Expression when(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        setWithWhenExp(j2, 2, j, 0.0d, null);
        return this;
    }

    public Expression(LiteralValue literalValue) {
        this.cppObj = createCppObj(Identifier.getCppType((Identifier) literalValue), CppObject.get((CppObject) literalValue));
    }

    public Expression argument(String str) {
        if (str != null) {
            argument(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        argument(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public Expression else_(String str) {
        if (str != null) {
            setWithElseExp(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        setWithElseExp(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public Expression then(String str) {
        if (str != null) {
            setWithThenExp(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        setWithThenExp(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public Expression when(String str) {
        if (str != null) {
            setWithWhenExp(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        setWithWhenExp(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public Expression argument(ExpressionConvertible expressionConvertible) {
        argument(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public Expression else_(ExpressionConvertible expressionConvertible) {
        setWithElseExp(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public Expression then(ExpressionConvertible expressionConvertible) {
        setWithThenExp(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public Expression when(ExpressionConvertible expressionConvertible) {
        setWithWhenExp(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public Expression argument(float f) {
        argument(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public Expression else_(float f) {
        setWithElseExp(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public Expression then(float f) {
        setWithThenExp(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public Expression when(float f) {
        setWithWhenExp(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public Expression argument(long j) {
        argument(this.cppObj, 3, j, 0.0d, null);
        return this;
    }

    public Expression else_(long j) {
        setWithElseExp(this.cppObj, 3, j, 0.0d, null);
        return this;
    }

    public Expression then(long j) {
        setWithThenExp(this.cppObj, 3, j, 0.0d, null);
        return this;
    }

    public Expression when(long j) {
        setWithWhenExp(this.cppObj, 3, j, 0.0d, null);
        return this;
    }
}
