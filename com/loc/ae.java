package com.loc;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ae extends ag {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public byte[] j;

    public ae(Context context) {
        super(context);
    }

    @Override // com.loc.bu
    public final byte[] d() {
        byte[] bArr = this.j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "remap");
            jSONObject.put(Constants.PACKAGE_NAME, m.c(this.k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", "Android");
            jSONObject.put("sdk_version", "4.3.13");
            String strA = ac.a();
            this.a = strA;
            jSONObject.put("t1", strA);
            jSONObject.put("old_t1", z.g(this.k));
            String strB = ac.b();
            this.b = strB;
            jSONObject.put("t2", strB);
            jSONObject.put("old_t2", z.h(this.k));
            String strC = ac.c();
            this.c = strC;
            jSONObject.put("t3", strC);
            jSONObject.put("old_t3", z.i(this.k));
            String strD = ac.d();
            this.d = strD;
            jSONObject.put("s1", strD);
            jSONObject.put("old_s1", z.j(this.k));
            String strE = ac.e();
            this.e = strE;
            jSONObject.put("s2", strE);
            jSONObject.put("old_s2", z.k(this.k));
            String strF = ac.f();
            this.f = strF;
            jSONObject.put("s3", strF);
            jSONObject.put("old_s3", z.l(this.k));
            String strG = ac.g();
            this.g = strG;
            jSONObject.put("s4", strG);
            jSONObject.put("old_s4", z.m(this.k));
            jSONObject.put(UserBox.TYPE, ac.a(this.k));
            jSONObject.put("android_id", p.g());
            jSONObject.put("hostname", ac.h());
            String strT = p.t(this.k);
            this.h = strT;
            jSONObject.put("gaid", strT);
            jSONObject.put("old_gaid", z.n(this.k));
            String strE2 = p.e(this.k);
            this.i = strE2;
            jSONObject.put("oaid", strE2);
            jSONObject.put("old_oaid", z.b(this.k));
            jSONObject.put("aaid", z.c(this.k));
            jSONObject.put("resetToken", z.f(this.k));
            jSONObject.put("uabc", z.e(this.k));
            byte[] bArrD = y.d(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("utf-8"));
            ac.a(bArrD, y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
            this.j = bArrD;
        } catch (Throwable unused) {
        }
        return this.j;
    }
}
