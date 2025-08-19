package com.tencent.wcdb.base;

import com.GlobalProxyLancet;

/* loaded from: classes37.dex */
public class CppObject implements CppObjectConvertible {
    public long cppObj;

    public static native void releaseCPPObject(long j);

    @Override // com.tencent.wcdb.base.CppObjectConvertible
    public CppObject asCppObject() {
        return this;
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("wcdb2");
    }

    public void finalize() throws Throwable {
        long j = this.cppObj;
        this.cppObj = 0L;
        if (j != 0) {
            releaseCPPObject(j);
        }
        super.finalize();
    }

    public static long get(CppObject cppObject) {
        if (cppObject == null) {
            return 0L;
        }
        return cppObject.cppObj;
    }

    public static long get(CppObjectConvertible cppObjectConvertible) {
        if (cppObjectConvertible == null) {
            return 0L;
        }
        return cppObjectConvertible.asCppObject().cppObj;
    }
}
