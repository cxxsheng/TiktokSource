package com.huawei.secure.android.common.util;

/* loaded from: classes3.dex */
public class SecurityCommonException extends Exception {
    public String a;
    public String b;

    public String getMsgDes() {
        return this.b;
    }

    public String getRetCd() {
        return this.a;
    }

    public SecurityCommonException() {
    }

    public SecurityCommonException(Throwable th) {
        super(th);
    }

    public SecurityCommonException(String str) {
        super(str);
        this.b = str;
    }

    public SecurityCommonException(String str, Throwable th) {
        super(str, th);
    }

    public SecurityCommonException(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
