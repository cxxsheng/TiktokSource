package com.huawei.hms.support.api.safetydetect.p017default;

import com.GlobalProxyLancet;
import com.huawei.hms.core.aidl.annotation.Packed;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class x extends e {

    @Packed
    public String a;

    @Packed
    public String b;

    @Packed
    public String c;

    @Packed
    public String d;

    @Packed
    public String[] e;

    @Packed
    public String f;

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("nonce", this.a);
            jSONObject.put("appId", this.b);
            jSONObject.put("alg", this.f);
            jSONObject.put("packageName", this.c);
            jSONObject.put("apkDigestSha256", this.d);
            JSONArray jSONArray = new JSONArray();
            String[] strArr = this.e;
            if (strArr != null) {
                for (String str : strArr) {
                    jSONArray.put(str);
                }
            }
            jSONObject.put("apkCertificateDigestSha256", jSONArray);
        } catch (JSONException unused) {
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public void a(String str) {
        this.f = str;
    }

    public void a(String[] strArr) {
        this.e = strArr == null ? null : (String[]) strArr.clone();
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.b = str;
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(String str) {
        this.c = str;
    }
}
