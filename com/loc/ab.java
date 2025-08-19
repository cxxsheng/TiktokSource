package com.loc;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ab extends ag {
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

    public ab(Context context) {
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
            jSONObject.put("method", "create");
            jSONObject.put(Constants.PACKAGE_NAME, m.c(this.k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", "Android");
            jSONObject.put("sdk_version", "4.3.13");
            String strA = ac.a();
            this.a = strA;
            jSONObject.put("t1", strA);
            String strB = ac.b();
            this.b = strB;
            jSONObject.put("t2", strB);
            String strC = ac.c();
            this.c = strC;
            jSONObject.put("t3", strC);
            String strD = ac.d();
            this.d = strD;
            jSONObject.put("s1", strD);
            String strE = ac.e();
            this.e = strE;
            jSONObject.put("s2", strE);
            String strF = ac.f();
            this.f = strF;
            jSONObject.put("s3", strF);
            String strG = ac.g();
            this.g = strG;
            jSONObject.put("s4", strG);
            jSONObject.put(UserBox.TYPE, ac.a(this.k));
            jSONObject.put("android_id", p.g());
            jSONObject.put("hostname", ac.h());
            String strT = p.t(this.k);
            this.h = strT;
            jSONObject.put("gaid", strT);
            String strE2 = p.e(this.k);
            this.i = strE2;
            jSONObject.put("oaid", strE2);
            byte[] bArrD = y.d(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("utf-8"));
            ac.a(bArrD, y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
            this.j = bArrD;
        } catch (Throwable unused) {
        }
        return this.j;
    }
}
