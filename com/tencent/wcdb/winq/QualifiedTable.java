package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class QualifiedTable extends Identifier {
    public static native void alias(long j, String str);

    public static native long createCppObj(String str);

    public static native void indexed(long j, String str);

    public static native void notIndexed(long j);

    public static native void schema(long j, int i, long j2, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 21;
    }

    public QualifiedTable notIndexed() {
        notIndexed(this.cppObj);
        return this;
    }

    public QualifiedTable as(String str) {
        alias(this.cppObj, str);
        return this;
    }

    public QualifiedTable indexed(String str) {
        indexed(this.cppObj, str);
        return this;
    }

    public QualifiedTable(String str) {
        this.cppObj = createCppObj(str);
    }

    public QualifiedTable of(String str) {
        schema(this.cppObj, 6, 0L, str);
        return this;
    }

    public QualifiedTable of(Schema schema) {
        schema(this.cppObj, Identifier.getCppType((Identifier) schema), CppObject.get((CppObject) schema), null);
        return this;
    }
}
