package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class IndexedColumn extends Identifier implements IndexedColumnConvertible {
    public static native void collate(long j, String str);

    public static native long createCppObj(int i, long j, String str);

    public static native void order(long j, int i);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 18;
    }

    public IndexedColumn collate(String str) {
        collate(this.cppObj, str);
        return this;
    }

    public IndexedColumn(String str) {
        this.cppObj = createCppObj(6, 0L, str);
    }

    public IndexedColumn order(Order order) {
        order(this.cppObj, order.ordinal() + 1);
        return this;
    }

    public IndexedColumn(IndexedColumnConvertible indexedColumnConvertible) {
        this.cppObj = createCppObj(Identifier.getCppType(indexedColumnConvertible), CppObject.get(indexedColumnConvertible), null);
    }
}
