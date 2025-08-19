package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class ColumnConstraint extends Identifier {
    public static native void configAutoIncrement(long j);

    public static native void configCheck(long j, long j2);

    public static native void configCollate(long j, String str);

    public static native void configConflictAction(long j, int i);

    public static native void configForeignKey(long j, long j2);

    public static native void configNotNull(long j);

    public static native void configOrder(long j, int i);

    public static native void configPrimaryKey(long j);

    public static native void configUnIndex(long j);

    public static native void configUnique(long j);

    public static native long createCppObject(String str);

    public static native void defaultTo(long j, int i, long j2, double d, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 10;
    }

    public ColumnConstraint defaultTo(double d) {
        defaultTo(this.cppObj, 5, 0L, d, null);
        return this;
    }

    public ColumnConstraint autoIncrement() {
        configAutoIncrement(this.cppObj);
        return this;
    }

    public ColumnConstraint notNull() {
        configNotNull(this.cppObj);
        return this;
    }

    public ColumnConstraint primaryKey() {
        configPrimaryKey(this.cppObj);
        return this;
    }

    public ColumnConstraint unIndex() {
        configUnIndex(this.cppObj);
        return this;
    }

    public ColumnConstraint unique() {
        configUnique(this.cppObj);
        return this;
    }

    public ColumnConstraint() {
        this.cppObj = createCppObject(null);
    }

    public ColumnConstraint collate(String str) {
        configCollate(this.cppObj, str);
        return this;
    }

    public ColumnConstraint(String str) {
        this.cppObj = createCppObject(str);
    }

    public ColumnConstraint check(Expression expression) {
        configCheck(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public ColumnConstraint conflict(ConflictAction conflictAction) {
        configConflictAction(this.cppObj, conflictAction.ordinal());
        return this;
    }

    public ColumnConstraint defaultTo(int i) {
        defaultTo(this.cppObj, 3, i, 0.0d, null);
        return this;
    }

    public ColumnConstraint foreignKey(ForeignKey foreignKey) {
        configForeignKey(this.cppObj, CppObject.get((CppObject) foreignKey));
        return this;
    }

    public ColumnConstraint order(Order order) {
        configOrder(this.cppObj, order.ordinal() + 1);
        return this;
    }

    public ColumnConstraint defaultTo(byte b) {
        defaultTo(this.cppObj, 3, b, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(short s) {
        defaultTo(this.cppObj, 3, s, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(boolean z) {
        long j;
        long j2 = this.cppObj;
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        defaultTo(j2, 2, j, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(String str) {
        if (str != null) {
            defaultTo(this.cppObj, 6, 0L, 0.0d, str);
            return this;
        }
        defaultTo(this.cppObj, 1, 0L, 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(ExpressionConvertible expressionConvertible) {
        defaultTo(this.cppObj, Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible), 0.0d, null);
        return this;
    }

    public ColumnConstraint defaultTo(float f) {
        defaultTo(this.cppObj, 5, 0L, f, null);
        return this;
    }

    public ColumnConstraint defaultTo(long j) {
        defaultTo(this.cppObj, 3, j, 0.0d, null);
        return this;
    }
}
