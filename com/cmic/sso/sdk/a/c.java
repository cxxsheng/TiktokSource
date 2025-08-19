package com.cmic.sso.sdk.a;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.sso.sdk.a.b;
import com.cmic.sso.sdk.e.k;

/* loaded from: classes41.dex */
public class c implements b.a {
    public static c a;
    public a b;
    public a c;
    public b d;
    public Context e;

    private void c() {
        com.cmic.sso.sdk.e.c.b("UmcConfigManager", "delete localConfig");
        this.d.c();
    }

    public a a() {
        try {
            return this.b.clone();
        } catch (CloneNotSupportedException unused) {
            return this.c;
        }
    }

    private void b() {
        String strB = k.b("sdk_config_version", "");
        if (!TextUtils.isEmpty(strB) && "quick_login_android_9.5.5.1".equals(strB)) {
            b bVarA = b.a(false);
            this.d = bVarA;
            this.b = bVarA.b();
        } else {
            b bVarA2 = b.a(true);
            this.d = bVarA2;
            this.b = bVarA2.a();
            if (!TextUtils.isEmpty(strB)) {
                c();
            }
        }
        this.d.a(this);
        this.c = this.d.a();
    }

    @Override // com.cmic.sso.sdk.a.b.a
    public void a(a aVar) {
        this.b = aVar;
    }

    public void a(com.cmic.sso.sdk.a aVar) {
        this.d.a(aVar);
    }

    public c(Context context) {
        this.e = context;
        b();
    }

    public static c a(Context context) {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c(context);
                }
            }
        }
        return a;
    }
}
