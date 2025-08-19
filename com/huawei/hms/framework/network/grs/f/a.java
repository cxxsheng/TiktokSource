package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a {
    public com.huawei.hms.framework.network.grs.local.model.a a;
    public List<com.huawei.hms.framework.network.grs.local.model.b> b;
    public Map<String, String> c = new ConcurrentHashMap(16);
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public Set<String> g = new HashSet(16);

    private Map<String, String> a(List<com.huawei.hms.framework.network.grs.local.model.b> list, GrsBaseInfo grsBaseInfo, String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        concurrentHashMap.put("no_route_country", "no-country");
        for (com.huawei.hms.framework.network.grs.local.model.b bVar : list) {
            if (bVar.a().contains(grsBaseInfo.getIssueCountry())) {
                concurrentHashMap.put(grsBaseInfo.getIssueCountry(), bVar.b());
            }
            if (bVar.a().contains(grsBaseInfo.getRegCountry())) {
                concurrentHashMap.put(grsBaseInfo.getRegCountry(), bVar.b());
            }
            if (bVar.a().contains(grsBaseInfo.getSerCountry())) {
                concurrentHashMap.put(grsBaseInfo.getSerCountry(), bVar.b());
            }
            if (bVar.a().contains(str)) {
                Logger.v("AbstractLocalManager", "get countryGroupID from geoIp");
                concurrentHashMap.put(str, bVar.b());
            }
        }
        return concurrentHashMap;
    }

    private int b(String str, Context context) {
        if (f(com.huawei.hms.framework.network.grs.h.c.a(str, context)) != 0) {
            return -1;
        }
        Logger.i("AbstractLocalManager", "load APP_CONFIG_FILE success{%s}.", str);
        return 0;
    }

    private int f(String str) {
        int iB;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (this.e && (iB = b(str)) != 0) {
            return iB;
        }
        int iA = a(str);
        return iA != 0 ? iA : e(str);
    }

    private int g(String str) {
        List<com.huawei.hms.framework.network.grs.local.model.b> list;
        int iC;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return (!this.e || !((list = this.b) == null || list.isEmpty()) || (iC = c(str)) == 0) ? d(str) : iC;
    }

    public abstract int a(String str);

    public int a(String str, Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GrsApp.getInstance().getBrand("/"));
        sb.append(str);
        return b(StringBuilderCache.release(sb), context) != 0 ? -1 : 0;
    }

    public String a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z) {
        Map<String, String> mapA = a(context, aVar, grsBaseInfo, str, z);
        if (mapA != null) {
            return mapA.get(str2);
        }
        Logger.w("AbstractLocalManager", "addresses not found by routeby in local config{%s}", str);
        return null;
    }

    public List<com.huawei.hms.framework.network.grs.local.model.b> a(JSONArray jSONArray) {
        JSONArray jSONArray2;
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList(16);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                com.huawei.hms.framework.network.grs.local.model.b bVar = new com.huawei.hms.framework.network.grs.local.model.b();
                bVar.b(JSONObjectProtectorUtils.getString(jSONObject, "id"));
                bVar.c(JSONObjectProtectorUtils.getString(jSONObject, "name"));
                bVar.a(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_DESC));
                if (jSONObject.has("countriesOrAreas")) {
                    jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "countriesOrAreas");
                } else if (jSONObject.has("countries")) {
                    jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "countries");
                } else {
                    Logger.w("AbstractLocalManager", "current country or area group has not config countries or areas.");
                    jSONArray2 = null;
                }
                HashSet hashSet = new HashSet(16);
                if (jSONArray2 == null || jSONArray2.length() == 0) {
                    return new ArrayList();
                }
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    hashSet.add(jSONArray2.get(i2));
                }
                bVar.a(hashSet);
                arrayList.add(bVar);
            }
            return arrayList;
        } catch (JSONException e) {
            Logger.w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return new ArrayList();
        }
    }

    public Map<String, String> a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z) {
        com.huawei.hms.framework.network.grs.local.model.a aVar2 = this.a;
        if (aVar2 == null) {
            Logger.w("AbstractLocalManager", "application data is null.");
            return null;
        }
        com.huawei.hms.framework.network.grs.local.model.c cVarA = aVar2.a(str);
        if (cVarA == null) {
            Logger.w("AbstractLocalManager", "service not found in local config{%s}", str);
            return null;
        }
        String strB = e.b(context, aVar, cVarA.b(), grsBaseInfo, z);
        if (strB == null) {
            Logger.w("AbstractLocalManager", "country not found by routeby in local config{%s}", cVarA.b());
            return null;
        }
        List<com.huawei.hms.framework.network.grs.local.model.b> listA = cVarA.a();
        com.huawei.hms.framework.network.grs.local.model.d dVarA = cVarA.a(((listA == null || listA.size() == 0) ? this.c : a(listA, grsBaseInfo, strB)).get(strB));
        if (dVarA == null) {
            return null;
        }
        return dVarA.a();
    }

    public void a() {
        com.huawei.hms.framework.network.grs.local.model.a aVar = this.a;
        if (aVar != null) {
            aVar.a();
            this.f = true;
        }
    }

    public void a(Context context, List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str : list) {
            if (Pattern.matches("^grs_sdk_global_route_config_[a-zA-Z]+\\.json$", str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GrsApp.getInstance().getBrand("/"));
                sb.append(str);
                if (g(com.huawei.hms.framework.network.grs.h.c.a(StringBuilderCache.release(sb), context)) == 0) {
                    Logger.i("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, sucess.", str);
                } else {
                    Logger.i("AbstractLocalManager", "load SDK_CONFIG_FILE: %s, failure.", str);
                }
            }
        }
    }

    public void a(GrsBaseInfo grsBaseInfo) {
        this.c.put("no_route_country", "no-country");
        List<com.huawei.hms.framework.network.grs.local.model.b> list = this.b;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (com.huawei.hms.framework.network.grs.local.model.b bVar : this.b) {
            if (bVar.a().contains(grsBaseInfo.getIssueCountry())) {
                this.c.put(grsBaseInfo.getIssueCountry(), bVar.b());
            }
            if (bVar.a().contains(grsBaseInfo.getRegCountry())) {
                this.c.put(grsBaseInfo.getRegCountry(), bVar.b());
            }
            if (bVar.a().contains(grsBaseInfo.getSerCountry())) {
                this.c.put(grsBaseInfo.getSerCountry(), bVar.b());
            }
        }
        this.b = null;
    }

    public abstract int b(String str);

    public com.huawei.hms.framework.network.grs.local.model.a b() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9 A[PHI: r1
      0x00b9: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:16:0x005e, B:18:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec A[PHI: r1
      0x00ec: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v2 java.lang.String) binds: [B:31:0x00c4, B:33:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(org.json.JSONArray r15) {
        /*
            r14 = this;
            if (r15 == 0) goto Lf5
            int r0 = r15.length()
            if (r0 == 0) goto Lf5
            r13 = 0
            r4 = 0
        La:
            int r0 = r15.length()
            if (r4 >= r0) goto Lf5
            org.json.JSONObject r6 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r15, r4)
            com.huawei.hms.framework.network.grs.local.model.c r3 = new com.huawei.hms.framework.network.grs.local.model.c
            r3.<init>()
            java.lang.String r0 = "name"
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r6, r0)
            r3.b(r2)
            java.util.Set<java.lang.String> r0 = r14.g
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto Le8
            java.util.Set<java.lang.String> r0 = r14.g
            r0.add(r2)
            boolean r0 = r14.e
            if (r0 == 0) goto Le8
            java.lang.String r0 = "routeBy"
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r6, r0)
            r3.c(r0)
            java.lang.String r0 = "servings"
            org.json.JSONArray r9 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r6, r0)
            r8 = 0
        L45:
            int r0 = r9.length()
            java.lang.String r7 = "AbstractLocalManager"
            if (r8 >= r0) goto Lbe
            java.lang.Object r10 = r9.get(r8)
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            com.huawei.hms.framework.network.grs.local.model.d r5 = new com.huawei.hms.framework.network.grs.local.model.d
            r5.<init>()
            java.lang.String r1 = "countryOrAreaGroup"
            boolean r0 = r10.has(r1)
            if (r0 != 0) goto Lb9
            java.lang.String r1 = "countryGroup"
            boolean r0 = r10.has(r1)
            if (r0 != 0) goto Lb9
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r1[r13] = r2
            java.lang.String r0 = "maybe this service{%s} routeBy is unconditional."
            com.huawei.hms.framework.common.Logger.v(r7, r0, r1)
            java.lang.String r0 = "no-country"
        L74:
            r5.a(r0)
            java.lang.String r0 = "addresses"
            org.json.JSONObject r11 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r10, r0)
            java.util.concurrent.ConcurrentHashMap r10 = new java.util.concurrent.ConcurrentHashMap
            r0 = 16
            r10.<init>(r0)
            java.util.Iterator r12 = r11.keys()
        L88:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r7 = r12.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r11, r7)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L88
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L88
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r11, r7)
            r10.put(r7, r0)
            goto L88
        Lac:
            r5.a(r10)
            java.lang.String r0 = r5.b()
            r3.a(r0, r5)
            int r8 = r8 + 1
            goto L45
        Lb9:
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r10, r1)
            goto L74
        Lbe:
            java.lang.String r1 = "countryOrAreaGroups"
            boolean r0 = r6.has(r1)
            if (r0 != 0) goto Lec
            java.lang.String r1 = "countryGroups"
            boolean r0 = r6.has(r1)
            if (r0 != 0) goto Lec
            java.lang.String r0 = "service use default countryOrAreaGroup"
            com.huawei.hms.framework.common.Logger.i(r7, r0)
            r0 = 0
        Ld5:
            r3.a(r0)
            com.huawei.hms.framework.network.grs.local.model.a r0 = r14.a
            if (r0 != 0) goto Le3
            com.huawei.hms.framework.network.grs.local.model.a r0 = new com.huawei.hms.framework.network.grs.local.model.a
            r0.<init>()
            r14.a = r0
        Le3:
            com.huawei.hms.framework.network.grs.local.model.a r0 = r14.a
            r0.a(r2, r3)
        Le8:
            int r4 = r4 + 1
            goto La
        Lec:
            org.json.JSONArray r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r6, r1)
            java.util.List r0 = r14.a(r0)
            goto Ld5
        Lf5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.f.a.b(org.json.JSONArray):void");
    }

    public int c(String str) {
        JSONArray jSONArray;
        this.b = new ArrayList(16);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("countryOrAreaGroups")) {
                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "countryOrAreaGroups");
            } else {
                if (!jSONObject.has("countryGroups")) {
                    Logger.e("AbstractLocalManager", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");
                    return -1;
                }
                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "countryGroups");
            }
            if (jSONArray != null) {
                this.b.addAll(a(jSONArray));
                return 0;
            }
            return -1;
        } catch (JSONException e) {
            Logger.w("AbstractLocalManager", "parse countrygroup failed maybe json style is wrong. %s", StringUtils.anonymizeMessage(e.getMessage()));
            return -1;
        }
    }

    public Set<String> c() {
        return this.g;
    }

    public int d(String str) {
        try {
            b(JSONObjectProtectorUtils.getJSONArray(new JSONObject(str), "services"));
            return 0;
        } catch (JSONException e) {
            Logger.w("AbstractLocalManager", "parse 2.0 services failed maybe because of json style.please check! %s", StringUtils.anonymizeMessage(e.getMessage()));
            return -1;
        }
    }

    public boolean d() {
        return this.f;
    }

    public abstract int e(String str);

    public boolean e() {
        return this.d;
    }
}
