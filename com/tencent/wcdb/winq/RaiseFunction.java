package com.tencent.wcdb.winq;

/* loaded from: classes37.dex */
public class RaiseFunction extends Identifier implements ExpressionConvertible, ResultColumnConvertible {
    public static native long createCppObj();

    public static native void setAction(long j, int i, String str);

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 15;
    }

    public RaiseFunction ignore() {
        setAction(this.cppObj, 0, null);
        return this;
    }

    public RaiseFunction() {
        this.cppObj = createCppObj();
    }

    public RaiseFunction abort(String str) {
        setAction(this.cppObj, 2, str);
        return this;
    }

    public RaiseFunction fail(String str) {
        setAction(this.cppObj, 3, str);
        return this;
    }

    public RaiseFunction rollback(String str) {
        setAction(this.cppObj, 1, str);
        return this;
    }
}
