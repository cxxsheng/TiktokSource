package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class Column extends ExpressionOperable implements IndexedColumnConvertible, ResultColumnConvertible {
    public static native long allColumn();

    public static native long configAlias(long j, String str);

    public static native long createCppObj(String str, long j);

    public static native long rowidColumn();

    public native long copy(long j);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 7;
    }

    public native void inTable(long j, String str);

    public native void ofSchema(long j, int i, long j2, String str);

    public Column() {
    }

    public static Column all() {
        Column column = new Column();
        column.cppObj = allColumn();
        return column;
    }

    public static Column rowId() {
        Column column = new Column();
        column.cppObj = rowidColumn();
        return column;
    }

    public ColumnDef asDef(ColumnType columnType) {
        return new ColumnDef(this, columnType);
    }

    public Column table(String str) {
        inTable(this.cppObj, str);
        return this;
    }

    public Column(String str) {
        this.cppObj = createCppObj(str, 0L);
    }

    public ResultColumn as(String str) {
        return new ResultColumn(configAlias(this.cppObj, str));
    }

    public Column of(Schema schema) {
        ofSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }

    public void ofSchema(Schema schema) {
        ofSchema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
    }

    public OrderingTerm order(Order order) {
        OrderingTerm orderingTerm = new OrderingTerm(this);
        orderingTerm.order(order);
        return orderingTerm;
    }

    public Column of(String str) {
        ofSchema(this.cppObj, 6, 0L, str);
        return this;
    }

    public void ofSchema(String str) {
        ofSchema(this.cppObj, 6, 0L, str);
    }

    public Column(String str, long j) {
        this.cppObj = createCppObj(str, j);
    }
}
