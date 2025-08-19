package com.bytedance.locallife.pdp.container.impl;

import X.C1015280cPz;
import X.C1015710cQg;
import X.C1015810cQq;
import X.C1022990ccQ;
import X.C15C7;
import X.C160N;
import X.C16IH;
import X.C16IM;
import X.C16PK;
import X.C1907370zcq;
import X.C1918880zvP;
import X.C19908512oC;
import X.C320230CaA;
import X.InterfaceC1493080oqd;
import X.InterfaceC20812516Po;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.mob.EventType;
import com.bytedance.locallife.pdp.mob.DefaultMobParamsGenerator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class DefaultTrackManagerProvider implements InterfaceC20812516Po {
    public static final String[] LJII = {"room_id", "enter_from_merge", "anchor_id", "enter_method", "request_id", "action_type", "video_id", "is_other_channel", "creative_id", "log_extra"};
    public final C1918880zvP LIZ;
    public C16IH LIZIZ;
    public C1907370zcq LIZJ;
    public String LIZLLL;
    public JSONObject LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(197));
    public boolean LJI;

    @Override // X.InterfaceC20812516Po
    public final HashMap<String, String> LIZ() {
        HashMap<String, String> map;
        C16IH c16ih = this.LIZIZ;
        if (c16ih == null || (map = c16ih.LIZLLL()) == null) {
            map = new HashMap<>();
        }
        return new HashMap<>(map);
    }

    @Override // X.InterfaceC20812516Po
    public final C15C7 LJIIIZ() {
        Map<String, Map<String, List<C19908512oC>>> mapLJFF;
        List<String> list;
        List<String> list2;
        C16IH c16ih = this.LIZIZ;
        if (c16ih == null || (mapLJFF = c16ih.LJFF()) == null) {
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
            C1918880zvP c1918880zvP = this.LIZ;
            if (c1918880zvP == null || (list2 = c1918880zvP.LIZIZ) == null || !CollectionsKt___CollectionsKt.contains(list2, c320230CaA.LIZ())) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            C320230CaA c320230CaA2 = (C320230CaA) next2;
            C1918880zvP c1918880zvP2 = this.LIZ;
            if (c1918880zvP2 != null && (list = c1918880zvP2.LIZJ) != null && CollectionsKt___CollectionsKt.contains(list, c320230CaA2.LIZ())) {
                arrayList3.add(next2);
            }
        }
        return new C15C7(arrayList2, mapLJFF, arrayList3);
    }

    @Override // X.InterfaceC20812516Po
    public final String LJ(String str) {
        C16IH c16ih;
        if (str == null || (c16ih = this.LIZIZ) == null) {
            return null;
        }
        return c16ih.LIZIZ(str);
    }

    public DefaultTrackManagerProvider(C1918880zvP c1918880zvP) {
        this.LIZ = c1918880zvP;
    }

    @Override // X.InterfaceC20812516Po
    public final void LIZLLL(Map<String, String> trackParams) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        for (Map.Entry<String, String> entry : trackParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            C16IH c16ih = this.LIZIZ;
            if (c16ih != null) {
                c16ih.LIZ(key, value);
            }
        }
    }

    @Override // X.InterfaceC20812516Po
    public final void LIZIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap<String, String> mapLIZ = LIZ();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapLIZ.put(entry.getKey(), entry.getValue());
            }
        }
        C1015280cPz.LIZJ(eventName, mapLIZ);
        LJIIJ(eventName, mapLIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r24, java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.impl.DefaultTrackManagerProvider.LJIIJ(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20812516Po
    public final void LJFF(String eventName, String str, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1907370zcq c1907370zcq = this.LIZJ;
        if (c1907370zcq != null) {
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
            c1907370zcq.LIZ(eventName, str, mapLIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20812516Po
    public final void LJIIIIZZ(String eventName, Map map, Function1 compose) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(compose, "compose");
        C1015810cQq c1015810cQqLIZIZ = new C1015710cQg(null).LIZ().LIZIZ(compose);
        if (map == null) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = map;
        }
        c1015810cQqLIZIZ.LIZIZ(EventType.PAGE);
        c1015810cQqLIZIZ.LIZLLL(eventName, linkedHashMap);
        if (map != null) {
            LJIIJ(eventName, map);
        }
    }

    @Override // X.InterfaceC20812516Po
    public final void LIZJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        HashMap<String, String> mapLIZLLL;
        String str3;
        JSONObject jSONObject2;
        String str4;
        String str5;
        C16IH c16ih = this.LIZIZ;
        if (c16ih != null && c16ih.isAd()) {
            C16IH c16ih2 = this.LIZIZ;
            String str6 = null;
            if (c16ih2 != null) {
                mapLIZLLL = c16ih2.LIZLLL();
            } else {
                mapLIZLLL = null;
            }
            C160N c160nLIZ = HostServiceUtilsKt.LJII().LIZ();
            if (c160nLIZ != null) {
                if (mapLIZLLL != null) {
                    str3 = mapLIZLLL.get("tag");
                } else {
                    str3 = null;
                }
                try {
                    if (mapLIZLLL == null || (str5 = mapLIZLLL.get("ad_extra_data")) == null) {
                        str5 = "";
                    }
                    jSONObject2 = new JSONObject(str5);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.pd.con.im.def13", "traade", "java/lang/Throwable", ProfileManager.VERSION);
                    jSONObject2 = new JSONObject();
                }
                if (mapLIZLLL != null) {
                    str4 = mapLIZLLL.get("log_extra");
                    str6 = mapLIZLLL.get("value");
                } else {
                    str4 = null;
                }
                c160nLIZ.LIZ(str3, str, str2, jSONObject2, str4, str6, jSONObject);
            }
        }
    }

    @Override // X.InterfaceC20812516Po
    public final void LJII(String currentPageSessionID, Map<String, String> query, Map<String, String> map) {
        C16IH defaultMobParamsGenerator;
        JSONObject jSONObjectLIZJ;
        JSONObject liveRoomInfo;
        Intrinsics.checkNotNullParameter(currentPageSessionID, "currentPageSessionID");
        Intrinsics.checkNotNullParameter(query, "query");
        LinkedHashMap linkedHashMap = (LinkedHashMap) query;
        this.LJI = Intrinsics.areEqual(linkedHashMap.get("enter_from"), "livebroadcasting");
        C1918880zvP c1918880zvP = this.LIZ;
        if (c1918880zvP != null && c1918880zvP.LIZ) {
            defaultMobParamsGenerator = new DefaultMobParamsGenerator();
        } else {
            defaultMobParamsGenerator = new C16IH() { // from class: X.16IL
                public static final String[] LIZLLL;
                public static final String[] LJ;
                public boolean LIZ;
                public final HashMap<String, String> LIZIZ = new HashMap<>();
                public boolean LIZJ;

                @Override // X.C16IH
                public final Map<String, Map<String, List<C19908512oC>>> LJFF() {
                    return null;
                }

                @Override // X.C16IH
                public final HashMap<String, String> LIZLLL() {
                    return this.LIZIZ;
                }

                @Override // X.C16IH
                public final boolean isAd() {
                    return this.LIZJ;
                }

                /* JADX WARN: Removed duplicated region for block: B:104:0x0231  */
                /* JADX WARN: Removed duplicated region for block: B:124:0x02de  */
                /* JADX WARN: Removed duplicated region for block: B:127:0x02f0  */
                /* JADX WARN: Removed duplicated region for block: B:130:0x02f6  */
                /* JADX WARN: Removed duplicated region for block: B:133:0x0303  */
                /* JADX WARN: Removed duplicated region for block: B:137:0x030f A[LOOP:2: B:135:0x0309->B:137:0x030f, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:138:0x031e  */
                /* JADX WARN: Removed duplicated region for block: B:141:0x039d  */
                /* JADX WARN: Removed duplicated region for block: B:145:0x040e  */
                /* JADX WARN: Removed duplicated region for block: B:147:0x0414  */
                /* JADX WARN: Removed duplicated region for block: B:151:0x0508  */
                /* JADX WARN: Removed duplicated region for block: B:155:0x0526  */
                /* JADX WARN: Removed duplicated region for block: B:157:0x0529  */
                /* JADX WARN: Removed duplicated region for block: B:160:0x053d  */
                /* JADX WARN: Removed duplicated region for block: B:163:0x0565  */
                /* JADX WARN: Removed duplicated region for block: B:169:0x057d  */
                /* JADX WARN: Removed duplicated region for block: B:174:0x058b  */
                /* JADX WARN: Removed duplicated region for block: B:178:0x0594  */
                /* JADX WARN: Removed duplicated region for block: B:180:0x059e A[PHI: r12
                  0x059e: PHI (r12v17 java.lang.String) = (r12v6 java.lang.String), (r12v18 java.lang.String) binds: [B:203:0x063e, B:179:0x0596] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:182:0x05a4 A[PHI: r12
                  0x05a4: PHI (r12v16 java.lang.String) = (r12v5 java.lang.String), (r12v6 java.lang.String), (r12v17 java.lang.String) binds: [B:201:0x0635, B:203:0x063e, B:181:0x05a2] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:187:0x05b2 A[PHI: r12
                  0x05b2: PHI (r12v7 java.lang.String) = (r12v16 java.lang.String), (r12v17 java.lang.String) binds: [B:186:0x05b0, B:181:0x05a2] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:189:0x05b8 A[PHI: r12
                  0x05b8: PHI (r12v9 java.lang.String) = (r12v7 java.lang.String), (r12v16 java.lang.String) binds: [B:188:0x05b6, B:186:0x05b0] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:196:0x0628  */
                /* JADX WARN: Removed duplicated region for block: B:200:0x0633  */
                /* JADX WARN: Removed duplicated region for block: B:205:0x0642  */
                /* JADX WARN: Removed duplicated region for block: B:207:0x0648  */
                /* JADX WARN: Removed duplicated region for block: B:210:0x064e  */
                /* JADX WARN: Removed duplicated region for block: B:213:0x0656 A[PHI: r13
                  0x0656: PHI (r13v8 java.lang.String) = (r13v6 java.lang.String), (r13v14 java.lang.String) binds: [B:208:0x064a, B:173:0x0589] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:235:0x0694  */
                /* JADX WARN: Removed duplicated region for block: B:244:0x06b3  */
                /* JADX WARN: Removed duplicated region for block: B:245:0x06b9  */
                /* JADX WARN: Removed duplicated region for block: B:247:0x06c8  */
                /* JADX WARN: Removed duplicated region for block: B:256:0x0735  */
                /* JADX WARN: Removed duplicated region for block: B:259:0x0740  */
                /* JADX WARN: Removed duplicated region for block: B:262:0x074d  */
                /* JADX WARN: Removed duplicated region for block: B:265:0x075f  */
                /* JADX WARN: Removed duplicated region for block: B:269:0x076e  */
                /* JADX WARN: Removed duplicated region for block: B:271:0x07bc  */
                /* JADX WARN: Removed duplicated region for block: B:275:0x07e8  */
                /* JADX WARN: Removed duplicated region for block: B:276:0x07eb  */
                /* JADX WARN: Removed duplicated region for block: B:294:0x084f A[Catch: Exception -> 0x085f, TryCatch #0 {Exception -> 0x085f, blocks: (B:292:0x0845, B:294:0x084f), top: B:299:0x0845 }] */
                /* JADX WARN: Removed duplicated region for block: B:301:0x07f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:307:0x0511 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0146  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x0174  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x0194  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x01a6  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x01ad  */
                /* JADX WARN: Removed duplicated region for block: B:77:0x01b6  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x01b9  */
                /* JADX WARN: Removed duplicated region for block: B:80:0x01c7  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x01fd  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x0205  */
                /* JADX WARN: Removed duplicated region for block: B:97:0x020c  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x0217  */
                @Override // X.C16IH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJ(java.util.Map<java.lang.String, java.lang.String> r43, java.util.Map<java.lang.String, java.lang.String> r44) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 2150
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C16IL.LJ(java.util.Map, java.util.Map):void");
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

                static {
                    new C16IO();
                    LIZLLL = new String[]{"page_type", "channel_name", "groupon_id", "enter_from", "enter_method", "poi_id", "poi_backend_type", "poi_device_samecity", "supplier_id", "orange_website_id", "product_id", "service_type", "product", "previous_page", "enter_source", "city_code", "poi_enter_page", "home_enter_page", "activity_page_id", "activity_page_type", "activity_page_enter_page", "detail_enter_page", "client_enter_from", "detail_enter_method", "room_id", "item_id", "group_id", "author_id", "card_id", "enterprise_tab_extra", "search_params", "waiter_id", "is_preview", "is_snapshot", "is_review", "is_pop", "page", "project_enter_id", "life_share_ext"};
                    LJ = new String[]{"room_id", "enter_from_merge", "anchor_id", "enter_method", "request_id", "action_type", "video_id", "is_other_channel"};
                }

                @Override // X.C16IH
                public final String LIZIZ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return this.LIZIZ.get(key);
                }

                @Override // X.C16IH
                public final void LIZ(String str, String str2) {
                    C1022990ccQ.LIZJ(str, str2, this.LIZIZ);
                }

                public final String LJI(String str, String str2) throws JSONException {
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
                            CatcherTrace.reportThrowable(e, "c.b.lo.pd.mob.goo2", "hh5comva", "java/lang/Exception", ProfileManager.VERSION);
                            return "";
                        }
                    }
                    return str2;
                }

                @Override // X.C16IH
                public final void LIZJ(String str, String traceSessionId, Map map2) throws NumberFormatException {
                    String str2;
                    long j;
                    JSONObject jSONObject;
                    Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
                    HashMap<String, String> target = this.LIZIZ;
                    String str3 = null;
                    if (map2 != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            Object key = entry.getKey();
                            if (!Intrinsics.areEqual(key, "groupon_price") && !Intrinsics.areEqual(key, "belong_poi_id")) {
                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                            String key2 = (String) entry2.getKey();
                            String str4 = (String) entry2.getValue();
                            Intrinsics.checkNotNullParameter(key2, "key");
                            Intrinsics.checkNotNullParameter(target, "target");
                            if (C16IQ.LIZ(key2)) {
                                if (C16IQ.LIZ(key2)) {
                                    key2 = key2.substring(3);
                                    Intrinsics.checkNotNullExpressionValue(key2, "substring(...)");
                                }
                                C1022990ccQ.LIZJ(key2, target.get(str4), target);
                            } else if (C16IQ.LIZIZ(key2)) {
                                if (C16IQ.LIZIZ(key2)) {
                                    key2 = key2.substring(9);
                                    Intrinsics.checkNotNullExpressionValue(key2, "substring(...)");
                                }
                                String str5 = target.get(key2);
                                C396201Zd.LIZ.getClass();
                                C1022990ccQ.LIZJ(key2, C396201Zd.LIZ(str4, str5), target);
                            } else {
                                C1022990ccQ.LIZJ(key2, str4, target);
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
                            CatcherTrace.reportThrowable(e, "c.b.lo.pd.mob.goo2", "gcou1pri1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else {
                        j = 0;
                    }
                    String strLIZ = C347160DcV.LIZ(j);
                    C1022990ccQ.LIZJ("groupon_price", strLIZ, target);
                    String str6 = target.get("ad_extra_data");
                    if (str6 == null) {
                        str6 = "";
                    }
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.pd.mob.goo2", "ui", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        jSONObject = new JSONObject();
                    }
                    C1022990ccQ.LIZIZ("groupon_price", strLIZ, jSONObject);
                    target.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    String str7 = target.get("belong_poi_id");
                    if (str7 == null || str7.length() == 0) {
                        if (map2 != null) {
                            str3 = (String) map2.get("belong_poi_id");
                        }
                        C1022990ccQ.LIZJ("belong_poi_id", str3, target);
                    }
                    C1022990ccQ.LIZJ("project_enter_id", traceSessionId, target);
                    C1022990ccQ.LIZJ("biz_code", str, target);
                }
            };
        }
        defaultMobParamsGenerator.LJ(query, map);
        C1907370zcq c1907370zcq = new C1907370zcq();
        HashMap<String, String> params = defaultMobParamsGenerator.LIZLLL();
        Intrinsics.checkNotNullParameter(params, "params");
        ((LinkedHashMap) c1907370zcq.LIZ).clear();
        c1907370zcq.LIZ.putAll(params);
        if (((Boolean) this.LJFF.getValue()).booleanValue()) {
            c1907370zcq.LIZIZ = true;
        }
        this.LIZJ = c1907370zcq;
        this.LIZLLL = currentPageSessionID;
        this.LIZIZ = defaultMobParamsGenerator;
        JSONObject jSONObject = new JSONObject();
        String str = (String) linkedHashMap.get("trace_session_id");
        if (str != null) {
            jSONObjectLIZJ = HostServiceUtilsKt.LJJJJL().LIZJ(str);
        } else {
            jSONObjectLIZJ = null;
        }
        C16IH c16ih = this.LIZIZ;
        if (c16ih != null) {
            liveRoomInfo = c16ih.getLiveRoomInfo();
        } else {
            liveRoomInfo = null;
        }
        for (String str2 : LJII) {
            Object objOptString = linkedHashMap.get(str2);
            if (objOptString == null && (jSONObjectLIZJ == null || (objOptString = jSONObjectLIZJ.optString(str2)) == null)) {
                if (liveRoomInfo != null) {
                    objOptString = liveRoomInfo.optString(str2);
                } else {
                    objOptString = null;
                }
            }
            C1022990ccQ.LIZIZ(str2, objOptString, jSONObject);
        }
        this.LJ = jSONObject;
    }

    @Override // X.InterfaceC20812516Po
    public final void LJI(String str, boolean z, Map map, Map sessionAdditionParams) {
        boolean z2;
        HashMap<String, String> mapLIZLLL;
        String str2;
        String str3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject liveRoomInfo;
        String str4;
        String str5;
        String str6;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(sessionAdditionParams, "sessionAdditionParams");
        String str7 = this.LIZLLL;
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        if (C16PK.LIZLLL() && this.LJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            HostServiceUtilsKt.LJJJJL().LIZIZ(str7);
        }
        C16IH c16ih = this.LIZIZ;
        if (c16ih != null) {
            c16ih.LIZJ(str, str7, map);
        }
        C16IH c16ih2 = this.LIZIZ;
        if (c16ih2 != null) {
            mapLIZLLL = c16ih2.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        InterfaceC1493080oqd interfaceC1493080oqdLJJJJL = HostServiceUtilsKt.LJJJJL();
        HashMap<String, String> map2 = new HashMap<>();
        InterfaceC1493080oqd interfaceC1493080oqdLJJJJL2 = HostServiceUtilsKt.LJJJJL();
        if (mapLIZLLL == null || (str2 = mapLIZLLL.get("trace_session_id")) == null) {
            str2 = "";
        }
        JSONObject jSONObjectLIZJ = interfaceC1493080oqdLJJJJL2.LIZJ(str2);
        if (jSONObjectLIZJ != null && (itKeys = jSONObjectLIZJ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C1022990ccQ.LIZJ(next, jSONObjectLIZJ.optString(next), map2);
            }
        }
        if (mapLIZLLL != null) {
            str3 = mapLIZLLL.get("value");
        } else {
            str3 = null;
        }
        C1022990ccQ.LIZJ("creative_id", str3, map2);
        if (z2) {
            JSONObject jSONObject = this.LJ;
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            C1022990ccQ.LIZJ("live_room_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, map2);
        } else {
            C16IH c16ih3 = this.LIZIZ;
            if (c16ih3 != null && (liveRoomInfo = c16ih3.getLiveRoomInfo()) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(liveRoomInfo);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            C1022990ccQ.LIZJ("live_room_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, map2);
        }
        if (mapLIZLLL == null || (str4 = mapLIZLLL.get("is_pop")) == null) {
            str4 = "";
        }
        C1022990ccQ.LIZLLL(map2, "is_pop", str4);
        if (mapLIZLLL != null && (str6 = mapLIZLLL.get("page")) != null) {
            str8 = str6;
        }
        C1022990ccQ.LIZLLL(map2, "page", str8);
        C1022990ccQ.LIZJ("project_enter_id", str7, map2);
        for (String str9 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ad_extra_data", "log_extra", "value", "life_initial_info", "detail_enter_method", "detail_enter_page", "life_extra_info", "has_render_by_cache", "has_render_by_cache_hook_lynx_lifecycle"})) {
            if (mapLIZLLL != null) {
                str5 = mapLIZLLL.get(str9);
            } else {
                str5 = null;
            }
            C1022990ccQ.LIZJ(str9, str5, map2);
        }
        for (Map.Entry entry : ((HashMap) sessionAdditionParams).entrySet()) {
            C1022990ccQ.LIZJ((String) entry.getKey(), (String) entry.getValue(), map2);
        }
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                String str10 = (String) entry2.getKey();
                String str11 = (String) entry2.getValue();
                Function3<String, String, String, String> function3 = DefaultMobParamsGenerator.LJI;
                C16IM.LIZIZ(str10, str11, mapLIZLLL, DefaultMobParamsGenerator.LJI, new ALambdaS1009S0100000_23(map2, (HashMap<String, String>) 1));
            }
        }
        C1022990ccQ.LIZJ("biz_code", str, map2);
        interfaceC1493080oqdLJJJJL.LJI(str7, map2, null);
    }
}
