package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class OrderingTerm extends Identifier {
    public static native void collate(long j, String str);

    public static native long createCppObj(int i, long j);

    public static native void order(long j, int i);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 22;
    }

    public static OrderingTerm ascendingRowid() {
        return Column.rowId().order(Order.Asc);
    }

    public static OrderingTerm descendingRowid() {
        return Column.rowId().order(Order.Desc);
    }

    public OrderingTerm collate(String str) {
        collate(this.cppObj, str);
        return this;
    }

    public OrderingTerm order(Order order) {
        order(this.cppObj, order.ordinal() + 1);
        return this;
    }

    public OrderingTerm(ExpressionConvertible expressionConvertible) {
        this.cppObj = createCppObj(Identifier.getCppType(expressionConvertible), CppObject.get(expressionConvertible));
    }
}
