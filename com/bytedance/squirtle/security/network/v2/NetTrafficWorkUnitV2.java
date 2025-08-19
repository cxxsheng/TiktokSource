package com.bytedance.squirtle.security.network.v2;

import X.AnonymousClass0265;
import X.AnonymousClass0267;
import X.AnonymousClass0268;
import X.C026V;
import X.C0B0Y;
import X.C1236240iAN;
import X.C1241330iIa;
import X.C1241820iJN;
import X.C1241990iJe;
import X.C1242300iK9;
import X.C1242320iKB;
import X.C1242330iKC;
import X.C1242360iKF;
import X.C1242550iKY;
import X.C2044407st;
import X.C470640IQx;
import X.InterfaceC1242780iKv;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.logbook.BoolConfigQuery;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.logbook.StringConfigQuery;
import com.bytedance.squirtle.security.network.config.NetBaseOptions;
import com.bytedance.squirtle.security.network.workflow.ActionCenter;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NetTrafficWorkUnitV2 {
    public static final Lazy LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(269));
    public static final Map<String, List<String>> LJJI = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("classifier", CollectionsKt__CollectionsKt.emptyList()));
    public static final List<String> LJJIFFI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"header", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "query", "body"});
    public long LJII;
    public Map<String, Object> LJIIJ;
    public List<AnonymousClass0265> LJIIL;
    public List<AnonymousClass0265> LJIILIIL;
    public final InterfaceC1242780iKv<?> LJIJJ;
    public final String LJIJJLI;
    public final C1242550iKY<InterfaceC1242780iKv<?>> LJIL;
    public final C1242320iKB LIZ = new C1242320iKB(null);
    public final Set<String> LIZIZ = new LinkedHashSet();
    public final Set<String> LIZJ = new LinkedHashSet();
    public final Set<String> LIZLLL = new LinkedHashSet();
    public final Set<String> LJ = new LinkedHashSet();
    public final long LJFF = System.nanoTime();
    public final long LJI = System.currentTimeMillis();
    public final Map<String, Long> LJIIIIZZ = new LinkedHashMap();
    public final Map<String, Boolean> LJIIIZ = new LinkedHashMap();
    public final Map<String, String> LJIIJJI = new LinkedHashMap();
    public final Map<String, List<AnonymousClass0265>> LJIILJJIL = new LinkedHashMap();
    public final Map<String, String> LJIILL = new LinkedHashMap();
    public String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public String LJIJ = "";
    public String LJIJI = "";

    public final Map<String, Object> LIZLLL() {
        LIZIZ(LJJI);
        Map<String, Object> mapMutableMapOf = this.LJIIJ;
        if (mapMutableMapOf == null) {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scheme", this.LJIJJ.getSchema()), TuplesKt.to("host", this.LJIJJ.getHost()), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LJIJJ.getPath()), TuplesKt.to("query", this.LJIJJ.getQueries()), TuplesKt.to("net_type", this.LJIJJ.source()), TuplesKt.to("request_headers", this.LJIJJ.getRequestHeaders()), TuplesKt.to("request_method", this.LJIJJ.LIZ()), TuplesKt.to("url", this.LJIJJ.getUrl()), TuplesKt.to("response_headers", this.LJIJJ.LJ()), TuplesKt.to("header_tags", this.LIZ.LIZ), TuplesKt.to("query_tags", this.LIZ.LIZJ), TuplesKt.to("body_tags", this.LIZ.LIZLLL));
            Map<String, ? extends Object> map = C1241330iIa.LIZIZ;
            if (map != null) {
                mapMutableMapOf.putAll(map);
            }
            this.LJIIJ = mapMutableMapOf;
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    public final C2044407st LIZ() throws JSONException {
        ?? EmptyList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C0B0Y c0b0y = (C0B0Y) ((Map) ActionCenter.LIZ.getValue()).get(it.next());
            if (c0b0y != null && new SecureRandom().nextInt(c0b0y.LIZJ()) == 0) {
                String strLIZIZ = c0b0y.LIZIZ();
                switch (strLIZIZ.hashCode()) {
                    case -934521548:
                        if (strLIZIZ.equals("report")) {
                            linkedHashSet.add("report");
                            break;
                        } else {
                            break;
                        }
                    case 99952:
                        if (strLIZIZ.equals("dye")) {
                            linkedHashSet.add("dye");
                            linkedHashSet.add("report");
                            break;
                        } else {
                            break;
                        }
                    case 3092207:
                        if (strLIZIZ.equals("drop")) {
                            linkedHashSet.add("drop");
                            linkedHashSet.add("report");
                            break;
                        } else {
                            break;
                        }
                    case 108391552:
                        if (strLIZIZ.equals("refer")) {
                            linkedHashSet.add("refer");
                            linkedHashSet.add("report");
                            break;
                        } else {
                            break;
                        }
                    case 280637090:
                        if (strLIZIZ.equals("no_cookie")) {
                            linkedHashSet.add("no_cookie");
                            linkedHashSet.add("report");
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        this.LJII = (System.nanoTime() - this.LJFF) / 1000;
        boolean z = C1236240iAN.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("net_type", this.LJIJJ.source());
        jSONObject.put("flag", this.LJIJJLI);
        jSONObject.put("detection_duration", this.LJII);
        for (Map.Entry entry : ((LinkedHashMap) this.LJIIIIZZ).entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sec_net_inspector_");
            sb.append(str);
            jSONObject.put(StringBuilderCache.release(sb), jLongValue);
        }
        C1236240iAN.LIZIZ(jSONObject, Integer.valueOf(C1241820iJN.LIZ), "security_perf_net_traffic");
        if (linkedHashSet.contains("drop")) {
            this.LJIIJJI.put("drop", "");
            LJ();
            return new C2044407st(this.LJIIJJI, this.LJIILL);
        }
        if (linkedHashSet.contains("dye")) {
            List<AnonymousClass0265> list = this.LJIIL;
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    EmptyList.add(C026V.LIZJ(((AnonymousClass0268) it2.next()).LJ));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!EmptyList.isEmpty()) {
                this.LJIIJJI.put("dye", CollectionsKt___CollectionsKt.joinToString$default(EmptyList, "|", null, null, 0, null, null, 62, null));
            }
        }
        if (linkedHashSet.contains("no_cookie")) {
            this.LJIIJJI.put("no_cookie", "");
        }
        if (linkedHashSet.contains("refer")) {
            this.LJIIJJI.put("refer", "");
        }
        if (linkedHashSet.contains("report")) {
            if (this.LJIIJJI.isEmpty()) {
                this.LJIIJJI.put("report", "");
            }
            LJ();
        }
        return new C2044407st(this.LJIIJJI, this.LJIILL);
    }

    public final void LJ() throws JSONException {
        String strLJIIJJI;
        List<AnonymousClass0265> listDistinct;
        ArrayList arrayList;
        String strCreateFailure;
        String strLIZIZ;
        NetBaseOptions netBaseOptionsLIZ = C1241330iIa.LIZ();
        ILogbookService iLogbookServiceLIZ = C1241990iJe.LIZ();
        if (iLogbookServiceLIZ == null || (strLJIIJJI = iLogbookServiceLIZ.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        Map<String, String> map = this.LJIILL;
        map.put("flag", this.LJIJJLI);
        map.put("hit_action", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) this.LJIIJJI).keySet(), "|", null, null, 0, null, null, 62, null));
        map.put("hit_strategy", CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL, "|", null, null, 0, null, null, 62, null));
        map.put("hit_rule", CollectionsKt___CollectionsKt.joinToString$default(this.LJ, "|", null, null, 0, null, null, 62, null));
        Set set = (Set) netBaseOptionsLIZ.LIZIZ.getValue();
        Set set2 = (Set) netBaseOptionsLIZ.LIZLLL.getValue();
        JSONObject jSONObject = new JSONObject();
        Map<String, List<String>> requestHeaders = this.LJIJJ.getRequestHeaders();
        if (requestHeaders == null) {
            requestHeaders = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry<String, List<String>> entry : requestHeaders.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            if (key != null) {
                String lowerCase = key.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (set.contains(lowerCase)) {
                    jSONObject.put(lowerCase, CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                if (set2.contains(lowerCase)) {
                    jSONObject.put(lowerCase, "*<redacted>*");
                }
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -1423461112) {
                    if (iHashCode != -1008619738) {
                        if (iHashCode == 1085069613 && lowerCase.equals("referer")) {
                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            if (strJoinToString$default == null) {
                                strJoinToString$default = "";
                            }
                            this.LJIIZILJ = strJoinToString$default;
                        }
                    } else if (lowerCase.equals("origin")) {
                        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        if (strJoinToString$default2 == null) {
                            strJoinToString$default2 = "";
                        }
                        this.LJIILLIIL = strJoinToString$default2;
                    }
                } else if (lowerCase.equals("accept")) {
                    String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default3 == null) {
                        strJoinToString$default3 = "";
                    }
                    this.LJIJ = strJoinToString$default3;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        map.put("origin", this.LJIILLIIL);
        map.put("referer", this.LJIIZILJ);
        map.put("accept", this.LJIJ);
        map.put("request_headers", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Set set3 = (Set) netBaseOptionsLIZ.LIZJ.getValue();
        Set set4 = (Set) netBaseOptionsLIZ.LJ.getValue();
        JSONObject jSONObject2 = new JSONObject();
        Map<String, List<String>> mapLJ = this.LJIJJ.LJ();
        if (mapLJ == null) {
            mapLJ = MapsKt__MapsKt.emptyMap();
        }
        for (Map.Entry<String, List<String>> entry2 : mapLJ.entrySet()) {
            String key2 = entry2.getKey();
            List<String> value2 = entry2.getValue();
            Locale locale2 = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.ROOT");
            if (key2 != null) {
                String lowerCase2 = key2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                if (set3.contains(lowerCase2)) {
                    jSONObject2.put(lowerCase2, CollectionsKt___CollectionsKt.joinToString$default(value2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                if (set4.contains(lowerCase2)) {
                    jSONObject2.put(lowerCase2, "*<redacted>*");
                }
                if (Intrinsics.areEqual(lowerCase2, "x-tt-logid")) {
                    String strJoinToString$default4 = CollectionsKt___CollectionsKt.joinToString$default(value2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default4 == null) {
                        strJoinToString$default4 = "";
                    }
                    this.LJIJI = strJoinToString$default4;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        map.put("response_headers", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        map.put("normalized_traffic_url", C026V.LIZJ(this.LJIJJ.getUrl()));
        map.put("logid", this.LJIJI);
        if (Intrinsics.areEqual(this.LJIJJLI, "detection")) {
            Map<String, List<AnonymousClass0265>> map2 = this.LJIILJJIL;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, (List) ((Map.Entry) it.next()).getValue());
            }
            listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList2);
        } else {
            listDistinct = this.LJIIL;
        }
        Object obj = null;
        if (listDistinct != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDistinct, 10));
            Iterator<T> it2 = listDistinct.iterator();
            while (it2.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AnonymousClass0267.LIZ((AnonymousClass0265) it2.next())));
            }
        } else {
            arrayList = null;
        }
        map.put("url_interests", String.valueOf(arrayList));
        if (Intrinsics.areEqual(this.LJIJJLI, "protection")) {
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry3 : ((LinkedHashMap) this.LJIIJJI).entrySet()) {
                String str = (String) entry3.getKey();
                Object value3 = entry3.getValue();
                int iHashCode2 = str.hashCode();
                if (iHashCode2 != 99952) {
                    if (iHashCode2 == 280637090 && str.equals("no_cookie")) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("part", "header");
                        jSONObject3.put("removeParams", "cookie");
                        arrayList3.add(jSONObject3);
                    }
                } else if (str.equals("dye")) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("part", "header");
                    JSONObject jSONObject5 = new JSONObject();
                    ILogbookService iLogbookServiceLIZ2 = C1241990iJe.LIZ();
                    if (iLogbookServiceLIZ2 == null || (strLIZIZ = iLogbookServiceLIZ2.LIZIZ(StringConfigQuery.PNSReferKey)) == null) {
                        strLIZIZ = "x-pns-refer";
                    }
                    jSONObject5.put(strLIZIZ, value3);
                    jSONObject4.put("add", jSONObject5);
                    arrayList3.add(jSONObject4);
                }
            }
            ILogbookService iLogbookServiceLIZ3 = C1241990iJe.LIZ();
            if (iLogbookServiceLIZ3 != null && iLogbookServiceLIZ3.LIZLLL(BoolConfigQuery.PNSMock)) {
                map.put("mocked_protect_actions", arrayList3.toString());
            } else {
                map.put("protect_actions", arrayList3.toString());
            }
        }
        map.put("interests", strLJIIJJI);
        Object extra = this.LJIJJ.getExtra("ttnet_log");
        if (extra instanceof String) {
            obj = extra;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            try {
                JSONObject jSONObject6 = new JSONObject(str2);
                JSONObject jSONObject7 = new JSONObject();
                Object objOpt = jSONObject6.opt("redirect_info");
                if (objOpt != null) {
                    jSONObject7.put("redirect_info", objOpt);
                }
                Object objOpt2 = jSONObject6.opt("url_dispatch");
                if (objOpt2 != null) {
                    jSONObject7.put("url_dispatch", objOpt2);
                }
                Object objOpt3 = jSONObject6.opt("tnc_etag");
                if (objOpt3 != null) {
                    jSONObject7.put("tnc_etag", objOpt3);
                }
                strCreateFailure = map.put("diagnose_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7));
                Result.m1866constructorimpl(strCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.v2.NetTrafficWorkUnitV2", "reportSelf", "java/lang/Throwable", ProfileManager.VERSION);
                strCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(strCreateFailure);
            }
            Result.m1865boximpl(strCreateFailure);
        }
        Map<String, String> map3 = this.LIZ.LIZ;
        if (map3 != null) {
            map.put("header_tags", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJI(map3)));
        }
        Map<String, String> map4 = this.LIZ.LIZJ;
        if (map4 != null) {
            map.put("query_tags", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJI(map4)));
        }
        Map<String, String> map5 = this.LIZ.LIZLLL;
        if (map5 != null) {
            map.put("body_tags", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LJI(map5)));
        }
        map.put("happen", String.valueOf(this.LJI));
    }

    public static JSONObject LJI(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public final boolean LIZIZ(Map<String, ? extends List<String>> map) {
        for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            int iHashCode = key.hashCode();
            if (iHashCode != -281470431) {
                boolean z = false;
                List<AnonymousClass0265> listLJII = null;
                if (iHashCode != 99952) {
                    if (iHashCode == 108391552 && key.equals("refer")) {
                        if (this.LJIILIIL == null && C1241990iJe.LIZ() != null) {
                            ILogbookService iLogbookServiceLIZ = C1241990iJe.LIZ();
                            if (iLogbookServiceLIZ != null) {
                                listLJII = iLogbookServiceLIZ.LJII(C1242300iK9.LIZ(this.LJIJJ));
                            }
                            this.LJIILIIL = listLJII;
                        }
                        List<AnonymousClass0265> list = this.LJIILIIL;
                        if (list == null || list.isEmpty()) {
                            z = true;
                        }
                        return !z;
                    }
                } else if (key.equals("dye")) {
                    if (this.LJIIL == null && C1241990iJe.LIZ() != null) {
                        ILogbookService iLogbookServiceLIZ2 = C1241990iJe.LIZ();
                        if (iLogbookServiceLIZ2 != null) {
                            listLJII = iLogbookServiceLIZ2.LJIIIZ(C1242300iK9.LIZ(this.LJIJJ));
                        }
                        this.LJIIL = listLJII;
                    }
                    List<AnonymousClass0265> list2 = this.LJIIL;
                    if (list2 == null || list2.isEmpty()) {
                        z = true;
                    }
                    return !z;
                }
            } else if (key.equals("classifier")) {
                if (value == null || value.contains("all")) {
                    value = LJJIFFI;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (!this.LIZIZ.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                this.LIZIZ.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    Object objLIZ = C1242360iKF.LIZ(this.LJIL, arrayList);
                    if (objLIZ != null) {
                        Map map2 = (Map) objLIZ;
                        Map<String, String> map3 = (Map) map2.get("header");
                        if (map3 != null) {
                            this.LIZ.LIZ = map3;
                        }
                        Map<String, String> map4 = (Map) map2.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                        if (map4 != null) {
                            this.LIZ.LIZIZ = map4;
                        }
                        Map<String, String> map5 = (Map) map2.get("query");
                        if (map5 != null) {
                            this.LIZ.LIZJ = map5;
                        }
                        Map<String, String> map6 = (Map) map2.get("body");
                        if (map6 != null) {
                            this.LIZ.LIZLLL = map6;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.collections.Map<kotlin.String, kotlin.String>>");
                    }
                }
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0228, code lost:
    
        if (LJFF(r4.LJIIIZ(), LIZLLL()) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0150, code lost:
    
        if (r0.isEmpty() == false) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C1242330iKC r12) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2.LIZJ(X.0iKC):boolean");
    }

    public static boolean LJFF(C470640IQx c470640IQx, Map map) {
        if (!SecRulerAdapter.LIZJ.LIZ(c470640IQx.LIZ(), map)) {
            return false;
        }
        List<C470640IQx> listLIZIZ = c470640IQx.LIZIZ();
        if (listLIZIZ == null || listLIZIZ.isEmpty()) {
            return true;
        }
        Iterator<C470640IQx> it = c470640IQx.LIZIZ().iterator();
        while (it.hasNext()) {
            if (LJFF(it.next(), map)) {
                return true;
            }
        }
        return false;
    }

    public NetTrafficWorkUnitV2(C1242330iKC c1242330iKC, InterfaceC1242780iKv<?> interfaceC1242780iKv, String str, C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        this.LJIJJ = interfaceC1242780iKv;
        this.LJIJJLI = str;
        this.LJIL = c1242550iKY;
    }
}
