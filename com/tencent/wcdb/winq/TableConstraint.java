package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class TableConstraint extends Identifier {
    public static native void configCheckExpression(long j, long j2);

    public static native void configConfliction(long j, int i);

    public static native void configForeignKey(long j, int i, long[] jArr, String[] strArr, long j2);

    public static native void configIndexedColumn(long j, int i, long[] jArr, String[] strArr);

    public static native void configPrimaryKey(long j);

    public static native void configUnique(long j);

    public static native long createCppObj(String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 19;
    }

    public TableConstraint primaryKey() {
        configPrimaryKey(this.cppObj);
        return this;
    }

    public TableConstraint unique() {
        configUnique(this.cppObj);
        return this;
    }

    public TableConstraint() {
        this.cppObj = createCppObj(null);
    }

    public TableConstraint indexedBy(String... strArr) {
        configIndexedColumn(this.cppObj, 6, null, strArr);
        return this;
    }

    public TableConstraint(String str) {
        this.cppObj = createCppObj(str);
    }

    public TableConstraint check(Expression expression) {
        configCheckExpression(this.cppObj, CppObject.get((CppObject) expression));
        return this;
    }

    public TableConstraint onConflict(ConflictAction conflictAction) {
        configConfliction(this.cppObj, conflictAction.ordinal());
        return this;
    }

    public TableConstraint indexedBy(IndexedColumnConvertible... indexedColumnConvertibleArr) {
        if (indexedColumnConvertibleArr.length == 0) {
            return this;
        }
        long[] jArr = new long[indexedColumnConvertibleArr.length];
        for (int i = 0; i < indexedColumnConvertibleArr.length; i++) {
            jArr[i] = CppObject.get(indexedColumnConvertibleArr[i]);
        }
        configIndexedColumn(this.cppObj, Identifier.getCppType(indexedColumnConvertibleArr[0]), jArr, null);
        return this;
    }

    public TableConstraint foreignKey(ForeignKey foreignKey, String... strArr) {
        configForeignKey(this.cppObj, 6, null, strArr, CppObject.get((CppObject) foreignKey));
        return this;
    }

    public TableConstraint foreignKey(ForeignKey foreignKey, Column... columnArr) {
        long[] jArr = new long[columnArr.length];
        for (int i = 0; i < columnArr.length; i++) {
            jArr[i] = CppObject.get((CppObject) columnArr[i]);
        }
        configForeignKey(this.cppObj, 7, jArr, null, CppObject.get((CppObject) foreignKey));
        return this;
    }
}
