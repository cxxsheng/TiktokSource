package com.taobao.accs.utl;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f {

    public static class a {
        public JSONObject a = new JSONObject();

        public JSONObject a() {
            return this.a;
        }

        public a a(String str, String str2) throws JSONException {
            if (str2 != null && str != null) {
                try {
                    this.a.put(str, str2);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        public a a(String str, Long l) throws JSONException {
            if (l == null) {
                return this;
            }
            try {
                this.a.put(str, l);
            } catch (JSONException unused) {
            }
            return this;
        }

        public a a(String str, Integer num) throws JSONException {
            if (num == null) {
                return this;
            }
            try {
                this.a.put(str, num);
            } catch (JSONException unused) {
            }
            return this;
        }
    }

    public static String a(JSONObject jSONObject, String str, String str2) {
        if (jSONObject != null && jSONObject.has(str)) {
            return JSONObjectProtectorUtils.getString(jSONObject, str);
        }
        return str2;
    }
}
