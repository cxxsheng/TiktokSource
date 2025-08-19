package com.loc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class ad {
    public static ad a;
    public static boolean b;
    public static boolean c;
    public Context d;

    public ad(Context context) {
        this.d = context;
    }

    public static ad a(Context context) {
        if (a == null) {
            synchronized (ad.class) {
                if (a == null) {
                    a = new ad(context);
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            if (b) {
                b = false;
                return;
            }
            b = true;
            ab abVar = new ab(this.d);
            new bp();
            bv bvVarA = bp.a(abVar);
            if (bvVarA != null) {
                byte[] bArr = bvVarA.a;
                ac.a(bArr, y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
                JSONObject jSONObject = new JSONObject(y.a(bArr));
                if (jSONObject.optBoolean("suc")) {
                    z.f(this.d, abVar.a);
                    z.g(this.d, abVar.b);
                    z.h(this.d, abVar.c);
                    z.i(this.d, abVar.d);
                    z.j(this.d, abVar.e);
                    z.k(this.d, abVar.f);
                    z.l(this.d, abVar.g);
                    z.b(this.d, abVar.i);
                    z.m(this.d, abVar.h);
                    z.a(this.d, SystemClock.elapsedRealtime());
                    String strOptString = jSONObject.optString("aaid", "");
                    String strOptString2 = jSONObject.optString("resetToken", "");
                    String strOptString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        z.c(this.d, strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        z.e(this.d, strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        z.d(this.d, strOptString3);
                    }
                }
            }
            b = false;
        } catch (Throwable unused) {
            b = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            if (c) {
                c = false;
                return;
            }
            c = true;
            ae aeVar = new ae(this.d);
            new bp();
            bv bvVarA = bp.a(aeVar);
            if (bvVarA != null) {
                byte[] bArr = bvVarA.a;
                ac.a(bArr, y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
                JSONObject jSONObject = new JSONObject(y.a(bArr));
                if (jSONObject.optBoolean("suc")) {
                    z.f(this.d, aeVar.a);
                    z.g(this.d, aeVar.b);
                    z.h(this.d, aeVar.c);
                    z.i(this.d, aeVar.d);
                    z.j(this.d, aeVar.e);
                    z.k(this.d, aeVar.f);
                    z.l(this.d, aeVar.g);
                    z.b(this.d, aeVar.i);
                    z.m(this.d, aeVar.h);
                    z.a(this.d, SystemClock.elapsedRealtime());
                    String strOptString = jSONObject.optString("aaid", "");
                    String strOptString2 = jSONObject.optString("resetToken", "");
                    String strOptString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        z.c(this.d, strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        z.e(this.d, strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        z.d(this.d, strOptString3);
                    }
                }
            }
            c = false;
        } catch (Throwable unused) {
            c = false;
        }
    }

    public final String a() {
        ct ctVarA;
        cu cuVar;
        String strC = "";
        try {
            if (aa.d) {
                strC = z.c(this.d);
                long jD = z.d(this.d);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (TextUtils.isEmpty(strC)) {
                    ctVarA = ct.a();
                    cuVar = new cu() { // from class: com.loc.ad.1
                        public CallbackRunnable _d_p;

                        @Override // com.loc.cu
                        public final void a() {
                            ad.this.b();
                        }
                    };
                } else if (jElapsedRealtime - jD > aa.b) {
                    ctVarA = ct.a();
                    cuVar = new cu() { // from class: com.loc.ad.2
                        public CallbackRunnable _d_p;

                        @Override // com.loc.cu
                        public final void a() {
                            ad.this.c();
                        }
                    };
                }
                ctVarA.b(cuVar);
                return strC;
            }
        } catch (Throwable unused) {
        }
        return strC;
    }
}
