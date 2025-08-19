package com.bytedance.ies.bullet.prefetchv2;

import X.C02LR;
import X.C1563970qgy;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PrefetchRequestConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, C1563970qgy> LIZJ;
    public final Map<String, C1563970qgy> LIZLLL;
    public final Map<String, C1563970qgy> LJ;
    public final boolean LJFF;
    public final Long LJI;
    public final Long LJII;
    public final String LJIIIIZZ;
    public final List<C02LR> LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final Map<String, C1563970qgy> LJIIL;
    public final Map<String, C1563970qgy> LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final List<String> LJIILLIIL;

    public final String getUrl() {
        return this.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.ies.bullet.prefetchv2.SchemaModel r8) {
        /*
            r7 = this;
            java.lang.String r0 = "schemaModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.List<X.02LR> r0 = r7.LJIIIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r6 = r0.iterator()
        Ld:
            boolean r0 = r6.hasNext()
            r4 = 1
            if (r0 == 0) goto La0
            java.lang.Object r2 = r6.next()
            X.02LR r2 = (X.C02LR) r2
            r2.getClass()
            java.lang.String r1 = r2.LIZ
            java.lang.String r0 = "query"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L91
            java.lang.String r0 = r2.LIZIZ
            java.lang.String r3 = r8.LIZ(r0)
        L2d:
            if (r3 != 0) goto L31
        L2f:
            java.lang.String r3 = "null"
        L31:
            java.lang.String r1 = r2.LIZJ
            java.lang.String r0 = "="
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L7d
            java.util.List<java.lang.String> r0 = r2.LIZLLL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r4 = r0.contains(r3)
        L44:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "检查预取条件, key: "
            r1.append(r0)
            java.lang.String r0 = r2.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", query: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", value: "
            r1.append(r0)
            java.util.List<java.lang.String> r0 = r2.LIZLLL
            r1.append(r0)
            java.lang.String r0 = ", result: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r3 == 0) goto L7a
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r2 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "XPrefetch"
            r0 = 0
            r2.i(r1, r3, r0, r0)
        L7a:
            if (r4 != 0) goto Ld
            return r5
        L7d:
            java.lang.String r0 = "!="
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
            java.util.List<java.lang.String> r0 = r2.LIZLLL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L44
            r4 = 0
            goto L44
        L91:
            java.lang.String r0 = "queryObject"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2f
            java.lang.String r0 = r2.LIZIZ
            java.lang.String r3 = r8.LIZIZ(r0)
            goto L2d
        La0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.prefetchv2.PrefetchRequestConfig.LIZ(com.bytedance.ies.bullet.prefetchv2.SchemaModel):boolean");
    }

    public PrefetchRequestConfig(JSONObject json) {
        Long lValueOf;
        boolean z;
        boolean z2;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        Iterator<String> itKeys3;
        Iterator<String> itKeys4;
        Iterator<String> itKeys5;
        C1563970qgy c1563970qgy;
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZIZ = "GET";
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = true;
        this.LJIIL = new LinkedHashMap();
        this.LJIILIIL = new LinkedHashMap();
        this.LIZ = json.optString("url");
        String strOptString = json.optString("method");
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"method\")");
        this.LIZIZ = strOptString;
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("headers");
        if (jSONObjectOptJSONObject != null && (itKeys5 = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys5.hasNext()) {
                String key = itKeys5.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(key);
                Map<String, C1563970qgy> map = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                if (jSONObjectOptJSONObject2 != null) {
                    c1563970qgy = new C1563970qgy(jSONObjectOptJSONObject2);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "headerJson.optString(key)");
                    c1563970qgy = new C1563970qgy(strOptString2);
                }
                map.put(key, c1563970qgy);
            }
        }
        this.LIZLLL = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject3 = json.optJSONObject("params");
        if (jSONObjectOptJSONObject3 != null && (itKeys4 = jSONObjectOptJSONObject3.keys()) != null) {
            while (itKeys4.hasNext()) {
                String key2 = itKeys4.next();
                Map<String, C1563970qgy> map2 = this.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(key2);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject4, "paramsJson.optJSONObject(key)");
                map2.put(key2, new C1563970qgy(jSONObjectOptJSONObject4));
            }
        }
        this.LJ = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject5 = json.optJSONObject("data");
        if (jSONObjectOptJSONObject5 != null && (itKeys3 = jSONObjectOptJSONObject5.keys()) != null) {
            while (itKeys3.hasNext()) {
                String key3 = itKeys3.next();
                Map<String, C1563970qgy> map3 = this.LJ;
                Intrinsics.checkNotNullExpressionValue(key3, "key");
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(key3);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject6, "dataJson.optJSONObject(key)");
                map3.put(key3, new C1563970qgy(jSONObjectOptJSONObject6));
            }
        }
        this.LJFF = json.optBoolean("needCommonParams", true);
        this.LJIILJJIL = json.optBoolean("isCustomizedCookie", false);
        if (json.has("expireMs")) {
            this.LJI = Long.valueOf(json.optLong("expireMs"));
        }
        long jOptLong = json.optLong("expireTimestamp", -1L);
        if (jOptLong <= 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(jOptLong);
        }
        this.LJII = lValueOf;
        this.LJIIIIZZ = json.optString("globalPropsName");
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("conditions");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                arrayList.add(new C02LR(jSONObject));
            }
            this.LJIIIZ = arrayList;
        }
        if (json.optInt("requestIgnoreCache", 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIJ = z;
        if (json.optInt("clearCacheBeforeRequest", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIIJJI = z2;
        this.LJIILL = json.optInt("streamLoadType", 0) == 1;
        JSONArray jSONArrayOptJSONArray2 = json.optJSONArray("appendGlobalProps");
        this.LJIILLIIL = jSONArrayOptJSONArray2 != null ? IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray2) : null;
        this.LJIIL = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject7 = json.optJSONObject("extraHeaders");
        if (jSONObjectOptJSONObject7 != null && (itKeys2 = jSONObjectOptJSONObject7.keys()) != null) {
            while (itKeys2.hasNext()) {
                String key4 = itKeys2.next();
                Map<String, C1563970qgy> map4 = this.LJIIL;
                Intrinsics.checkNotNullExpressionValue(key4, "key");
                JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject(key4);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject8, "extraHeadersJson.optJSONObject(key)");
                map4.put(key4, new C1563970qgy(jSONObjectOptJSONObject8));
            }
        }
        this.LJIILIIL = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject9 = json.optJSONObject("extraParams");
        if (jSONObjectOptJSONObject9 != null && (itKeys = jSONObjectOptJSONObject9.keys()) != null) {
            while (itKeys.hasNext()) {
                String key5 = itKeys.next();
                Map<String, C1563970qgy> map5 = this.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(key5, "key");
                JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject9.optJSONObject(key5);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject10, "extraParamsJson.optJSONObject(key)");
                map5.put(key5, new C1563970qgy(jSONObjectOptJSONObject10));
            }
        }
    }
}
