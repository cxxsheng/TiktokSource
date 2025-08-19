package com.ss.android.ugc.aweme.trade.goods.container.impl;

import X.C1001050c32;
import X.C1002310c54;
import X.C1015880cQx;
import X.C1022980ccP;
import X.C15C7;
import X.C167H;
import X.C167J;
import X.C16II;
import X.C16IN;
import X.C1918890zvQ;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C19908512oC;
import X.C320230CaA;
import X.C605302Ho;
import X.InterfaceC20812616Pp;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trade.goods.mob.DefaultMobParamsGenerator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS1009S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DefaultTrackManagerProvider implements InterfaceC20812616Pp {
    public final C1918890zvQ LIZ;
    public C16II LIZIZ;
    public C605302Ho LIZJ;
    public String LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(362));

    @Override // X.InterfaceC20812616Pp
    public final HashMap<String, String> LIZ() {
        HashMap<String, String> map;
        C16II c16ii = this.LIZIZ;
        if (c16ii == null || (map = c16ii.LIZLLL()) == null) {
            map = new HashMap<>();
        }
        return new HashMap<>(map);
    }

    @Override // X.InterfaceC20812616Pp
    public final C15C7 LJIIIZ() {
        Map<String, Map<String, List<C19908512oC>>> mapLJFF;
        List<String> list;
        List<String> list2;
        C16II c16ii = this.LIZIZ;
        if (c16ii == null || (mapLJFF = c16ii.LJFF()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : mapLJFF.keySet()) {
            Map<String, List<C19908512oC>> map = mapLJFF.get(str);
            if (map != null) {
                for (String strRelease : map.keySet()) {
                    List<C19908512oC> list3 = map.get(strRelease);
                    if (list3 != null) {
                        C19908512oC c19908512oC = (C19908512oC) CollectionsKt___CollectionsKt.firstOrNull((List) list3);
                        C19908512oC c19908512oC2 = (C19908512oC) CollectionsKt___CollectionsKt.lastOrNull((List) list3);
                        if (c19908512oC != null && c19908512oC2 != null && (!Intrinsics.areEqual(c19908512oC.LIZIZ(), c19908512oC2.LIZ()))) {
                            if (!TextUtils.equals(str, "GoodsDetail.Log.All.TrackParams")) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append('.');
                                sb.append(strRelease);
                                strRelease = StringBuilderCache.release(sb);
                            }
                            arrayList.add(new C320230CaA(strRelease, list3));
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C320230CaA c320230CaA = (C320230CaA) next;
            C1918890zvQ c1918890zvQ = this.LIZ;
            if (c1918890zvQ == null || (list2 = c1918890zvQ.LIZIZ) == null || !CollectionsKt___CollectionsKt.contains(list2, c320230CaA.LIZ())) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            C320230CaA c320230CaA2 = (C320230CaA) next2;
            C1918890zvQ c1918890zvQ2 = this.LIZ;
            if (c1918890zvQ2 != null && (list = c1918890zvQ2.LIZJ) != null && CollectionsKt___CollectionsKt.contains(list, c320230CaA2.LIZ())) {
                arrayList3.add(next2);
            }
        }
        return new C15C7(arrayList2, mapLJFF, arrayList3);
    }

    @Override // X.InterfaceC20812616Pp
    public final String LJ(String str) {
        C16II c16ii;
        if (str == null || (c16ii = this.LIZIZ) == null) {
            return null;
        }
        return c16ii.LIZIZ(str);
    }

    public DefaultTrackManagerProvider(C1918890zvQ c1918890zvQ) {
        this.LIZ = c1918890zvQ;
    }

    @Override // X.InterfaceC20812616Pp
    public final void LIZLLL(Map<String, String> trackParams) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        for (Map.Entry<String, String> entry : trackParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            C16II c16ii = this.LIZIZ;
            if (c16ii != null) {
                c16ii.LIZ(key, value);
            }
        }
    }

    @Override // X.InterfaceC20812616Pp
    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap<String, String> mapLIZ = LIZ();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapLIZ.put(entry.getKey(), entry.getValue());
            }
        }
        C1002310c54.LIZJ(eventName, mapLIZ);
        LJIIJ(eventName, mapLIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r24, java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultTrackManagerProvider.LJIIJ(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20812616Pp
    public final void LJFF(String eventName, String str, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C605302Ho c605302Ho = this.LIZJ;
        if (c605302Ho != null) {
            HashMap<String, String> mapLIZ = LIZ();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    mapLIZ.put(key, value);
                }
            }
            c605302Ho.LIZ(eventName, str, mapLIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20812616Pp
    public final void LJIIIIZZ(String eventName, Map map, Function1 compose) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(compose, "compose");
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(compose);
        if (map == null) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = map;
        }
        c1015880cQxLIZIZ.LIZIZ(EventType.PAGE);
        c1015880cQxLIZIZ.LIZLLL(eventName, linkedHashMap);
        if (map != null) {
            LJIIJ(eventName, map);
        }
    }

    @Override // X.InterfaceC20812616Pp
    public final void LIZJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        HashMap<String, String> mapLIZLLL;
        String str3;
        JSONObject jSONObject2;
        String str4;
        String str5;
        String str6;
        C16II c16ii = this.LIZIZ;
        if (c16ii != null && c16ii.isAd()) {
            C16II c16ii2 = this.LIZIZ;
            if (c16ii2 != null) {
                mapLIZLLL = c16ii2.LIZLLL();
            } else {
                mapLIZLLL = null;
            }
            C167J c167j = C167J.LIZ;
            if (mapLIZLLL != null) {
                str3 = mapLIZLLL.get("tag");
            } else {
                str3 = null;
            }
            try {
                if (mapLIZLLL == null || (str6 = mapLIZLLL.get("ad_extra_data")) == null) {
                    str6 = "";
                }
                jSONObject2 = new JSONObject(str6);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.con.im.def13", "traade", "java/lang/Throwable", ProfileManager.VERSION);
                jSONObject2 = new JSONObject();
            }
            if (mapLIZLLL != null) {
                str4 = mapLIZLLL.get("log_extra");
                str5 = mapLIZLLL.get("value");
            } else {
                str4 = null;
                str5 = null;
            }
            c167j.getClass();
            C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
            c19810812WhLIZ.LIZ = str3;
            c19810812WhLIZ.LIZIZ = str;
            c19810812WhLIZ.LJIIIZ(str2);
            c19810812WhLIZ.LIZIZ(jSONObject2);
            c19810812WhLIZ.LJIIIIZZ(str4);
            c19810812WhLIZ.LIZJ = str5;
            c19810812WhLIZ.LJI(jSONObject);
            c19810812WhLIZ.LJIIJ(null);
        }
    }

    @Override // X.InterfaceC20812616Pp
    public final void LJII(String currentPageSessionID, Map<String, String> query, Map<String, String> map) {
        C16II defaultMobParamsGenerator;
        Intrinsics.checkNotNullParameter(currentPageSessionID, "currentPageSessionID");
        Intrinsics.checkNotNullParameter(query, "query");
        C1918890zvQ c1918890zvQ = this.LIZ;
        if (c1918890zvQ != null && c1918890zvQ.LIZ) {
            defaultMobParamsGenerator = new DefaultMobParamsGenerator();
        } else {
            defaultMobParamsGenerator = new C16II() { // from class: X.16IK
                public static final String[] LIZLLL;
                public boolean LIZ;
                public final HashMap<String, String> LIZIZ = new HashMap<>();
                public boolean LIZJ;

                @Override // X.C16II
                public final Map<String, Map<String, List<C19908512oC>>> LJFF() {
                    return null;
                }

                @Override // X.C16II
                public final HashMap<String, String> LIZLLL() {
                    return this.LIZIZ;
                }

                @Override // X.C16II
                public final boolean isAd() {
                    return this.LIZJ;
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.goo2", "getLiveRoomInfo", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    return currentRoomInfo;
                }

                static {
                    new C16IP();
                    LIZLLL = new String[]{"page_type", "channel_name", "groupon_id", "enter_from", "enter_method", "poi_id", "poi_backend_type", "poi_device_samecity", "supplier_id", "orange_website_id", "product_id", "service_type", "product", "previous_page", "enter_source", "city_code", "poi_enter_page", "home_enter_page", "activity_page_id", "activity_page_type", "activity_page_enter_page", "detail_enter_page", "client_enter_from", "detail_enter_method", "room_id", "item_id", "group_id", "author_id", "card_id", "enterprise_tab_extra", "search_params", "waiter_id", "is_preview", "is_snapshot", "is_review", "is_pop", "page", "project_enter_id", "life_share_ext"};
                }

                @Override // X.C16II
                public final String LIZIZ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return this.LIZIZ.get(key);
                }

                @Override // X.C16II
                public final void LIZ(String str, String str2) {
                    C1002370c5A.LIZIZ(str, str2, this.LIZIZ);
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.goo2", "hh5comva", "java/lang/Exception", ProfileManager.VERSION);
                            return "";
                        }
                    }
                    return str2;
                }

                /* JADX WARN: Removed duplicated region for block: B:101:0x0284  */
                /* JADX WARN: Removed duplicated region for block: B:104:0x0294  */
                /* JADX WARN: Removed duplicated region for block: B:107:0x029a  */
                /* JADX WARN: Removed duplicated region for block: B:110:0x02aa  */
                /* JADX WARN: Removed duplicated region for block: B:114:0x02b6 A[LOOP:1: B:112:0x02b0->B:114:0x02b6, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:115:0x02c6  */
                /* JADX WARN: Removed duplicated region for block: B:118:0x034a  */
                /* JADX WARN: Removed duplicated region for block: B:122:0x03be  */
                /* JADX WARN: Removed duplicated region for block: B:124:0x03c4  */
                /* JADX WARN: Removed duplicated region for block: B:128:0x04b4  */
                /* JADX WARN: Removed duplicated region for block: B:132:0x04d3  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x04d6  */
                /* JADX WARN: Removed duplicated region for block: B:137:0x04ea  */
                /* JADX WARN: Removed duplicated region for block: B:140:0x050a  */
                /* JADX WARN: Removed duplicated region for block: B:143:0x0514  */
                /* JADX WARN: Removed duplicated region for block: B:146:0x051e  */
                /* JADX WARN: Removed duplicated region for block: B:151:0x052c  */
                /* JADX WARN: Removed duplicated region for block: B:155:0x0535  */
                /* JADX WARN: Removed duplicated region for block: B:157:0x053f A[PHI: r12
                  0x053f: PHI (r12v20 java.lang.String) = (r12v8 java.lang.String), (r12v21 java.lang.String) binds: [B:180:0x05e9, B:156:0x0537] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:159:0x0545 A[PHI: r12
                  0x0545: PHI (r12v19 java.lang.String) = (r12v7 java.lang.String), (r12v8 java.lang.String), (r12v20 java.lang.String) binds: [B:178:0x05e0, B:180:0x05e9, B:158:0x0543] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:164:0x0553 A[PHI: r12
                  0x0553: PHI (r12v9 java.lang.String) = (r12v19 java.lang.String), (r12v20 java.lang.String) binds: [B:163:0x0551, B:158:0x0543] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:166:0x0559 A[PHI: r12
                  0x0559: PHI (r12v11 java.lang.String) = (r12v9 java.lang.String), (r12v19 java.lang.String) binds: [B:165:0x0557, B:163:0x0551] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:173:0x05d4  */
                /* JADX WARN: Removed duplicated region for block: B:177:0x05de  */
                /* JADX WARN: Removed duplicated region for block: B:182:0x05ed  */
                /* JADX WARN: Removed duplicated region for block: B:184:0x05f3  */
                /* JADX WARN: Removed duplicated region for block: B:187:0x05f9  */
                /* JADX WARN: Removed duplicated region for block: B:190:0x0601 A[PHI: r13
                  0x0601: PHI (r13v52 java.lang.String) = (r13v50 java.lang.String), (r13v72 java.lang.String) binds: [B:185:0x05f5, B:150:0x052a] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:207:0x0634  */
                /* JADX WARN: Removed duplicated region for block: B:208:0x0638  */
                /* JADX WARN: Removed duplicated region for block: B:209:0x063b  */
                /* JADX WARN: Removed duplicated region for block: B:210:0x0641  */
                /* JADX WARN: Removed duplicated region for block: B:212:0x0650  */
                /* JADX WARN: Removed duplicated region for block: B:221:0x06bb  */
                /* JADX WARN: Removed duplicated region for block: B:224:0x06c4  */
                /* JADX WARN: Removed duplicated region for block: B:227:0x06d1  */
                /* JADX WARN: Removed duplicated region for block: B:230:0x06e3  */
                /* JADX WARN: Removed duplicated region for block: B:234:0x06f3  */
                /* JADX WARN: Removed duplicated region for block: B:236:0x0741  */
                /* JADX WARN: Removed duplicated region for block: B:240:0x076d  */
                /* JADX WARN: Removed duplicated region for block: B:241:0x0770  */
                /* JADX WARN: Removed duplicated region for block: B:242:0x0773  */
                /* JADX WARN: Removed duplicated region for block: B:278:0x07cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:280:0x04be A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:284:0x0781 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:290:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x0136  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x013d  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x016b  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x018b  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x019d  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x01ad  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x01b0  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x01be  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x01f4  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x01fc  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x0203  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x020e  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0228  */
                @Override // X.C16II
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ(java.util.Map<java.lang.String, java.lang.String> r41, java.util.Map<java.lang.String, java.lang.String> r42) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 2028
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C16IK.LJ(java.util.Map, java.util.Map):void");
                }

                @Override // X.C16II
                public final void LIZJ(String str, String traceSessionId, Map map2) throws JSONException, NumberFormatException {
                    String str2;
                    long j;
                    JSONObject jSONObject;
                    Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                    HashMap<String, String> target = this.LIZIZ;
                    String str3 = null;
                    if (map2 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            Object key = entry.getKey();
                            if (!Intrinsics.areEqual(key, "groupon_price") && !Intrinsics.areEqual(key, "belong_poi_id")) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            String key2 = (String) entry2.getKey();
                            String str4 = (String) entry2.getValue();
                            Intrinsics.checkNotNullParameter(key2, "key");
                            Intrinsics.checkNotNullParameter(target, "target");
                            if (C16IR.LIZ(key2)) {
                                if (C16IR.LIZ(key2)) {
                                    key2 = key2.substring(3);
                                    Intrinsics.checkNotNullExpressionValue(key2, "substring(...)");
                                }
                                C1002370c5A.LIZIZ(key2, target.get(str4), target);
                            } else if (C16IR.LIZIZ(key2)) {
                                if (C16IR.LIZIZ(key2)) {
                                    key2 = key2.substring(9);
                                    Intrinsics.checkNotNullExpressionValue(key2, "substring(...)");
                                }
                                String str5 = target.get(key2);
                                C396301Ze.LIZ.getClass();
                                C1002370c5A.LIZIZ(key2, C396301Ze.LIZ(str4, str5), target);
                            } else {
                                C1002370c5A.LIZIZ(key2, str4, target);
                            }
                        }
                        str2 = (String) map2.get("groupon_price");
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        try {
                            j = Long.parseLong(str2);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.mob.goo2", "gcou1pri1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else {
                        j = 0;
                    }
                    String strLIZ = C347160DcV.LIZ(j);
                    C1002370c5A.LIZIZ("groupon_price", strLIZ, target);
                    String str6 = target.get("ad_extra_data");
                    if (str6 == null) {
                        str6 = "";
                    }
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tra16.goo.mob.goo2", "ui", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        jSONObject = new JSONObject();
                    }
                    C1002370c5A.LIZ("groupon_price", strLIZ, jSONObject);
                    target.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    String str7 = target.get("belong_poi_id");
                    if (str7 == null || str7.length() == 0) {
                        if (map2 != null) {
                            str3 = (String) map2.get("belong_poi_id");
                        }
                        C1002370c5A.LIZIZ("belong_poi_id", str3, target);
                    }
                    C1002370c5A.LIZIZ("project_enter_id", traceSessionId, target);
                    C1002370c5A.LIZIZ("biz_code", str, target);
                }
            };
        }
        defaultMobParamsGenerator.LJ(query, map);
        C605302Ho c605302Ho = new C605302Ho();
        HashMap<String, String> params = defaultMobParamsGenerator.LIZLLL();
        Intrinsics.checkNotNullParameter(params, "params");
        ((LinkedHashMap) c605302Ho.LIZ).clear();
        c605302Ho.LIZ.putAll(params);
        if (((Boolean) this.LJ.getValue()).booleanValue()) {
            c605302Ho.LIZIZ = true;
        }
        this.LIZJ = c605302Ho;
        this.LIZLLL = currentPageSessionID;
        this.LIZIZ = defaultMobParamsGenerator;
    }

    @Override // X.InterfaceC20812616Pp
    public final void LJI(String str, boolean z, Map map, Map sessionAdditionParams) {
        HashMap<String, String> mapLIZLLL;
        String str2;
        String str3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str4;
        String str5;
        String str6;
        JSONObject liveRoomInfo;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(sessionAdditionParams, "sessionAdditionParams");
        String str7 = this.LIZLLL;
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        if (z) {
            C167H.LJFF(str7);
        }
        C16II c16ii = this.LIZIZ;
        if (c16ii != null) {
            c16ii.LIZJ(str, str7, map);
        }
        C16II c16ii2 = this.LIZIZ;
        if (c16ii2 != null) {
            mapLIZLLL = c16ii2.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        HashMap map2 = new HashMap();
        if (mapLIZLLL == null || (str2 = mapLIZLLL.get("trace_session_id")) == null) {
            str2 = "";
        }
        JSONObject jSONObjectLJ = C167H.LJ(str2);
        if (jSONObjectLJ != null && (itKeys = jSONObjectLJ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C1022980ccP.LIZIZ(next, jSONObjectLJ.optString(next), map2);
            }
        }
        if (mapLIZLLL != null) {
            str3 = mapLIZLLL.get("value");
        } else {
            str3 = null;
        }
        C1022980ccP.LIZIZ("creative_id", str3, map2);
        C16II c16ii3 = this.LIZIZ;
        if (c16ii3 != null && (liveRoomInfo = c16ii3.getLiveRoomInfo()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(liveRoomInfo);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        C1022980ccP.LIZIZ("live_room_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, map2);
        if (mapLIZLLL == null || (str4 = mapLIZLLL.get("is_pop")) == null) {
            str4 = "";
        }
        C1022980ccP.LIZJ(map2, "is_pop", str4);
        if (mapLIZLLL != null && (str6 = mapLIZLLL.get("page")) != null) {
            str8 = str6;
        }
        C1022980ccP.LIZJ(map2, "page", str8);
        C1022980ccP.LIZIZ("project_enter_id", str7, map2);
        for (String str9 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ad_extra_data", "log_extra", "value", "life_initial_info", "detail_enter_method", "detail_enter_page", "life_extra_info", "has_render_by_cache", "has_render_by_cache_hook_lynx_lifecycle"})) {
            if (mapLIZLLL != null) {
                str5 = mapLIZLLL.get(str9);
            } else {
                str5 = null;
            }
            C1022980ccP.LIZIZ(str9, str5, map2);
        }
        for (Map.Entry entry : ((HashMap) sessionAdditionParams).entrySet()) {
            C1022980ccP.LIZIZ((String) entry.getKey(), (String) entry.getValue(), map2);
        }
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                String str10 = (String) entry2.getKey();
                String str11 = (String) entry2.getValue();
                Function3<String, String, String, String> function3 = DefaultMobParamsGenerator.LJI;
                C16IN.LIZIZ(str10, str11, mapLIZLLL, DefaultMobParamsGenerator.LJI, new ALambdaS1009S0100000_23(map2, (HashMap<String, String>) 5));
            }
        }
        C1022980ccP.LIZIZ("biz_code", str, map2);
        C167H.LJII(str7, map2);
    }
}
