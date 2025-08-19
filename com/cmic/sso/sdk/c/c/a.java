package com.cmic.sso.sdk.c.c;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.cmic.sso.sdk.b;
import com.cmic.sso.sdk.c.b.e;
import com.cmic.sso.sdk.c.b.f;
import com.cmic.sso.sdk.c.b.h;
import com.cmic.sso.sdk.e.i;
import com.cmic.sso.sdk.e.k;
import com.cmic.sso.sdk.e.m;
import com.cmic.sso.sdk.e.o;
import com.cmic.sso.sdk.e.q;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class a {
    public static a a;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void a(com.cmic.sso.sdk.a aVar, d dVar) {
        c cVar;
        String strA;
        int iC = aVar.c("networktype");
        h hVar = new h();
        hVar.b("1.0");
        hVar.c("quick_login_android_9.5.5.1");
        hVar.d(aVar.b("appid"));
        hVar.e(aVar.b("operatortype"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iC);
        sb.append("");
        hVar.f(StringBuilderCache.release(sb));
        hVar.g(m.a());
        hVar.h(m.b());
        hVar.i(m.c());
        hVar.j("0");
        hVar.k(UPnP.VERSION);
        hVar.l(q.b());
        hVar.m(o.a());
        hVar.o(aVar.b("apppackage"));
        hVar.p(aVar.b("appsign"));
        hVar.a(k.b("AID", ""));
        if (aVar.c("logintype") != 3 && !aVar.b("isRisk", false)) {
            hVar.x(aVar.b("userCapaid"));
            if (aVar.c("logintype") == 1) {
                hVar.x("200");
            } else {
                hVar.x("50");
            }
            hVar.s("authz");
        } else {
            hVar.s("pre");
        }
        q.a(aVar, "scripAndTokenForHttps");
        com.cmic.sso.sdk.a.a aVarB = aVar.b();
        if (!aVar.b("isCacheScrip", false) && !aVar.b("isGotScrip", false)) {
            e eVar = new e();
            eVar.a(aVar.a(b.a.a));
            eVar.b(aVar.a(b.a.b));
            eVar.a(hVar);
            eVar.a(false);
            aVar.a("isCloseIpv4", aVarB.h());
            aVar.a("isCloseIpv6", aVarB.i());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append(aVarB.b());
            sb2.append("/unisdk/rs/scripAndTokenForHttps");
            String strRelease = StringBuilderCache.release(sb2);
            if (aVar.b("use2048PublicKey", false)) {
                com.cmic.sso.sdk.e.c.a("BaseRequest", "使用2对应的编码");
                eVar.b("2");
                strA = i.a().b(aVar.a(b.a.a));
            } else {
                strA = i.a().a(aVar.a(b.a.a));
            }
            eVar.c(strA);
            cVar = new b(strRelease, eVar, "POST", aVar.b("traceId"));
            cVar.a("defendEOF", ProfileManager.VERSION);
            if (iC == 3) {
                cVar.a(true);
                aVar.a("doNetworkSwitch", true);
            } else {
                cVar.a(false);
                aVar.a("doNetworkSwitch", false);
            }
        } else {
            hVar.w(aVar.b("phonescrip"));
            hVar.n(hVar.v(aVar.b("appkey")));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("https://");
            sb3.append(aVarB.a());
            sb3.append("/unisdk/rs/scripAndTokenForHttps");
            cVar = new c(StringBuilderCache.release(sb3), hVar, "POST", aVar.b("traceId"));
            cVar.a("defendEOF", "0");
        }
        cVar.a("interfaceVersion", UPnP.VERSION);
        a(cVar, dVar, aVar);
    }

    private void a(final c cVar, final d dVar, final com.cmic.sso.sdk.a aVar) {
        com.cmic.sso.sdk.c.a.d dVar2 = new com.cmic.sso.sdk.c.a.d();
        com.cmic.sso.sdk.c.a.c cVar2 = new com.cmic.sso.sdk.c.a.c();
        com.cmic.sso.sdk.c.a.a aVar2 = new com.cmic.sso.sdk.c.a.a();
        dVar2.a(cVar2);
        cVar2.a(aVar2);
        cVar.a(SystemClock.elapsedRealtime());
        dVar2.a(cVar, new com.cmic.sso.sdk.c.d.c() { // from class: com.cmic.sso.sdk.c.c.a.1
            private void a() {
                if (!cVar.a().contains("uniConfig")) {
                    q.c(aVar, String.valueOf(SystemClock.elapsedRealtime() - cVar.i()));
                }
            }

            @Override // com.cmic.sso.sdk.c.d.c
            public void a(com.cmic.sso.sdk.c.d.b bVar) {
                String string;
                if (cVar.g()) {
                    try {
                        a();
                        JSONObject jSONObject = new JSONObject(bVar.c());
                        if (jSONObject.has("resultcode")) {
                            string = JSONObjectProtectorUtils.getString(jSONObject, "resultcode");
                        } else {
                            string = JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_RESULT_CODE);
                        }
                        q.b(aVar, string);
                        dVar.a(string, jSONObject.optString("desc"), jSONObject);
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        a(com.cmic.sso.sdk.c.d.a.a(102223));
                    }
                }
            }

            @Override // com.cmic.sso.sdk.c.d.c
            public void a(com.cmic.sso.sdk.c.d.a aVar3) {
                if (cVar.g()) {
                    a();
                    q.b(aVar, String.valueOf(aVar3.a()));
                    dVar.a(String.valueOf(aVar3.a()), aVar3.b(), com.cmic.sso.sdk.auth.c.a(String.valueOf(aVar3.a()), aVar3.b()));
                }
            }
        }, aVar);
    }

    public void a(JSONObject jSONObject, com.cmic.sso.sdk.a aVar, d dVar) {
        f fVar = new f();
        f.a aVar2 = new f.a();
        f.b bVar = new f.b();
        bVar.e(q.b());
        bVar.f(o.a());
        bVar.b("2.0");
        bVar.c(aVar.b("appid", ""));
        bVar.d(bVar.v(""));
        aVar2.a(jSONObject);
        fVar.a(aVar2);
        fVar.a(bVar);
        com.cmic.sso.sdk.a.a aVarB = aVar.b();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(aVarB.d());
        sb.append("/log/logReport");
        a(new c(StringBuilderCache.release(sb), fVar, "POST", aVar.b("traceId")), dVar, aVar);
    }

    public void a(boolean z, com.cmic.sso.sdk.a aVar, d dVar) {
        String str;
        com.cmic.sso.sdk.c.b.b bVar = new com.cmic.sso.sdk.c.b.b();
        bVar.b("1.0");
        bVar.c("Android");
        bVar.d(k.b("AID", ""));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        bVar.e(str);
        bVar.f("quick_login_android_9.5.5.1");
        bVar.g(aVar.b("appid"));
        bVar.h(bVar.v("iYm0HAnkxQtpvN44"));
        com.cmic.sso.sdk.a.a aVarB = aVar.b();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(aVarB.c());
        sb.append("/client/uniConfig");
        a(new c(StringBuilderCache.release(sb), bVar, "POST", aVar.b("traceId")), dVar, aVar);
    }
}
