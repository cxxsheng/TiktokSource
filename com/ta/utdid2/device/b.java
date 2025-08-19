package com.ta.utdid2.device;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ta.a.b.e;
import com.ta.a.c.g;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {
    public int d = -1;

    public static boolean a(int i) {
        return i >= 0 && i != 10012;
    }

    public static b a(String str) {
        JSONObject jSONObject;
        b bVar = new b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                bVar.d = JSONObjectProtectorUtils.getInt(jSONObject2, "code");
            }
            if (jSONObject2.has("data") && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data")) != null && jSONObject.has("utdid")) {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "utdid");
                if (c.m1046c(string)) {
                    e.a(string);
                }
            }
            g.m1044a("BizResponse", MiPushMessage.KEY_CONTENT, str);
            return bVar;
        } catch (JSONException e) {
            g.m1044a("", e.toString());
            return bVar;
        }
    }
}
