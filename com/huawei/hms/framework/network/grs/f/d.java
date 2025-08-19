package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d extends a {
    public d(Context context, String str, boolean z) {
        this.e = z;
        if (a(TextUtils.isEmpty(str) ? "grs_app_global_route_config.json" : str, context) == 0) {
            this.d = true;
        }
    }

    public d(boolean z, boolean z2) {
        this.e = z2;
        this.d = z;
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int a(String str) {
        this.a = new com.huawei.hms.framework.network.grs.local.model.a();
        try {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "applications"), 0);
            this.a.b(JSONObjectProtectorUtils.getString(jSONObject, "name"));
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "services");
            if (jSONArray == null || jSONArray.length() == 0) {
                return -1;
            }
            if (jSONObject.has("customservices")) {
                b(JSONObjectProtectorUtils.getJSONArray(jSONObject, "customservices"));
            }
            return 0;
        } catch (JSONException e) {
            Logger.w("LocalManagerV2", "parse appbean failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return -1;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int b(String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        this.b = new ArrayList(16);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("countryOrAreaGroups")) {
                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "countryOrAreaGroups");
            } else {
                if (!jSONObject.has("countryGroups")) {
                    Logger.e("LocalManagerV2", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                    return -1;
                }
                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "countryGroups");
            }
            if (jSONArray != null) {
                if (jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        com.huawei.hms.framework.network.grs.local.model.b bVar = new com.huawei.hms.framework.network.grs.local.model.b();
                        bVar.b(JSONObjectProtectorUtils.getString(jSONObject2, "id"));
                        bVar.c(JSONObjectProtectorUtils.getString(jSONObject2, "name"));
                        bVar.a(JSONObjectProtectorUtils.getString(jSONObject2, MiPushMessage.KEY_DESC));
                        if (jSONObject2.has("countriesOrAreas")) {
                            jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "countriesOrAreas");
                        } else if (jSONObject2.has("countries")) {
                            jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "countries");
                        } else {
                            Logger.w("LocalManagerV2", "current country or area group has not config countries or areas.");
                            jSONArray2 = null;
                        }
                        HashSet hashSet = new HashSet(16);
                        if (jSONArray2 == null || jSONArray2.length() == 0) {
                            return -1;
                        }
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            hashSet.add(jSONArray2.get(i2));
                        }
                        bVar.a(hashSet);
                        this.b.add(bVar);
                    }
                }
                return 0;
            }
            return -1;
        } catch (JSONException e) {
            Logger.w("LocalManagerV2", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return -1;
        }
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int e(String str) {
        return d(str);
    }
}
