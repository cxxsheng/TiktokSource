package com.tencent.wcdb.winq;

/* loaded from: classes37.dex */
public class Schema extends Identifier {
    public static final Schema main = new Schema(createMainCppObj());
    public static final Schema temp = new Schema(createTempCppObj());

    public static native long createCppObj(String str);

    public static native long createMainCppObj();

    public static native long createTempCppObj();

    @Override // com.tencent.wcdb.winq.Identifier
    public int getType() {
        return 8;
    }

    public Schema(long j) {
        this.cppObj = j;
    }

    public Schema(String str) {
        this.cppObj = createCppObj(str);
    }
}
