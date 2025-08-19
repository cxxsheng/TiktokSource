package com.cmic.sso.sdk.c.c;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.cmic.sso.sdk.c.b.e;
import com.cmic.sso.sdk.e.p;

/* loaded from: classes41.dex */
public class b extends c {
    public final e b;
    public boolean c;

    public void a(com.cmic.sso.sdk.a aVar) {
        String[] strArrA;
        com.cmic.sso.sdk.c.b.a aVarC = this.b.c();
        aVarC.u(aVar.b("socketip"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("socket socketip = ");
        sb.append(aVar.b("socketip"));
        com.cmic.sso.sdk.e.c.b("GetPrePhonescripParam", StringBuilderCache.release(sb));
        if (!this.c) {
            if (!aVar.b("isCloseIpv4", false)) {
                strArrA = p.a(true);
                aVarC.q(strArrA[0]);
            } else {
                strArrA = null;
            }
            if (!aVar.b("isCloseIpv6", false)) {
                if (strArrA == null) {
                    strArrA = p.a(true);
                }
                aVarC.r(strArrA[1]);
            }
            this.c = true;
        }
        aVarC.n(aVarC.v(aVar.b("appkey")));
        this.b.a(aVarC);
        this.b.a(true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.b.b());
    }

    public b(String str, e eVar, String str2, String str3) {
        super(str, eVar, str2, str3);
        this.b = eVar;
    }
}
