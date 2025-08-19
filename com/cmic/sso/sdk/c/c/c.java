package com.cmic.sso.sdk.c.c;

import android.net.Network;
import com.GlobalProxyLancet;
import com.cmic.sso.sdk.c.b.g;
import com.cmic.sso.sdk.e.e;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class c {
    public String a;
    public final String b;
    public final Map<String, String> c;
    public final String d;
    public boolean e;
    public final String f;
    public Network g;
    public long h;
    public final String i;
    public int j;
    public final g k;

    public String a() {
        return this.b;
    }

    public boolean b() {
        return this.e;
    }

    public Map<String, String> c() {
        return this.c;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.f;
    }

    public Network h() {
        return this.g;
    }

    public long i() {
        return this.h;
    }

    public g k() {
        return this.k;
    }

    public boolean j() {
        int i = this.j;
        this.j = i + 1;
        if (i < 2) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (e.a(this.f) && !this.b.contains("logReport") && !this.b.contains("uniConfig")) {
            return false;
        }
        return true;
    }

    private void l() {
        this.c.put("sdkVersion", "quick_login_android_9.5.5.1");
        this.c.put("Content-Type", "application/json");
        this.c.put("CMCC-EncryptType", "STD");
        this.c.put("traceId", this.f);
        this.c.put("appid", this.i);
        this.c.put("connection", "Keep-Alive");
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void a(Network network) {
        this.g = network;
    }

    public void a(long j) {
        this.h = j;
    }

    public void a(String str, String str2) {
        this.c.put(str, str2);
    }

    public c(String str, g gVar, String str2, String str3) {
        this(str, null, gVar, str2, str3);
    }

    public c(String str, Map<String, String> map, g gVar, String str2, String str3) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.b = str;
        this.k = gVar;
        this.c = map == null ? new HashMap<>() : map;
        if (gVar == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(gVar.b());
        }
        this.a = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.d = str2;
        this.f = str3;
        this.i = gVar != null ? gVar.a() : "";
        l();
    }
}
