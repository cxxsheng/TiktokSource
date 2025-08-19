package com.bytedance.locallife.pdp.mob;

import X.C028N;
import X.C1022990ccQ;
import X.C16IH;
import X.C16IM;
import X.C16PI;
import X.C16PK;
import X.C18S1;
import X.C19908512oC;
import X.C347160DcV;
import X.C785450Ukm;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.poi.mob.TrackParamsSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS495S0000000_42;
import kotlin.jvm.internal.ALambdaS997S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DefaultMobParamsGenerator implements C16IH {
    public static final Function3<String, String, String, String> LJI;
    public static final List<String> LJII;
    public static final List<String> LJIIIIZZ;
    public static final String[] LJIIIZ;
    public static final String[] LJIIJ;
    public boolean LIZ;
    public final Map<String, Map<String, List<C19908512oC>>> LIZIZ;
    public final Map<String, Map<String, TrackParamsSource>> LIZJ;
    public final HashMap<String, String> LIZLLL;
    public boolean LJ;
    public final Function3<String, String, String, String> LJFF;

    @Override // X.C16IH
    public final HashMap<String, String> LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.C16IH
    public final Map<String, Map<String, List<C19908512oC>>> LJFF() {
        return this.LIZIZ;
    }

    @Override // X.C16IH
    public final boolean isAd() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0664 A[PHI: r9 r13
      0x0664: PHI (r9v17 java.lang.String) = (r9v3 java.lang.String), (r9v18 java.lang.String) binds: [B:217:0x06f7, B:187:0x065a] A[DONT_GENERATE, DONT_INLINE]
      0x0664: PHI (r13v13 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = (r13v4 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource), (r13v15 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) binds: [B:217:0x06f7, B:187:0x065a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x066a A[PHI: r9 r13
      0x066a: PHI (r9v16 java.lang.String) = (r9v2 java.lang.String), (r9v3 java.lang.String), (r9v17 java.lang.String) binds: [B:214:0x06ec, B:217:0x06f7, B:189:0x0668] A[DONT_GENERATE, DONT_INLINE]
      0x066a: PHI (r13v12 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = 
      (r13v3 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
      (r13v4 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
      (r13v13 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
     binds: [B:214:0x06ec, B:217:0x06f7, B:189:0x0668] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0678 A[PHI: r9 r13
      0x0678: PHI (r9v4 java.lang.String) = (r9v16 java.lang.String), (r9v17 java.lang.String) binds: [B:194:0x0676, B:189:0x0668] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r13v5 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = 
      (r13v12 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
      (r13v13 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
     binds: [B:194:0x0676, B:189:0x0668] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x067e A[PHI: r9 r13
      0x067e: PHI (r9v6 java.lang.String) = (r9v4 java.lang.String), (r9v16 java.lang.String) binds: [B:196:0x067c, B:194:0x0676] A[DONT_GENERATE, DONT_INLINE]
      0x067e: PHI (r13v7 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = (r13v5 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource), (r13v12 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) binds: [B:196:0x067c, B:194:0x0676] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0943 A[Catch: Exception -> 0x0954, TryCatch #4 {Exception -> 0x0954, blocks: (B:314:0x0939, B:316:0x0943), top: B:329:0x0939 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:350:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0199 A[PHI: r16
      0x0199: PHI (r16v12 java.lang.String) = (r16v14 java.lang.String), (r16v15 java.lang.String) binds: [B:61:0x017c, B:76:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0226  */
    /* JADX WARN: Type inference failed for: r16v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v172, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v173, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v218, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v51, types: [org.json.JSONObject] */
    @Override // X.C16IH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.Map<java.lang.String, java.lang.String> r48, java.util.Map<java.lang.String, java.lang.String> r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.mob.DefaultMobParamsGenerator.LJ(java.util.Map, java.util.Map):void");
    }

    @Override // X.C16IH
    public final JSONObject getLiveRoomInfo() {
        if (!this.LIZ) {
            return null;
        }
        Activity currentActivity = HostServiceUtilsKt.LJJII().getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity)) {
            return null;
        }
        return HostServiceUtilsKt.LJJLIIIJILLIZJL().getCurrentRoomInfo((FragmentActivity) currentActivity);
    }

    public DefaultMobParamsGenerator() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = LJII.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), new LinkedHashMap());
        }
        this.LIZIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<T> it2 = LJII.iterator();
        while (it2.hasNext()) {
            linkedHashMap2.put(it2.next(), new LinkedHashMap());
        }
        this.LIZJ = linkedHashMap2;
        this.LIZLLL = new HashMap<>();
        this.LJFF = new ALambdaS997S0100000_9(this, 0);
    }

    public final String LJI() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("initial_container", "project_detail_page");
        jSONObject.put("initial_container_enter_page", this.LIZLLL.get("detail_enter_page"));
        jSONObject.put("initial_container_enter_method", this.LIZLLL.get("detail_enter_method"));
        jSONObject.put("initial_group_id", this.LIZLLL.get("group_id"));
        jSONObject.put("initial_activity_id", this.LIZLLL.get("activity_id"));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …ITY_ID])\n    }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    static {
        List<String> listListOf;
        String[] strArrLJJIIZI;
        new C16IM();
        LJI = AFLambdaS495S0000000_42.get$arr$(0);
        LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"GoodsDetail.Log.All.TrackParams", "life_extra_info", "common_extra", "ad_extra_data"});
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (strArrLJJIIZI = c16pi.LJJIIZI()) == null || (listListOf = ArraysKt___ArraysKt.filterNotNull(strArrLJJIIZI)) == null) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"biz_code", "enterprise_tab_extra"});
        }
        LJIIIIZZ = listListOf;
        LJIIIZ = new String[]{"page_type", "channel_name", "groupon_id", "enter_from", "enter_method", "poi_id", "poi_backend_type", "poi_device_samecity", "supplier_id", "orange_website_id", "product_id", "service_type", "product", "previous_page", "enter_source", "city_code", "poi_enter_page", "home_enter_page", "activity_page_id", "activity_page_type", "activity_page_enter_page", "detail_enter_page", "client_enter_from", "detail_enter_method", "room_id", "item_id", "group_id", "author_id", "card_id", "enterprise_tab_extra", "search_params", "waiter_id", "is_preview", "is_snapshot", "is_review", "is_pop", "page", "project_enter_id", "life_share_ext"};
        LJIIJ = new String[]{"room_id", "enter_from_merge", "anchor_id", "enter_method", "request_id", "action_type", "video_id", "is_other_channel"};
    }

    @Override // X.C16IH
    public final String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZLLL.get(key);
    }

    @Override // X.C16IH
    public final void LIZ(String str, String str2) {
        C1022990ccQ.LIZJ(str, str2, this.LIZLLL);
    }

    public final void LJIILIIL(String str, Pair<String, ? extends TrackParamsSource> pair) {
        if (pair == null) {
            return;
        }
        LJIIL(str, pair.getFirst(), pair.getSecond(), false);
    }

    public final String LJII(String str, String str2) throws JSONException {
        if (Intrinsics.areEqual(str, "life_extra_info")) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("life_share_ext");
                if (strOptString == null) {
                    strOptString = "";
                }
                jSONObject.put("life_share_ext", C18S1.LIZ(strOptString));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "valueData.toString()");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.mob.def2", "hh5comva", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return str2;
    }

    public final String LJIIIIZZ(String str, String str2) {
        boolean z;
        Object objCreateFailure;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str2;
        }
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        }
        if (z2) {
            return str;
        }
        try {
            JSONObject jSONObjectLIZIZ = C785450Ukm.LIZIZ(str);
            JSONObject jSONObjectLIZIZ2 = C785450Ukm.LIZIZ(str2);
            Iterator<String> itKeys = jSONObjectLIZIZ2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "info.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Object objOpt = jSONObjectLIZIZ2.opt(key);
                if (jSONObjectLIZIZ.has(key)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    LJIILJJIL("life_extra_info", key, objOpt, TrackParamsSource.session, jSONObjectLIZIZ.opt(key), TrackParamsSource.schema);
                }
                if (Intrinsics.areEqual(key, "life_share_ext")) {
                    Gson gson = C785450Ukm.LIZ;
                    String strOptString = jSONObjectLIZIZ.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "targetInfo.optString(key)");
                    String strOptString2 = jSONObjectLIZIZ2.optString(key);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "info.optString(key)");
                    objOpt = C785450Ukm.LIZ(strOptString, strOptString2);
                }
                jSONObjectLIZIZ.put(key, objOpt);
                Map map = (Map) ((LinkedHashMap) this.LIZJ).get("life_extra_info");
                if (map != null) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                }
            }
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.pd.mob.def2", "merlifexi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str3 = (String) objCreateFailure;
        if (str3 != null) {
            return str3;
        }
        return str2;
    }

    public final void LJIIIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str.length() != 0 && str2 != null && str2.length() != 0) {
            Object objOpt = jSONObject.opt(str);
            jSONObject.put(str, str2);
            if (objOpt != null) {
                LJIILJJIL("common_extra", str, str2, TrackParamsSource.liveRoomInfo, objOpt, TrackParamsSource.schema);
            }
            Map map = (Map) ((LinkedHashMap) this.LIZJ).get("common_extra");
            if (map != null) {
                map.put(str, TrackParamsSource.liveRoomInfo);
            }
        }
    }

    @Override // X.C16IH
    public final void LIZJ(String str, String traceSessionId, Map map) throws NumberFormatException {
        String str2;
        long j;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (!Intrinsics.areEqual(key, "groupon_price") && !Intrinsics.areEqual(key, "belong_poi_id")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                C16IM.LIZIZ((String) entry2.getKey(), (String) entry2.getValue(), this.LIZLLL, this.LJFF, new ALambdaS997S0100000_9(this, 1));
            }
        }
        String str3 = null;
        if (map != null) {
            str2 = (String) map.get("groupon_price");
        } else {
            str2 = null;
        }
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.mob.def2", "tra5cou1pri1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            j = 0;
        }
        String strLIZ = C347160DcV.LIZ(j);
        LJIIL("groupon_price", strLIZ, TrackParamsSource.trackParams, false);
        String str4 = this.LIZLLL.get("ad_extra_data");
        if (str4 == null) {
            str4 = "";
        }
        try {
            jSONObject = new JSONObject(str4);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.pd.mob.def2", "refusitrap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            jSONObject = new JSONObject();
        }
        C1022990ccQ.LIZIZ("groupon_price", strLIZ, jSONObject);
        LJIIL("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), TrackParamsSource.session, true);
        String str5 = this.LIZLLL.get("belong_poi_id");
        if (str5 == null || str5.length() == 0) {
            if (map != null) {
                str3 = (String) map.get("belong_poi_id");
            }
            LJIIL("belong_poi_id", str3, TrackParamsSource.trackParams, false);
        }
        TrackParamsSource trackParamsSource = TrackParamsSource.trackParams;
        LJIIL("project_enter_id", traceSessionId, trackParamsSource, false);
        LJIIL("biz_code", str, trackParamsSource, true);
    }

    public final void LJIIJJI(JSONObject jSONObject, String str, TrackParamsSource trackParamsSource, Pair<String, ? extends TrackParamsSource> pair) throws JSONException {
        if (pair == null) {
            return;
        }
        LJIIJ(jSONObject, str, trackParamsSource, pair.getFirst(), pair.getSecond());
    }

    public final void LJIIL(String str, String str2, TrackParamsSource trackParamsSource, boolean z) {
        TrackParamsSource trackParamsSource2;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            String strPut = this.LIZLLL.put(str, str2);
            if (z) {
                return;
            }
            if (C028N.LIZ(strPut) && strPut != null) {
                Map map = (Map) ((LinkedHashMap) this.LIZJ).get("GoodsDetail.Log.All.TrackParams");
                if (map == null || (trackParamsSource2 = (TrackParamsSource) map.get(str)) == null) {
                    trackParamsSource2 = TrackParamsSource.unknown;
                }
                LJIILJJIL("GoodsDetail.Log.All.TrackParams", str, str2, trackParamsSource, strPut, trackParamsSource2);
            }
            Map map2 = (Map) ((LinkedHashMap) this.LIZJ).get("GoodsDetail.Log.All.TrackParams");
            if (map2 != null) {
                map2.put(str, trackParamsSource);
            }
        }
    }

    public final void LJIIJ(JSONObject jSONObject, String str, TrackParamsSource trackParamsSource, String str2, TrackParamsSource trackParamsSource2) throws JSONException {
        if (str.length() != 0 && str2 != null && str2.length() != 0) {
            Object objOpt = jSONObject.opt(str);
            jSONObject.put(str, str2);
            if (objOpt != null) {
                LJIILJJIL("ad_extra_data", str, str2, trackParamsSource2, objOpt, trackParamsSource);
            }
            Map map = (Map) ((LinkedHashMap) this.LIZJ).get("ad_extra_data");
            if (map != null) {
                map.put(str, trackParamsSource2);
            }
        }
    }

    public final void LJIILJJIL(String str, String str2, Object obj, TrackParamsSource trackParamsSource, Object obj2, TrackParamsSource trackParamsSource2) {
        Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
        if (map == null) {
            return;
        }
        List arrayList = (List) map.get(str2);
        if (arrayList == null || !(!arrayList.isEmpty())) {
            arrayList = new ArrayList();
            map.put(str2, arrayList);
        }
        arrayList.add(new C19908512oC(obj, trackParamsSource, obj2, trackParamsSource2));
    }
}
