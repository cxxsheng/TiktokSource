package com.huawei.hms.framework.network.grs.g.j;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.g.k.d;
import com.huawei.hms.framework.network.grs.h.c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    public static d b;

    public static synchronized d a(Context context) {
        d dVar = b;
        if (dVar != null) {
            return dVar;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GrsApp.getInstance().getBrand("/"));
        sb.append("grs_sdk_server_config.json");
        String strA = c.a(StringBuilderCache.release(sb), context);
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(strA), "grs_server");
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "grs_base_url");
            if (jSONArray != null && jSONArray.length() > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.get(i).toString());
                }
            }
            d dVar2 = new d();
            b = dVar2;
            dVar2.a(arrayList);
            b.b(JSONObjectProtectorUtils.getString(jSONObject, "grs_query_endpoint_1.0"));
            b.a(JSONObjectProtectorUtils.getString(jSONObject, "grs_query_endpoint_2.0"));
            b.a(JSONObjectProtectorUtils.getInt(jSONObject, "grs_query_timeout"));
        } catch (JSONException e) {
            Logger.w("a", "getGrsServerBean catch JSONException: %s", StringUtils.anonymizeMessage(e.getMessage()));
        }
        return b;
    }
}
