package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class ColumnDef extends Identifier {
    public static native void constraint(long j, long j2);

    public static native long createCppObj(int i, long j, String str, int i2);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 9;
    }

    public ColumnDef makeDefaultTo(double d) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(d);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeNotIndexed() {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.unIndex();
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeNotNull() {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.notNull();
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeUnique() {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.unique();
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makePrimary() {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.primaryKey();
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef(String str) {
        this.cppObj = createCppObj(6, 0L, str, 0);
    }

    public ColumnDef constraint(ColumnConstraint columnConstraint) {
        constraint(this.cppObj, CppObject.get((CppObject) columnConstraint));
        return this;
    }

    public ColumnDef makeDefaultTo(String str) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(str);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeForeignKey(ForeignKey foreignKey) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.foreignKey(foreignKey);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makePrimary(boolean z) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.primaryKey();
        columnConstraint.autoIncrement();
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeDefaultTo(float f) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(f);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef(Column column) {
        this.cppObj = createCppObj(Identifier.getCppType((Identifier) column), CppObject.get((CppObject) column), null, 0);
    }

    public ColumnDef makeDefaultTo(ExpressionConvertible expressionConvertible) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(expressionConvertible);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeDefaultTo(short s) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(s);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeDefaultTo(int i) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(i);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeDefaultTo(byte b) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(b);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeDefaultTo(boolean z) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(z);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef makeDefaultTo(long j) {
        ColumnConstraint columnConstraint = new ColumnConstraint();
        columnConstraint.defaultTo(j);
        constraint(columnConstraint);
        return this;
    }

    public ColumnDef(Column column, ColumnType columnType) {
        this.cppObj = createCppObj(Identifier.getCppType((Identifier) column), CppObject.get((CppObject) column), null, columnType.ordinal());
    }

    public ColumnDef(String str, ColumnType columnType) {
        this.cppObj = createCppObj(6, 0L, str, columnType.ordinal());
    }
}
