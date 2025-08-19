package com.cmic.sso.sdk.c.b;

import android.util.Base64;
import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class e extends g {
    public a a;
    public byte[] b;
    public String c;
    public byte[] d;
    public String e;
    public boolean f;

    @Override // com.cmic.sso.sdk.c.b.g
    public String a_(String str) {
        return null;
    }

    public a c() {
        return this.a;
    }

    @Override // com.cmic.sso.sdk.c.b.g
    public String a() {
        return this.a.a();
    }

    @Override // com.cmic.sso.sdk.c.b.g
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.f) {
            try {
                jSONObject.put("encrypted", this.c);
                jSONObject.put("encryptedIV", Base64.encodeToString(this.d, 0));
                jSONObject.put("reqdata", com.cmic.sso.sdk.e.a.a(this.b, this.a.toString(), this.d));
                jSONObject.put("securityreinforce", this.e);
                return jSONObject;
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void b(byte[] bArr) {
        this.d = bArr;
    }

    public void a(a aVar) {
        this.a = aVar;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public void a(byte[] bArr) {
        this.b = bArr;
    }
}
