package com.loc;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public final class cg extends ck {
    public Context a;
    public String b;
    public bi e;
    public Object[] f;

    public cg(Context context, ck ckVar, bi biVar, String str, Object... objArr) {
        super(ckVar);
        this.a = context;
        this.b = str;
        this.e = biVar;
        this.f = objArr;
    }

    private String b() {
        try {
            return String.format(y.c(this.b), this.f);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            aw.b(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.loc.ck
    public final byte[] a(byte[] bArr) {
        String strA = y.a(bArr);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return y.a(O.C("{\"pinfo\":\"", y.a(this.e.b(y.a(b()))), "\",\"els\":[", strA, "]}"));
    }
}
