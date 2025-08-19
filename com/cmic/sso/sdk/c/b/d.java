package com.cmic.sso.sdk.c.b;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class d extends g {
    public final String a;
    public final String b;
    public final String c;
    public String d = "authz";
    public String e;

    @Override // com.cmic.sso.sdk.c.b.g
    public String a_(String str) {
        return null;
    }

    @Override // com.cmic.sso.sdk.c.b.g
    public String a() {
        return this.a;
    }

    @Override // com.cmic.sso.sdk.c.b.g
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MicroConstants.Key.VERSION, this.b);
            jSONObject.put("data", this.c);
            jSONObject.put("userCapaid", this.e);
            jSONObject.put("funcType", this.d);
            return jSONObject;
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.e = str;
    }

    public d(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
