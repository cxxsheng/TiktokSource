package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c extends a {
    public c(Context context, boolean z) {
        this.e = z;
        if (a("grs_sdk_global_route_config.json", context) == 0) {
            this.d = true;
        }
    }

    private List<com.huawei.hms.framework.network.grs.local.model.b> a(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            ArrayList arrayList = new ArrayList(16);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                com.huawei.hms.framework.network.grs.local.model.b bVar = new com.huawei.hms.framework.network.grs.local.model.b();
                bVar.b(next);
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, next);
                bVar.c(JSONObjectProtectorUtils.getString(jSONObject2, "name"));
                bVar.a(JSONObjectProtectorUtils.getString(jSONObject2, MiPushMessage.KEY_DESC));
                if (jSONObject2.has("countriesOrAreas")) {
                    jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "countriesOrAreas");
                } else if (jSONObject2.has("countries")) {
                    jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "countries");
                } else {
                    Logger.w("LocalManagerV1", "current country or area group has not config countries or areas.");
                    jSONArray = null;
                }
                HashSet hashSet = new HashSet(16);
                if (jSONArray == null || jSONArray.length() == 0) {
                    return new ArrayList();
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add(jSONArray.get(i));
                }
                bVar.a(hashSet);
                arrayList.add(bVar);
            }
            return arrayList;
        } catch (JSONException e) {
            Logger.w("LocalManagerV1", "parse countryGroups failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return new ArrayList();
        }
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int a(String str) {
        this.a = new com.huawei.hms.framework.network.grs.local.model.a();
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "application");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "name");
            long j = JSONObjectProtectorUtils.getLong(jSONObject, "cacheControl");
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "services");
            this.a.b(string);
            this.a.a(j);
            if (jSONArray != null) {
                if (jSONArray.length() != 0) {
                    return 0;
                }
            }
            return -1;
        } catch (JSONException e) {
            Logger.w("LocalManagerV1", "parse appbean failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return -1;
        }
    }

    public List<com.huawei.hms.framework.network.grs.local.model.b> a(JSONArray jSONArray, JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? new ArrayList() : a(jSONObject);
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int b(String str) {
        JSONObject jSONObject;
        this.b = new ArrayList(16);
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("countryOrAreaGroups")) {
                jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "countryOrAreaGroups");
            } else {
                if (!jSONObject2.has("countryGroups")) {
                    Logger.e("LocalManagerV1", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                    return -1;
                }
                jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "countryGroups");
            }
            if (jSONObject != null) {
                if (jSONObject.length() != 0) {
                    this.b.addAll(a(jSONObject));
                }
                return 0;
            }
            return -1;
        } catch (JSONException e) {
            Logger.w("LocalManagerV1", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4 A[Catch: JSONException -> 0x0106, TryCatch #0 {JSONException -> 0x0106, blocks: (B:3:0x000a, B:4:0x001c, B:6:0x0022, B:8:0x003a, B:10:0x0043, B:11:0x005b, B:13:0x0061, B:15:0x0072, B:16:0x0076, B:17:0x008a, B:19:0x0090, B:21:0x00a0, B:23:0x00a6, B:24:0x00ae, B:25:0x00bb, B:27:0x00c1, B:28:0x00c6, B:30:0x00ce, B:32:0x00d5, B:33:0x00d9, B:34:0x00dd, B:36:0x00e4, B:37:0x00eb, B:38:0x00f2, B:40:0x00f8, B:41:0x00fd), top: B:47:0x000a }] */
    @Override // com.huawei.hms.framework.network.grs.f.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int e(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.f.c.e(java.lang.String):int");
    }
}
