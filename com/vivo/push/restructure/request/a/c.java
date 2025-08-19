package com.vivo.push.restructure.request.a;

import com.GlobalProxyLancet;
import com.vivo.push.restructure.request.a.a.b;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class c implements com.vivo.push.restructure.request.a.a.b {
    public static final b.a<c> a = new d();
    public String b;
    public int c;
    public long d;
    public int e;

    @Override // com.vivo.push.restructure.request.a.a.b
    public final void a(com.vivo.push.restructure.request.a.a.a aVar) {
        aVar.a(this.b);
        aVar.a(this.c);
        aVar.a(this.d);
        aVar.a(this.e);
    }

    public c(com.vivo.push.restructure.request.a.a.a aVar) {
        try {
            this.b = aVar.c();
            this.c = aVar.a();
            this.d = aVar.b();
            this.e = aVar.a();
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public c(int i, int i2) {
        this.b = com.vivo.push.restructure.a.a().b().getPackageName();
        this.c = i;
        this.d = 354L;
        this.e = i2;
    }
}
