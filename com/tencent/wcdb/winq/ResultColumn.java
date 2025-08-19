package com.tencent.wcdb.winq;

import com.tencent.wcdb.base.CppObject;

/* loaded from: classes37.dex */
public class ResultColumn extends Identifier implements ResultColumnConvertible {
    public static native void configAlias(long j, String str);

    public static native long createCppObj(int i, long j, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 29;
    }

    public ResultColumn(long j) {
        this.cppObj = j;
    }

    public ResultColumn as(String str) {
        configAlias(this.cppObj, str);
        return this;
    }

    public ResultColumn(String str) {
        this.cppObj = createCppObj(6, 0L, str);
    }

    public ResultColumn(ResultColumnConvertible resultColumnConvertible) {
        this.cppObj = createCppObj(Identifier.getCppType(resultColumnConvertible), CppObject.get(resultColumnConvertible), null);
    }
}
