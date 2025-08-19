package com.huawei.hms.support.api.safetydetect.p017default;

import com.GlobalProxyLancet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b0 extends e {
    public static final String d = "b0";
    public String a;
    public String b;
    public int[] c;

    public b0(String str, String str2, int... iArr) {
        this.a = str;
        this.b = str2;
        this.c = iArr;
    }

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.a);
            jSONObject.put("appId", this.b);
            JSONArray jSONArray = new JSONArray();
            int[] iArr = this.c;
            if (iArr != null) {
                for (int i : iArr) {
                    jSONArray.put(i);
                }
            }
            jSONObject.put("threatTypes", jSONArray);
        } catch (JSONException unused) {
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
