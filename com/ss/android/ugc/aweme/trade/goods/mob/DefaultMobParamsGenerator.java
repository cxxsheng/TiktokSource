package com.ss.android.ugc.aweme.trade.goods.mob;

import X.C041T;
import X.C1002370c5A;
import X.C16II;
import X.C16IN;
import X.C16PI;
import X.C16PJ;
import X.C18S2;
import X.C19908512oC;
import X.C347160DcV;
import X.C396301Ze;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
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
import kotlin.jvm.internal.ALambdaS997S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DefaultMobParamsGenerator implements C16II {
    public static final Function3<String, String, String, String> LJI;
    public static final List<String> LJII;
    public static final List<String> LJIIIIZZ;
    public static final String[] LJIIIZ;
    public boolean LIZ;
    public final Map<String, Map<String, List<C19908512oC>>> LIZIZ;
    public final Map<String, Map<String, TrackParamsSource>> LIZJ;
    public final HashMap<String, String> LIZLLL;
    public boolean LJ;
    public final Function3<String, String, String, String> LJFF;

    @Override // X.C16II
    public final HashMap<String, String> LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.C16II
    public final Map<String, Map<String, List<C19908512oC>>> LJFF() {
        return this.LIZIZ;
    }

    @Override // X.C16II
    public final boolean isAd() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x05c9 A[PHI: r10 r37
      0x05c9: PHI (r10v46 java.lang.String) = (r10v27 java.lang.String), (r10v47 java.lang.String) binds: [B:189:0x065c, B:159:0x05bf] A[DONT_GENERATE, DONT_INLINE]
      0x05c9: PHI (r37v10 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = (r37v3 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource), (r37v12 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) binds: [B:189:0x065c, B:159:0x05bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x05cf A[PHI: r10 r37
      0x05cf: PHI (r10v45 java.lang.String) = (r10v26 java.lang.String), (r10v27 java.lang.String), (r10v46 java.lang.String) binds: [B:186:0x0651, B:189:0x065c, B:161:0x05cd] A[DONT_GENERATE, DONT_INLINE]
      0x05cf: PHI (r37v9 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = 
      (r37v2 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
      (r37v3 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
      (r37v10 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource)
     binds: [B:186:0x0651, B:189:0x065c, B:161:0x05cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05dd A[PHI: r10 r37
      0x05dd: PHI (r10v28 java.lang.String) = (r10v45 java.lang.String), (r10v46 java.lang.String) binds: [B:166:0x05db, B:161:0x05cd] A[DONT_GENERATE, DONT_INLINE]
      0x05dd: PHI (r37v4 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = (r37v9 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource), (r37v10 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) binds: [B:166:0x05db, B:161:0x05cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05e3 A[PHI: r10 r37
      0x05e3: PHI (r10v30 java.lang.String) = (r10v28 java.lang.String), (r10v45 java.lang.String) binds: [B:168:0x05e1, B:166:0x05db] A[DONT_GENERATE, DONT_INLINE]
      0x05e3: PHI (r37v6 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) = (r37v4 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource), (r37v9 com.ss.android.ugc.aweme.poi.mob.TrackParamsSource) binds: [B:168:0x05e1, B:166:0x05db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0518 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0869 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x08b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0290  */
    @Override // X.C16II
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.Map<java.lang.String, java.lang.String> r42, java.util.Map<java.lang.String, java.lang.String> r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.mob.DefaultMobParamsGenerator.LJ(java.util.Map, java.util.Map):void");
    }

    @Override // X.C16II
    public final JSONObject getLiveRoomInfo() {
        ILiveService liveService;
        ILiveAdService iLiveAdService;
        JSONObject currentRoomInfo = null;
        if (!this.LIZ) {
            return null;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (liveService = TTLiveService.getLiveService()) != null && (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) != null) {
            try {
                currentRoomInfo = iLiveAdService.getCurrentRoomInfo((FragmentActivity) currentActivity);
                return currentRoomInfo;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.def2", "getLiveRoomInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return currentRoomInfo;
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
        this.LJFF = new ALambdaS997S0100000_9(this, 16);
    }

    static {
        List<String> listListOf;
        String[] strArrLJJIIZI;
        new C16IN();
        LJI = (DefaultMobParamsGenerator$Companion$mergeWithoutConflictDetect$1) new Function3<String, String, String, String>() { // from class: com.ss.android.ugc.aweme.trade.goods.mob.DefaultMobParamsGenerator$Companion$mergeWithoutConflictDetect$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ String invoke(String str, String str2, String str3) {
                String str4 = str3;
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                C396301Ze.LIZ.getClass();
                return C396301Ze.LIZ(str4, str2);
            }
        };
        LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"GoodsDetail.Log.All.TrackParams", "life_extra_info", "common_extra", "ad_extra_data"});
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null || (strArrLJJIIZI = c16pi.LJJIIZI()) == null || (listListOf = ArraysKt___ArraysKt.filterNotNull(strArrLJJIIZI)) == null) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"biz_code", "enterprise_tab_extra"});
        }
        LJIIIIZZ = listListOf;
        LJIIIZ = new String[]{"page_type", "channel_name", "groupon_id", "enter_from", "enter_method", "poi_id", "poi_backend_type", "poi_device_samecity", "supplier_id", "orange_website_id", "product_id", "service_type", "product", "previous_page", "enter_source", "city_code", "poi_enter_page", "home_enter_page", "activity_page_id", "activity_page_type", "activity_page_enter_page", "detail_enter_page", "client_enter_from", "detail_enter_method", "room_id", "item_id", "group_id", "author_id", "card_id", "enterprise_tab_extra", "search_params", "waiter_id", "is_preview", "is_snapshot", "is_review", "is_pop", "page", "project_enter_id", "life_share_ext"};
    }

    @Override // X.C16II
    public final String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZLLL.get(key);
    }

    @Override // X.C16II
    public final void LIZ(String str, String str2) {
        C1002370c5A.LIZIZ(str, str2, this.LIZLLL);
    }

    public final void LJIIL(String str, Pair<String, ? extends TrackParamsSource> pair) {
        if (pair == null) {
            return;
        }
        LJIIJJI(str, pair.getFirst(), pair.getSecond(), false);
    }

    public final String LJI(String str, String str2) throws JSONException {
        if (Intrinsics.areEqual(str, "life_extra_info")) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("life_share_ext");
                if (strOptString == null) {
                    strOptString = "";
                }
                jSONObject.put("life_share_ext", C18S2.LIZ(strOptString));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.def2", "hh5comva", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return str2;
    }

    public final String LJII(String str, String str2) {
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
            PoiMobUtils.LIZ.getClass();
            JSONObject jSONObjectLJJIIZ = PoiMobUtils.LJJIIZ(str);
            JSONObject jSONObjectLJJIIZ2 = PoiMobUtils.LJJIIZ(str2);
            Iterator<String> itKeys = jSONObjectLJJIIZ2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectLJJIIZ2.opt(next);
                if (jSONObjectLJJIIZ.has(next)) {
                    Intrinsics.checkNotNull(next);
                    LJIILIIL("life_extra_info", next, objOpt, TrackParamsSource.session, jSONObjectLJJIIZ.opt(next), TrackParamsSource.schema);
                }
                if (Intrinsics.areEqual(next, "life_share_ext")) {
                    PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                    String strOptString = jSONObjectLJJIIZ.optString(next);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = jSONObjectLJJIIZ2.optString(next);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    poiMobUtils.getClass();
                    objOpt = PoiMobUtils.LJJI(strOptString, strOptString2);
                }
                jSONObjectLJJIIZ.put(next, objOpt);
                Map map = (Map) ((LinkedHashMap) this.LIZJ).get("life_extra_info");
                if (map != null) {
                    Intrinsics.checkNotNull(next);
                }
            }
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.mob.def2", "merlifexi", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final void LJIIIIZZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str.length() != 0 && str2 != null && str2.length() != 0) {
            Object objOpt = jSONObject.opt(str);
            jSONObject.put(str, str2);
            if (objOpt != null) {
                LJIILIIL("common_extra", str, str2, TrackParamsSource.liveRoomInfo, objOpt, TrackParamsSource.schema);
            }
            Map map = (Map) ((LinkedHashMap) this.LIZJ).get("common_extra");
            if (map != null) {
                map.put(str, TrackParamsSource.liveRoomInfo);
            }
        }
    }

    @Override // X.C16II
    public final void LIZJ(String str, String traceSessionId, Map map) throws JSONException, NumberFormatException {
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
                C16IN.LIZIZ((String) entry2.getKey(), (String) entry2.getValue(), this.LIZLLL, this.LJFF, new ALambdaS997S0100000_9(this, 17));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.def2", "tra5cou1pri1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            j = 0;
        }
        String strLIZ = C347160DcV.LIZ(j);
        LJIIJJI("groupon_price", strLIZ, TrackParamsSource.trackParams, false);
        String str4 = this.LIZLLL.get("ad_extra_data");
        if (str4 == null) {
            str4 = "";
        }
        try {
            jSONObject = new JSONObject(str4);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tra16.goo.mob.def2", "refusitrap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            jSONObject = new JSONObject();
        }
        C1002370c5A.LIZ("groupon_price", strLIZ, jSONObject);
        LJIIJJI("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), TrackParamsSource.session, true);
        String str5 = this.LIZLLL.get("belong_poi_id");
        if (str5 == null || str5.length() == 0) {
            if (map != null) {
                str3 = (String) map.get("belong_poi_id");
            }
            LJIIJJI("belong_poi_id", str3, TrackParamsSource.trackParams, false);
        }
        TrackParamsSource trackParamsSource = TrackParamsSource.trackParams;
        LJIIJJI("project_enter_id", traceSessionId, trackParamsSource, false);
        LJIIJJI("biz_code", str, trackParamsSource, true);
    }

    public final void LJIIJ(JSONObject jSONObject, String str, TrackParamsSource trackParamsSource, Pair<String, ? extends TrackParamsSource> pair) throws JSONException {
        if (pair == null) {
            return;
        }
        LJIIIZ(jSONObject, str, trackParamsSource, pair.getFirst(), pair.getSecond());
    }

    public final void LJIIJJI(String str, String str2, TrackParamsSource trackParamsSource, boolean z) {
        TrackParamsSource trackParamsSource2;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            String strPut = this.LIZLLL.put(str, str2);
            if (z) {
                return;
            }
            if (C041T.LIZ(strPut) && strPut != null) {
                Map map = (Map) ((LinkedHashMap) this.LIZJ).get("GoodsDetail.Log.All.TrackParams");
                if (map == null || (trackParamsSource2 = (TrackParamsSource) map.get(str)) == null) {
                    trackParamsSource2 = TrackParamsSource.unknown;
                }
                LJIILIIL("GoodsDetail.Log.All.TrackParams", str, str2, trackParamsSource, strPut, trackParamsSource2);
            }
            Map map2 = (Map) ((LinkedHashMap) this.LIZJ).get("GoodsDetail.Log.All.TrackParams");
            if (map2 != null) {
                map2.put(str, trackParamsSource);
            }
        }
    }

    public final void LJIIIZ(JSONObject jSONObject, String str, TrackParamsSource trackParamsSource, String str2, TrackParamsSource trackParamsSource2) throws JSONException {
        if (str.length() != 0 && str2 != null && str2.length() != 0) {
            Object objOpt = jSONObject.opt(str);
            jSONObject.put(str, str2);
            if (objOpt != null) {
                LJIILIIL("ad_extra_data", str, str2, trackParamsSource2, objOpt, trackParamsSource);
            }
            Map map = (Map) ((LinkedHashMap) this.LIZJ).get("ad_extra_data");
            if (map != null) {
                map.put(str, trackParamsSource2);
            }
        }
    }

    public final void LJIILIIL(String str, String str2, Object obj, TrackParamsSource trackParamsSource, Object obj2, TrackParamsSource trackParamsSource2) {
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
