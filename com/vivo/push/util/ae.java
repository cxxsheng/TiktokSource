package com.vivo.push.util;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes37.dex */
public final class ae implements e {
    public static final HashMap<String, Integer> a = new HashMap<>();
    public static final HashMap<String, Long> b = new HashMap<>();
    public static final HashMap<String, String> c = new HashMap<>();
    public static ae d;
    public Context e;
    public e f;
    public boolean g;

    public final void a() {
        ad adVar = new ad();
        if (!adVar.a(this.e)) {
            return;
        }
        adVar.a();
        t.d("SystemCache", "sp cache is cleared");
    }

    public static synchronized ae b(Context context) {
        if (d == null) {
            d = new ae(context.getApplicationContext());
        }
        return d;
    }

    @Override // com.vivo.push.util.e
    public final boolean a(Context context) {
        ab abVar = new ab();
        this.f = abVar;
        boolean zA = abVar.a(context);
        if (!zA) {
            ad adVar = new ad();
            this.f = adVar;
            zA = adVar.a(context);
            if (!zA) {
                this.f = null;
            }
        }
        return zA;
    }

    public ae(Context context) {
        this.e = context;
        this.g = a(context);
        t.d("SystemCache", "init status is " + this.g + ";  curCache is " + this.f);
    }

    @Override // com.vivo.push.util.e
    public final String a(String str, String str2) {
        e eVar;
        String str3 = c.get(str);
        if (str3 == null && (eVar = this.f) != null) {
            return eVar.a(str, str2);
        }
        return str3;
    }
}
