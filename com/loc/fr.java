package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes41.dex */
public final class fr extends bq {
    public Map<String, String> d;
    public String e;
    public String f;
    public byte[] g;
    public byte[] h;
    public boolean i;
    public String j;
    public Map<String, String> k;
    public boolean p;
    public String q;

    public fr(Context context, x xVar) {
        super(context, xVar);
        this.q = "";
        this.e = "";
        this.f = "";
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        return this.d;
    }

    public final void a(Map<String, String> map) {
        this.k = map;
    }

    @Override // com.loc.bq
    public final byte[] a_() {
        return this.g;
    }

    @Override // com.loc.bu
    public final String b() {
        return this.e;
    }

    public final void b(String str) {
        this.j = str;
    }

    public final void b(Map<String, String> map) {
        this.d = map;
    }

    public final void b(boolean z) {
        this.i = z;
    }

    public final void b(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            if (bArr != null) {
                try {
                    byteArrayOutputStream2.write(bq.a(bArr));
                    byteArrayOutputStream2.write(bArr);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                return;
                            } catch (IOException e) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                throw th2;
                            } catch (IOException e2) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            }
            this.h = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.loc.bq
    public final byte[] b_() {
        return this.h;
    }

    @Override // com.loc.s, com.loc.bu
    public final String c() {
        return this.f;
    }

    public final void c(String str) {
        this.e = str;
    }

    public final void c(boolean z) {
        this.p = z;
    }

    public final void c(byte[] bArr) {
        this.g = bArr;
    }

    @Override // com.loc.bu
    public final String c_() {
        return "loc";
    }

    public final void d(String str) {
        this.f = str;
    }

    @Override // com.loc.bq, com.loc.bu
    public final Map<String, String> e() {
        return this.k;
    }

    public final void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.q = "";
        } else {
            this.q = str;
        }
    }

    @Override // com.loc.bu
    public final String g() {
        return this.q;
    }

    @Override // com.loc.bq
    public final boolean i() {
        return this.i;
    }

    @Override // com.loc.bq
    public final String j() {
        return this.j;
    }

    @Override // com.loc.bq
    public final boolean k() {
        return this.p;
    }
}
