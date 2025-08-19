package com.umeng.ut.b.b;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {
    public int a = -1;

    public static boolean a(int i) {
        return i >= 0 && i != 10012;
    }

    public static b a(String str) {
        JSONObject jSONObject;
        b bVar = new b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                bVar.a = JSONObjectProtectorUtils.getInt(jSONObject2, "code");
            }
            if (jSONObject2.has("data") && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data")) != null && jSONObject.has("id") && jSONObject.has("d_ts")) {
                d.a(com.umeng.ut.a.a.a().b()).a(JSONObjectProtectorUtils.getString(jSONObject, "id"), JSONObjectProtectorUtils.getLong(jSONObject, "d_ts"));
                return bVar;
            }
        } catch (Throwable th) {
            th.toString();
        }
        return bVar;
    }
}
