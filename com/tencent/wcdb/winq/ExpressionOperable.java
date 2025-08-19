package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import java.util.List;
import java.util.Set;

/* loaded from: classes37.dex */
public abstract class ExpressionOperable extends Identifier implements ExpressionConvertible {

    public static class BinaryOperatorType {
    }

    public static native long betweenOperate(int i, long j, int i2, long j2, double d, String str, int i3, long j3, double d2, String str2, boolean z);

    public static native long binaryOperate(int i, long j, int i2, long j2, double d, String str, int i3, boolean z);

    public static native long collate(int i, long j, String str);

    public static native long in(int i, long j, int i2, long[] jArr, double[] dArr, String[] strArr, boolean z);

    public static native long inFunction(int i, long j, String str, boolean z);

    public static native long inSelect(int i, long j, long j2, boolean z);

    public static native long inTable(int i, long j, String str, boolean z);

    public static native long nullOperate(int i, long j, boolean z);

    public Expression between(ExpressionConvertible expressionConvertible, String str) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, 6, 0L, 0.0d, str, false));
    }

    public Expression between(long j, long j2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, 3, j2, 0.0d, null, false));
    }

    public Expression between(long j, double d) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, 5, 0L, d, null, false));
    }

    public Expression between(long j, String str) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, 6, 0L, 0.0d, str, false));
    }

    public Expression between(double d, long j) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, 3, j, 0.0d, null, false));
    }

    public Expression between(double d, String str) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, 6, 0L, 0.0d, str, false));
    }

    public Expression between(String str, long j) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, 3, j, 0.0d, null, false));
    }

    public Expression between(String str, double d) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, 5, 0L, d, null, false));
    }

    public Expression between(String str, String str2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, 6, 0L, 0.0d, str2, false));
    }

    public Expression notBetween(ExpressionConvertible expressionConvertible, String str) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, 6, 0L, 0.0d, str, true));
    }

    public Expression notBetween(long j, long j2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, 3, j2, 0.0d, null, true));
    }

    public Expression notBetween(long j, double d) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, 5, 0L, d, null, true));
    }

    public Expression notBetween(long j, String str) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, 6, 0L, 0.0d, str, true));
    }

    public Expression notBetween(double d, long j) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, 3, j, 0.0d, null, true));
    }

    public Expression notBetween(double d, String str) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, 6, 0L, 0.0d, str, true));
    }

    public Expression notBetween(String str, long j) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, 3, j, 0.0d, null, true));
    }

    public Expression notBetween(String str, double d) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, 5, 0L, d, null, true));
    }

    public Expression notBetween(String str, String str2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, 6, 0L, 0.0d, str2, true));
    }

    public Expression in(short... sArr) {
        long[] jArr = new long[sArr.length];
        for (int i = 0; i < sArr.length; i++) {
            jArr[i] = sArr[i];
        }
        return in(jArr, false);
    }

    public Expression in(Short[] shArr) {
        long[] jArr = new long[shArr.length];
        for (int i = 0; i < shArr.length; i++) {
            jArr[i] = shArr[i].shortValue();
        }
        return in(jArr, false);
    }

    public Expression in(int... iArr) {
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return in(jArr, false);
    }

    public Expression in(Integer[] numArr) {
        long[] jArr = new long[numArr.length];
        for (int i = 0; i < numArr.length; i++) {
            jArr[i] = numArr[i].intValue();
        }
        return in(jArr, false);
    }

    public Expression in(float... fArr) {
        double[] dArr = new double[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            dArr[i] = fArr[i];
        }
        return in(dArr, false);
    }

    public Expression in(Float[] fArr) {
        double[] dArr = new double[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            dArr[i] = fArr[i].floatValue();
        }
        return in(dArr, false);
    }

    public <T> Expression in(Set<T> set) {
        return in(set.toArray(), false);
    }

    public <T> Expression in(List<T> list) {
        return in(list.toArray(), false);
    }

    public Expression notIn(short... sArr) {
        long[] jArr = new long[sArr.length];
        for (int i = 0; i < sArr.length; i++) {
            jArr[i] = sArr[i];
        }
        return in(jArr, true);
    }

    public Expression notIn(Short[] shArr) {
        long[] jArr = new long[shArr.length];
        for (int i = 0; i < shArr.length; i++) {
            jArr[i] = shArr[i].shortValue();
        }
        return in(jArr, true);
    }

    public Expression notIn(int... iArr) {
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return in(jArr, true);
    }

    public Expression notIn(float... fArr) {
        double[] dArr = new double[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            dArr[i] = fArr[i];
        }
        return in(dArr, true);
    }

    public <T> Expression notIn(Set<T> set) {
        return in(set.toArray(), true);
    }

    public <T> Expression notIn(List<T> list) {
        return in(list.toArray(), true);
    }

    private Expression in(long[] jArr, boolean z) {
        return createExpression(in(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, jArr, null, null, z));
    }

    private Expression in(double[] dArr, boolean z) {
        return createExpression(in(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, null, dArr, null, z));
    }

    private Expression in(String[] strArr, boolean z) {
        return createExpression(in(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, null, null, strArr, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Expression in(Object[] objArr, boolean z) {
        if (objArr == null || objArr.length == 0) {
            return in((long[]) null, z);
        }
        int i = 0;
        int objectType = MultiTypeArray.getObjectType(objArr[0]);
        if (objectType == 10) {
            long[] jArr = new long[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                jArr[i2] = CppObject.get((CppObject) objArr[i2]);
            }
            return in(Identifier.getCppType((Identifier) objArr[0]), jArr, z);
        }
        if (objectType == 11) {
            int i3 = AnonymousClass1.$SwitchMap$com$tencent$wcdb$winq$ColumnType[((Value) objArr[0]).getType().ordinal()];
            if (i3 == 1) {
                long[] jArr2 = new long[objArr.length];
                while (i < objArr.length) {
                    jArr2[i] = ((Value) objArr[i]).getLong();
                    i++;
                }
                return in(jArr2, z);
            }
            if (i3 == 2) {
                double[] dArr = new double[objArr.length];
                while (i < objArr.length) {
                    dArr[i] = ((Value) objArr[i]).getDouble();
                    i++;
                }
                return in(dArr, z);
            }
            if (i3 == 3) {
                String[] strArr = new String[objArr.length];
                while (i < objArr.length) {
                    strArr[i] = ((Value) objArr[i]).getText();
                    i++;
                }
                return in(strArr, z);
            }
            if (objArr instanceof String[]) {
                return in((String[]) objArr, z);
            }
            int length = objArr.length;
            String[] strArr2 = new String[length];
            while (i < length) {
                strArr2[i] = objArr[i];
                i++;
            }
            return in(strArr2, z);
        }
        if (objectType == 9) {
            if (objArr instanceof String[]) {
                return in((String[]) objArr, z);
            }
            int length2 = objArr.length;
            String[] strArr3 = new String[length2];
            while (i < length2) {
                strArr3[i] = objArr[i];
                i++;
            }
            return in(strArr3, z);
        }
        if (objectType >= 7) {
            if (objectType != 12) {
                double[] dArr2 = new double[objArr.length];
                while (i < objArr.length) {
                    if (objectType == 7) {
                        dArr2[i] = ((Float) objArr[i]).floatValue();
                    } else {
                        dArr2[i] = ((Double) objArr[i]).doubleValue();
                    }
                    i++;
                }
                return in(dArr2, z);
            }
            return in((long[]) null);
        }
        long[] jArr3 = new long[objArr.length];
        while (i < objArr.length) {
            if (objectType == 0) {
                jArr3[i] = 0;
            } else if (objectType == 1) {
                jArr3[i] = ((Boolean) objArr[i]).booleanValue() ? 1L : 0L;
            } else if (objectType == 2) {
                jArr3[i] = ((Character) objArr[i]).charValue();
            } else if (objectType == 4) {
                jArr3[i] = ((Short) objArr[i]).shortValue();
            } else if (objectType == 5) {
                jArr3[i] = ((Integer) objArr[i]).intValue();
            } else if (objectType == 6) {
                jArr3[i] = ((Long) objArr[i]).longValue();
            }
            i++;
        }
        return in(jArr3, z);
    }

    public Expression isNull() {
        return nullOperate(false);
    }

    public Expression notNull() {
        return nullOperate(true);
    }

    public Expression abs() {
        Expression expressionFunction = Expression.function("ABS");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression avg() {
        Expression expressionFunction = Expression.function("AVG");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression bm25() {
        Expression expressionFunction = Expression.function("bm25");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression count() {
        Expression expressionFunction = Expression.function("COUNT");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression groupConcat() {
        Expression expressionFunction = Expression.function("GROUP_CONCAT");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression hex() {
        Expression expressionFunction = Expression.function("HEX");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression highlight() {
        Expression expressionFunction = Expression.function("highlight");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression length() {
        Expression expressionFunction = Expression.function("LENGTH");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression lower() {
        Expression expressionFunction = Expression.function("LOWER");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression matchInfo() {
        Expression expressionFunction = Expression.function("matchInfo");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression max() {
        Expression expressionFunction = Expression.function("MAX");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression min() {
        Expression expressionFunction = Expression.function("MIN");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression offsets() {
        Expression expressionFunction = Expression.function("offsets");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression round() {
        Expression expressionFunction = Expression.function("ROUND");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression snippet() {
        Expression expressionFunction = Expression.function("snippet");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression substringMatchInfo() {
        Expression expressionFunction = Expression.function("substring_match_info");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression sum() {
        Expression expressionFunction = Expression.function("SUM");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression total() {
        Expression expressionFunction = Expression.function("TOTAL");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    public Expression upper() {
        Expression expressionFunction = Expression.function("UPPER");
        expressionFunction.argument(this);
        return expressionFunction;
    }

    /* renamed from: com.tencent.wcdb.winq.ExpressionOperable$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$tencent$wcdb$winq$ColumnType;

        static {
            int[] iArr = new int[ColumnType.values().length];
            $SwitchMap$com$tencent$wcdb$winq$ColumnType = iArr;
            try {
                iArr[ColumnType.Integer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Float.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$wcdb$winq$ColumnType[ColumnType.Text.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Expression createExpression(long j) {
        Expression expression = new Expression();
        expression.cppObj = j;
        return expression;
    }

    public Expression add(short s) {
        return binaryOperate(s, 5, false);
    }

    public Expression and(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 18, false);
    }

    public Expression bitAnd(long j) {
        return binaryOperate(j, 9, false);
    }

    public Expression bitOr(long j) {
        return binaryOperate(j, 10, false);
    }

    public Expression concat(byte b) {
        return binaryOperate(b, 1, false);
    }

    public Expression divide(byte b) {
        return binaryOperate(b, 3, false);
    }

    public Expression eq(long j) {
        return binaryOperate(j, 15, false);
    }

    public Expression ge(long j) {
        return binaryOperate(j, 14, false);
    }

    public Expression glob(String str) {
        return binaryOperate(str, 21, false);
    }

    public Expression gt(long j) {
        return binaryOperate(j, 13, false);
    }

    public Expression in(Value... valueArr) {
        return in((Object[]) valueArr, false);
    }

    public Expression inFunction(String str) {
        return inFunction(str, false);
    }

    public Expression inTable(String str) {
        return inTable(str, false);
    }

    public Expression is(long j) {
        return binaryOperate(j, 17, false);
    }

    public Expression isNot(long j) {
        return binaryOperate(j, 17, true);
    }

    public Expression le(long j) {
        return binaryOperate(j, 12, false);
    }

    public Expression leftShift(short s) {
        return binaryOperate(s, 7, false);
    }

    public Expression like(String str) {
        return binaryOperate(str, 20, false);
    }

    public Expression lt(long j) {
        return binaryOperate(j, 11, false);
    }

    public Expression match(String str) {
        return binaryOperate(str, 23, false);
    }

    public Expression minus(byte b) {
        return binaryOperate(b, 6, false);
    }

    public Expression mod(short s) {
        return binaryOperate(s, 4, false);
    }

    public Expression multiply(int i) {
        return binaryOperate(i, 2, false);
    }

    public Expression notEq(long j) {
        return binaryOperate(j, 16, false);
    }

    public Expression notGlob(String str) {
        return binaryOperate(str, 21, true);
    }

    public Expression notIn(long... jArr) {
        return in(jArr, true);
    }

    public Expression notInFunction(String str) {
        return inFunction(str, true);
    }

    public Expression notInTable(String str) {
        return inTable(str, true);
    }

    public Expression notLike(String str) {
        return binaryOperate(str, 20, true);
    }

    public Expression notMatch(String str) {
        return binaryOperate(str, 23, true);
    }

    public Expression notRegexp(String str) {
        return binaryOperate(str, 22, true);
    }

    public Expression or(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 19, false);
    }

    public Expression regexp(String str) {
        return binaryOperate(str, 22, false);
    }

    public Expression rightShift(long j) {
        return binaryOperate(j, 8, false);
    }

    public Expression add(int i) {
        return binaryOperate(i, 5, false);
    }

    public Expression bitAnd(short s) {
        return binaryOperate(s, 9, false);
    }

    public Expression bitOr(int i) {
        return binaryOperate(i, 10, false);
    }

    public Expression concat(int i) {
        return binaryOperate(i, 1, false);
    }

    public Expression divide(int i) {
        return binaryOperate(i, 3, false);
    }

    public Expression eq(byte b) {
        return binaryOperate(b, 15, false);
    }

    public Expression ge(int i) {
        return binaryOperate(i, 14, false);
    }

    public Expression gt(byte b) {
        return binaryOperate(b, 13, false);
    }

    public Expression in(Long[] lArr) {
        return in((Object[]) lArr, false);
    }

    public Expression is(int i) {
        return binaryOperate(i, 17, false);
    }

    public Expression isNot(short s) {
        return binaryOperate(s, 17, true);
    }

    public Expression le(int i) {
        return binaryOperate(i, 12, false);
    }

    public Expression leftShift(int i) {
        return binaryOperate(i, 7, false);
    }

    public Expression lt(short s) {
        return binaryOperate(s, 11, false);
    }

    public Expression minus(int i) {
        return binaryOperate(i, 6, false);
    }

    public Expression mod(byte b) {
        return binaryOperate(b, 4, false);
    }

    public Expression multiply(short s) {
        return binaryOperate(s, 2, false);
    }

    public Expression notEq(int i) {
        return binaryOperate(i, 16, false);
    }

    public Expression notIn(double... dArr) {
        return in(dArr, true);
    }

    public Expression rightShift(int i) {
        return binaryOperate(i, 8, false);
    }

    private Expression nullOperate(boolean z) {
        Expression expression = new Expression();
        expression.cppObj = nullOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), z);
        return expression;
    }

    public Expression add(byte b) {
        return binaryOperate(b, 5, false);
    }

    public Expression bitAnd(byte b) {
        return binaryOperate(b, 9, false);
    }

    public Expression bitOr(byte b) {
        return binaryOperate(b, 10, false);
    }

    public Expression collate(String str) {
        return createExpression(collate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), str));
    }

    public Expression concat(short s) {
        return binaryOperate(s, 1, false);
    }

    public Expression divide(short s) {
        return binaryOperate(s, 3, false);
    }

    public Expression eq(short s) {
        return binaryOperate(s, 15, false);
    }

    public Expression ge(short s) {
        return binaryOperate(s, 14, false);
    }

    public Expression groupConcat(String str) {
        Expression expressionFunction = Expression.function("GROUP_CONCAT");
        expressionFunction.argument(this);
        expressionFunction.argument(str);
        return expressionFunction;
    }

    public Expression gt(short s) {
        return binaryOperate(s, 13, false);
    }

    public Expression in(Double[] dArr) {
        return in((Object[]) dArr, false);
    }

    public Expression is(short s) {
        return binaryOperate(s, 17, false);
    }

    public Expression isNot(int i) {
        return binaryOperate(i, 17, true);
    }

    public Expression le(short s) {
        return binaryOperate(s, 12, false);
    }

    public Expression leftShift(byte b) {
        return binaryOperate(b, 7, false);
    }

    public Expression lt(byte b) {
        return binaryOperate(b, 11, false);
    }

    public Expression minus(short s) {
        return binaryOperate(s, 6, false);
    }

    public Expression mod(int i) {
        return binaryOperate(i, 4, false);
    }

    public Expression multiply(byte b) {
        return binaryOperate(b, 2, false);
    }

    public Expression notEq(short s) {
        return binaryOperate(s, 16, false);
    }

    public Expression notIn(StatementSelect statementSelect) {
        return in(statementSelect, true);
    }

    public Expression rightShift(byte b) {
        return binaryOperate(b, 8, false);
    }

    public Expression add(float f) {
        return binaryOperate(f, 5, false);
    }

    public Expression bitAnd(int i) {
        return binaryOperate(i, 9, false);
    }

    public Expression bitOr(short s) {
        return binaryOperate(s, 10, false);
    }

    public Expression concat(float f) {
        return binaryOperate(f, 1, false);
    }

    public Expression divide(float f) {
        return binaryOperate(f, 3, false);
    }

    public Expression eq(int i) {
        return binaryOperate(i, 15, false);
    }

    public Expression ge(byte b) {
        return binaryOperate(b, 14, false);
    }

    public Expression gt(int i) {
        return binaryOperate(i, 13, false);
    }

    public Expression in(double... dArr) {
        return in(dArr, false);
    }

    public Expression is(byte b) {
        return binaryOperate(b, 17, false);
    }

    public Expression isNot(byte b) {
        return binaryOperate(b, 17, true);
    }

    public Expression le(byte b) {
        return binaryOperate(b, 12, false);
    }

    public Expression leftShift(long j) {
        return binaryOperate(j, 7, false);
    }

    public Expression lt(int i) {
        return binaryOperate(i, 11, false);
    }

    public Expression minus(float f) {
        return binaryOperate(f, 6, false);
    }

    public Expression mod(float f) {
        return binaryOperate(f, 4, false);
    }

    public Expression multiply(float f) {
        return binaryOperate(f, 2, false);
    }

    public Expression notEq(byte b) {
        return binaryOperate(b, 16, false);
    }

    public Expression notIn(String... strArr) {
        return in(strArr, true);
    }

    public Expression rightShift(short s) {
        return binaryOperate(s, 8, false);
    }

    public Expression add(double d) {
        return binaryOperate(d, 5, false);
    }

    public Expression bitAnd(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 9, false);
    }

    public Expression bitOr(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 10, false);
    }

    public Expression concat(double d) {
        return binaryOperate(d, 1, false);
    }

    public Expression divide(long j) {
        return binaryOperate(j, 3, false);
    }

    public Expression eq(float f) {
        return binaryOperate(f, 15, false);
    }

    public Expression ge(float f) {
        return binaryOperate(f, 14, false);
    }

    public Expression gt(float f) {
        return binaryOperate(f, 13, false);
    }

    public Expression in(StatementSelect statementSelect) {
        return in(statementSelect, false);
    }

    public Expression is(float f) {
        return binaryOperate(f, 17, false);
    }

    public Expression isNot(float f) {
        return binaryOperate(f, 17, true);
    }

    public Expression le(float f) {
        return binaryOperate(f, 12, false);
    }

    public Expression leftShift(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 7, false);
    }

    public Expression lt(double d) {
        return binaryOperate(d, 11, false);
    }

    public Expression minus(long j) {
        return binaryOperate(j, 6, false);
    }

    public Expression mod(double d) {
        return binaryOperate(d, 4, false);
    }

    public Expression multiply(double d) {
        return binaryOperate(d, 2, false);
    }

    public Expression notEq(float f) {
        return binaryOperate(f, 16, false);
    }

    public Expression notIn(Value... valueArr) {
        return in((Object[]) valueArr, true);
    }

    public Expression rightShift(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 8, false);
    }

    public Expression add(long j) {
        return binaryOperate(j, 5, false);
    }

    public Expression concat(long j) {
        return binaryOperate(j, 1, false);
    }

    public Expression divide(double d) {
        return binaryOperate(d, 3, false);
    }

    public Expression eq(double d) {
        return binaryOperate(d, 15, false);
    }

    public Expression ge(double d) {
        return binaryOperate(d, 14, false);
    }

    public Expression gt(double d) {
        return binaryOperate(d, 13, false);
    }

    public Expression in(String... strArr) {
        return in(strArr, false);
    }

    public Expression is(double d) {
        return binaryOperate(d, 17, false);
    }

    public Expression isNot(double d) {
        return binaryOperate(d, 17, true);
    }

    public Expression le(double d) {
        return binaryOperate(d, 12, false);
    }

    public Expression lt(String str) {
        return binaryOperate(str, 11, false);
    }

    public Expression minus(double d) {
        return binaryOperate(d, 6, false);
    }

    public Expression mod(long j) {
        return binaryOperate(j, 4, false);
    }

    public Expression multiply(long j) {
        return binaryOperate(j, 2, false);
    }

    public Expression notEq(double d) {
        return binaryOperate(d, 16, false);
    }

    public Expression notIn(Double[] dArr) {
        return in((Object[]) dArr, true);
    }

    public Expression add(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 5, false);
    }

    public Expression concat(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 1, false);
    }

    public Expression divide(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 3, false);
    }

    public Expression eq(String str) {
        return binaryOperate(str, 15, false);
    }

    public Expression ge(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 14, false);
    }

    public Expression gt(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 13, false);
    }

    public Expression in(long... jArr) {
        return in(jArr, false);
    }

    public Expression is(boolean z) {
        return binaryOperate(z, 17, false);
    }

    public Expression isNot(boolean z) {
        return binaryOperate(z, 17, true);
    }

    public Expression le(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 12, false);
    }

    public Expression lt(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 11, false);
    }

    public Expression minus(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 6, false);
    }

    public Expression mod(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 4, false);
    }

    public Expression multiply(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 2, false);
    }

    public Expression notEq(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 16, false);
    }

    public Expression notIn(Long[] lArr) {
        return in((Object[]) lArr, true);
    }

    public Expression concat(String str) {
        return binaryOperate(str, 1, false);
    }

    public Expression eq(boolean z) {
        return binaryOperate(z, 15, false);
    }

    public Expression ge(String str) {
        return binaryOperate(str, 14, false);
    }

    public Expression gt(String str) {
        return binaryOperate(str, 13, false);
    }

    public Expression is(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 17, false);
    }

    public Expression isNot(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 17, true);
    }

    public Expression le(String str) {
        return binaryOperate(str, 12, false);
    }

    public Expression notEq(boolean z) {
        return binaryOperate(z, 16, false);
    }

    public Expression notIn(Float[] fArr) {
        double[] dArr = new double[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            dArr[i] = fArr[i].floatValue();
        }
        return in(dArr, true);
    }

    public Expression eq(ExpressionConvertible expressionConvertible) {
        return binaryOperate(expressionConvertible, 15, false);
    }

    public Expression is(String str) {
        return binaryOperate(str, 17, false);
    }

    public Expression isNot(String str) {
        return binaryOperate(str, 17, true);
    }

    public Expression notEq(String str) {
        return binaryOperate(str, 16, false);
    }

    public Expression notIn(Integer[] numArr) {
        long[] jArr = new long[numArr.length];
        for (int i = 0; i < numArr.length; i++) {
            jArr[i] = numArr[i].intValue();
        }
        return in(jArr, true);
    }

    public Expression substr(int i, int i2) {
        Expression expressionFunction = Expression.function("SUBSTR");
        expressionFunction.argument(this);
        expressionFunction.argument(i);
        expressionFunction.argument(i2);
        return expressionFunction;
    }

    private Expression inFunction(String str, boolean z) {
        return createExpression(inFunction(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), str, z));
    }

    private Expression inTable(String str, boolean z) {
        return createExpression(inTable(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), str, z));
    }

    public Expression between(double d, double d2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, 5, 0L, d2, null, false));
    }

    public Expression notBetween(double d, double d2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, 5, 0L, d2, null, true));
    }

    public Expression substr(short s, short s2) {
        Expression expressionFunction = Expression.function("SUBSTR");
        expressionFunction.argument(this);
        expressionFunction.argument(s);
        expressionFunction.argument(s2);
        return expressionFunction;
    }

    public Expression between(double d, ExpressionConvertible expressionConvertible) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, false));
    }

    public Expression notBetween(double d, ExpressionConvertible expressionConvertible) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, true));
    }

    public Expression substr(long j, long j2) {
        Expression expressionFunction = Expression.function("SUBSTR");
        expressionFunction.argument(this);
        expressionFunction.argument(j);
        expressionFunction.argument(j2);
        return expressionFunction;
    }

    public Expression between(long j, ExpressionConvertible expressionConvertible) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, false));
    }

    public Expression notBetween(long j, ExpressionConvertible expressionConvertible) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, true));
    }

    public Expression between(ExpressionConvertible expressionConvertible, double d) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, 5, 0L, d, null, false));
    }

    public Expression notBetween(ExpressionConvertible expressionConvertible, double d) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, 5, 0L, d, null, true));
    }

    public Expression between(String str, ExpressionConvertible expressionConvertible) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, false));
    }

    public Expression notBetween(String str, ExpressionConvertible expressionConvertible) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, true));
    }

    private Expression in(StatementSelect statementSelect, boolean z) {
        return createExpression(inSelect(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), CppObject.get((CppObject) statementSelect), z));
    }

    public Expression between(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2), 0.0d, null, false));
    }

    public Expression notBetween(ExpressionConvertible expressionConvertible, ExpressionConvertible expressionConvertible2) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, Identifier.getCppType(expressionConvertible2), CppObject.get(expressionConvertible2), 0.0d, null, true));
    }

    public Expression between(ExpressionConvertible expressionConvertible, long j) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, 3, j, 0.0d, null, false));
    }

    public Expression notBetween(ExpressionConvertible expressionConvertible, long j) {
        return createExpression(betweenOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, 3, j, 0.0d, null, true));
    }

    private Expression binaryOperate(boolean z, int i, boolean z2) {
        long j;
        int cppType = Identifier.getCppType((Identifier) this);
        long j2 = CppObject.get((CppObject) this);
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        return createExpression(binaryOperate(cppType, j2, 2, j, 0.0d, null, i, z2));
    }

    private Expression binaryOperate(ExpressionConvertible expressionConvertible, int i, boolean z) {
        return createExpression(binaryOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null, i, z));
    }

    private Expression binaryOperate(String str, int i, boolean z) {
        return createExpression(binaryOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 6, 0L, 0.0d, str, i, z));
    }

    private Expression binaryOperate(long j, int i, boolean z) {
        return createExpression(binaryOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 3, j, 0.0d, null, i, z));
    }

    private Expression binaryOperate(double d, int i, boolean z) {
        return createExpression(binaryOperate(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), 5, 0L, d, null, i, z));
    }

    private Expression in(int i, long[] jArr, boolean z) {
        return createExpression(in(Identifier.getCppType((Identifier) this), CppObject.get((CppObject) this), i, jArr, null, null, z));
    }
}
