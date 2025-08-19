package com.ss.android.ugc.aweme.search.pipeline.event;

import X.AbstractC20793016Ib;
import X.C0YQW;
import X.C0YQY;
import X.C1178580gfN;
import X.C1192580h1x;
import X.C878090YQa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.DcmInfo;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchParamsTools extends C878090YQa {
    public static final SearchParamsTools LIZ = new SearchParamsTools();
    public static final Map<String, C0YQY> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_id", new C0YQW()), TuplesKt.to("group_id", new C0YQY() { // from class: X.0YQX
        @Override // X.C0YQY
        public final Object LIZ(Object obj) {
            Aweme aweme;
            if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
                return null;
            }
            return aweme.getGroupId();
        }
    }));
    public static Pair<String, ? extends JSONObject> LIZJ;

    public static JSONObject LJFF(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.opt(next));
        }
        return jSONObject2;
    }

    public static void LJIIIIZZ(Map map) {
        if (!(map instanceof LinkedTreeMap)) {
            return;
        }
        LinkedTreeMap linkedTreeMap = (LinkedTreeMap) map;
        if (!Intrinsics.areEqual(linkedTreeMap.get("enter_from"), "general_search") || !Intrinsics.areEqual(linkedTreeMap.get("token_type"), "aweme_food") || linkedTreeMap.containsKey("search_track_map")) {
            return;
        }
        linkedTreeMap.put("search_track_map", C1192580h1x.LIZIZ.put(null, "list_item_id", "aweme_id"));
    }

    @Override // X.C878090YQa, X.InterfaceC878110YQc
    public final String LIZ(Aweme aweme) {
        Object obj;
        ItemMobParam itemMobParam;
        String str;
        Reference reference;
        Map<String, Object> mapLIZIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        Object obj2 = null;
        if (iSearchCommonMobParamProviderLIZ != null && (mapLIZIZ = iSearchCommonMobParamProviderLIZ.LIZIZ()) != null) {
            obj = mapLIZIZ.get(ItemMobParam.LJLIL.getClass().getSimpleName());
        } else {
            obj = null;
        }
        if ((obj instanceof WeakReference) && (reference = (Reference) obj) != null) {
            obj2 = reference.get();
        }
        if (!(obj2 instanceof ItemMobParam) || (itemMobParam = (ItemMobParam) obj2) == null || (str = itemMobParam.LJIILIIL) == null) {
            return "";
        }
        return str;
    }

    public static void LJII(Map map, JSONObject jSONObject) throws JSONException {
        if (map != null && (!map.isEmpty())) {
            if (jSONObject.has("list_item_id")) {
                jSONObject.remove("list_item_id");
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public static JSONObject LJI(JSONObject jSONObject, DcmInfo dcmInfo) {
        Map<String, Object> dcmExtra;
        JSONObject jSONObject2;
        if (dcmInfo != null && (dcmExtra = dcmInfo.getDcmExtra()) != null) {
            if (jSONObject == null) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = jSONObject;
            }
            try {
                for (Map.Entry<String, Object> entry : dcmExtra.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                if (jSONObject2.length() > 0) {
                    return jSONObject2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pip1.ev.sea50", "merseapfdc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // X.C878090YQa, X.InterfaceC878110YQc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ(java.lang.String r8, com.ss.ugc.aweme.DcmInfo r9) {
        /*
            r7 = this;
            if (r9 == 0) goto L40
            java.util.Map r0 = r9.getDcmExtra()
            if (r0 == 0) goto L40
            r6 = 0
            r5 = 0
            if (r8 == 0) goto L14
            int r0 = r8.length()     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L14
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            if (r0 != 0) goto L29
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1d
            r0.<init>(r8)     // Catch: java.lang.Exception -> L1d
            goto L2a
        L1d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.pip1.ev.sea50"
            java.lang.String r2 = "merseapfdc"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L29:
            r0 = r5
        L2a:
            org.json.JSONObject r1 = LJI(r0, r9)
            if (r1 == 0) goto L40
            int r0 = r1.length()
            if (r0 <= 0) goto L37
            r6 = 1
        L37:
            if (r6 == 0) goto L3a
            r5 = r1
        L3a:
            if (r5 == 0) goto L40
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
        L40:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.pipeline.event.SearchParamsTools.LJ(java.lang.String, com.ss.ugc.aweme.DcmInfo):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x02b0  */
    @Override // X.C878090YQa, X.InterfaceC878110YQc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZLLL(android.app.Activity r16, com.ss.android.ugc.aweme.feed.model.Aweme r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.pipeline.event.SearchParamsTools.LIZLLL(android.app.Activity, com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    public static void LJIIIZ(Aweme aweme, String str, JSONObject jSONObject) {
        String first;
        Pair<String, ? extends JSONObject> pair = LIZJ;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (!Intrinsics.areEqual(str, first) && aweme != null && aweme.getAid() != null) {
            LIZJ = new Pair<>(str, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // X.C878090YQa, X.InterfaceC878110YQc
    public final <V> void LIZJ(Map<String, V> map, DcmInfo dcmInfo, Boolean bool) {
        String str;
        if (map != null && dcmInfo != null) {
            String dcm = dcmInfo.getDcm();
            V v = null;
            V v2 = dcm;
            if (dcm == null) {
                v2 = null;
            }
            map.put("dcm", v2);
            Map<String, Object> dcmExtra = dcmInfo.getDcmExtra();
            if (dcmExtra == null) {
                return;
            }
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                V v3 = map.get("search_params");
                if (v3 instanceof String) {
                    str = (String) v3;
                } else {
                    str = null;
                }
                String strLJ = LJ(str, dcmInfo);
                if (strLJ != null && strLJ.length() != 0) {
                    if (strLJ instanceof Object) {
                        v = strLJ;
                    }
                    map.put("search_params", v);
                    return;
                }
                return;
            }
            map.putAll(dcmExtra);
        }
    }

    @Override // X.C878090YQa, X.InterfaceC878110YQc
    public final void LIZIZ(AbstractC20793016Ib<?> abstractC20793016Ib, DcmInfo dcmInfo, Boolean bool) {
        if (abstractC20793016Ib != null && dcmInfo != null) {
            abstractC20793016Ib.LIZLLL("dcm", dcmInfo.getDcm());
            Map<String, Object> dcmExtra = dcmInfo.getDcmExtra();
            if (dcmExtra == null) {
                return;
            }
            Map<String, String> map = abstractC20793016Ib.LJIILIIL;
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                String strLJ = LJ((String) ((HashMap) abstractC20793016Ib.LJIILIIL).get("search_params"), dcmInfo);
                if (strLJ != null && strLJ.length() != 0) {
                    Intrinsics.checkNotNull(map);
                    ((HashMap) map).put("search_params", strLJ);
                    return;
                }
                return;
            }
            for (Map.Entry<String, Object> entry : dcmExtra.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!value.getClass().isPrimitive() && !(value instanceof String)) {
                    Intrinsics.checkNotNull(map);
                    ((HashMap) map).put(key, FormatExtensionKtKt.toJSONString(value));
                } else {
                    Intrinsics.checkNotNull(map);
                    ((HashMap) map).put(key, value.toString());
                }
            }
        }
    }
}
