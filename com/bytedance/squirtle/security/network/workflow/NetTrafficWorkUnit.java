package com.bytedance.squirtle.security.network.workflow;

import X.AnonymousClass0265;
import X.AnonymousClass0267;
import X.AnonymousClass0268;
import X.C026V;
import X.C0B0Y;
import X.C1236240iAN;
import X.C1241330iIa;
import X.C1241820iJN;
import X.C1242320iKB;
import X.C1242330iKC;
import X.C470640IQx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.logbook.BoolConfigQuery;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.logbook.StringConfigQuery;
import com.bytedance.squirtle.security.network.config.NetBaseOptions;
import com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent;
import com.bytedance.squirtle.security.network.workflow.plugin.ClassifierEnvPlugin;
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
public final class NetTrafficWorkUnit {
    public static final Map<String, List<String>> LJIL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("classifier", CollectionsKt__CollectionsKt.emptyList()));
    public static final List<String> LJJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"header", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "query", "body"});
    public long LJII;
    public Map<String, Object> LJIIJ;
    public List<AnonymousClass0265> LJIIL;
    public List<AnonymousClass0265> LJIILIIL;
    public final NetTrafficEvent LJIJJ;
    public final String LJIJJLI;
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
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(277));
    public String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public String LJIJ = "";
    public String LJIJI = "";

    public final ILogbookService LIZJ() {
        return (ILogbookService) this.LJIILL.getValue();
    }

    public final Map<String, Object> LJ() {
        LIZIZ(LJIL);
        Map<String, Object> mapMutableMapOf = this.LJIIJ;
        if (mapMutableMapOf == null) {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scheme", this.LJIJJ.LJI), TuplesKt.to("host", this.LJIJJ.LJII), TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LJIJJ.LJIIJ), TuplesKt.to("query", this.LJIJJ.LJIIIIZZ), TuplesKt.to("net_type", this.LJIJJ.LIZLLL), TuplesKt.to("request_headers", this.LJIJJ.LJFF), TuplesKt.to("request_method", this.LJIJJ.LJ), TuplesKt.to("url", this.LJIJJ.LIZ.getValue()), TuplesKt.to("response_headers", this.LJIJJ.LJIIL), TuplesKt.to("header_tags", this.LIZ.LIZ), TuplesKt.to("query_tags", this.LIZ.LIZJ), TuplesKt.to("body_tags", this.LIZ.LIZLLL));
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
    public final Map<String, String> LIZ() throws JSONException {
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
        jSONObject.put("net_type", this.LJIJJ.LIZLLL);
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
            LJFF();
            return this.LJIIJJI;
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
            LJFF();
        }
        return this.LJIIJJI;
    }

    public final void LJFF() throws JSONException {
        String strLJIIJJI;
        List<AnonymousClass0265> listDistinct;
        ArrayList arrayList;
        String strLIZIZ;
        NetBaseOptions netBaseOptionsLIZ = C1241330iIa.LIZ();
        ILogbookService iLogbookServiceLIZJ = LIZJ();
        if (iLogbookServiceLIZJ == null || (strLJIIJJI = iLogbookServiceLIZJ.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        boolean z = C1236240iAN.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("traffic_url_host", this.LJIJJ.LJII);
        jSONObject.put("traffic_url_path", this.LJIJJ.LJIIJ);
        jSONObject.put("flag", this.LJIJJLI);
        jSONObject.put("hit_action", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) this.LJIIJJI).keySet(), "|", null, null, 0, null, null, 62, null));
        jSONObject.put("hit_strategy", CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL, "|", null, null, 0, null, null, 62, null));
        jSONObject.put("hit_rule", CollectionsKt___CollectionsKt.joinToString$default(this.LJ, "|", null, null, 0, null, null, 62, null));
        jSONObject.put("net_type", this.LJIJJ.LIZLLL);
        jSONObject.put("purified_url", this.LJIJJ.LIZIZ.getValue());
        jSONObject.put("url", this.LJIJJ.LIZ.getValue());
        jSONObject.put("request_method", this.LJIJJ.LJ);
        Set set = (Set) netBaseOptionsLIZ.LIZIZ.getValue();
        Set set2 = (Set) netBaseOptionsLIZ.LIZLLL.getValue();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, List<String>> entry : this.LJIJJ.LJFF.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            if (key != null) {
                String lowerCase = key.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (set.contains(lowerCase)) {
                    jSONObject2.put(lowerCase, CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                if (set2.contains(lowerCase)) {
                    jSONObject2.put(lowerCase, "*<redacted>*");
                }
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -1423461112) {
                    if (iHashCode != -1008619738) {
                        if (iHashCode == 1085069613 && lowerCase.equals("referer")) {
                            this.LJIIZILJ = CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        }
                    } else if (lowerCase.equals("origin")) {
                        this.LJIILLIIL = CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    }
                } else if (lowerCase.equals("accept")) {
                    this.LJIJ = CollectionsKt___CollectionsKt.joinToString$default(value, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        jSONObject.put("origin", this.LJIILLIIL);
        jSONObject.put("referer", this.LJIIZILJ);
        jSONObject.put("accept", this.LJIJ);
        jSONObject.put("response_status_code", this.LJIJJ.LJIIJJI);
        jSONObject.put("request_headers", jSONObject2);
        Set set3 = (Set) netBaseOptionsLIZ.LIZJ.getValue();
        Set set4 = (Set) netBaseOptionsLIZ.LJ.getValue();
        JSONObject jSONObject3 = new JSONObject();
        for (Map.Entry<String, List<String>> entry2 : this.LJIJJ.LJIIL.entrySet()) {
            String key2 = entry2.getKey();
            List<String> value2 = entry2.getValue();
            Locale locale2 = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale2, "Locale.ROOT");
            if (key2 != null) {
                String lowerCase2 = key2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                if (set3.contains(lowerCase2)) {
                    jSONObject3.put(lowerCase2, CollectionsKt___CollectionsKt.joinToString$default(value2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                if (set4.contains(lowerCase2)) {
                    jSONObject3.put(lowerCase2, "*<redacted>*");
                }
                if (Intrinsics.areEqual(lowerCase2, "x-tt-logid")) {
                    this.LJIJI = CollectionsKt___CollectionsKt.joinToString$default(value2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        jSONObject.put("response_headers", jSONObject3);
        jSONObject.put("normalized_traffic_url", C026V.LIZJ((String) this.LJIJJ.LIZ.getValue()));
        jSONObject.put("logid", this.LJIJI);
        if (Intrinsics.areEqual(this.LJIJJLI, "detection")) {
            Map<String, List<AnonymousClass0265>> map = this.LJIILJJIL;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, (List) ((Map.Entry) it.next()).getValue());
            }
            listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList2);
        } else {
            listDistinct = this.LJIIL;
        }
        if (listDistinct != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDistinct, 10));
            Iterator<T> it2 = listDistinct.iterator();
            while (it2.hasNext()) {
                arrayList.add(AnonymousClass0267.LIZ((AnonymousClass0265) it2.next()));
            }
        } else {
            arrayList = null;
        }
        jSONObject.put("url_interests", arrayList);
        if (Intrinsics.areEqual(this.LJIJJLI, "protection")) {
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry entry3 : ((LinkedHashMap) this.LJIIJJI).entrySet()) {
                String str = (String) entry3.getKey();
                Object value3 = entry3.getValue();
                int iHashCode2 = str.hashCode();
                if (iHashCode2 != 99952) {
                    if (iHashCode2 == 280637090 && str.equals("no_cookie")) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("part", "header");
                        jSONObject4.put("removeParams", "cookie");
                        arrayList3.add(jSONObject4);
                    }
                } else if (str.equals("dye")) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("part", "header");
                    JSONObject jSONObject6 = new JSONObject();
                    ILogbookService iLogbookServiceLIZJ2 = LIZJ();
                    if (iLogbookServiceLIZJ2 == null || (strLIZIZ = iLogbookServiceLIZJ2.LIZIZ(StringConfigQuery.PNSReferKey)) == null) {
                        strLIZIZ = "x-pns-refer";
                    }
                    jSONObject6.put(strLIZIZ, value3);
                    jSONObject5.put("add", jSONObject6);
                    arrayList3.add(jSONObject5);
                }
            }
            ILogbookService iLogbookServiceLIZJ3 = LIZJ();
            if (iLogbookServiceLIZJ3 != null && iLogbookServiceLIZJ3.LIZLLL(BoolConfigQuery.PNSMock)) {
                jSONObject.put("mocked_protect_actions", arrayList3);
            } else {
                jSONObject.put("protect_actions", arrayList3);
            }
        }
        if (this.LJIJJ.LJIILIIL.length() > 0) {
            try {
                JSONObject jSONObject7 = new JSONObject(this.LJIJJ.LJIILIIL);
                JSONObject jSONObject8 = new JSONObject();
                Object objOpt = jSONObject7.opt("redirect_info");
                if (objOpt != null) {
                    jSONObject8.put("redirect_info", objOpt);
                }
                Object objOpt2 = jSONObject7.opt("url_dispatch");
                if (objOpt2 != null) {
                    jSONObject8.put("url_dispatch", objOpt2);
                }
                Object objOpt3 = jSONObject7.opt("tnc_etag");
                if (objOpt3 != null) {
                    jSONObject8.put("tnc_etag", objOpt3);
                }
                Result.m1866constructorimpl(jSONObject.put("diagnose_log", jSONObject8));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.wor13.NetTrafficWorkUnit", "reportSelf", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Map<String, String> map2 = this.LIZ.LIZ;
        if (map2 != null) {
            jSONObject.put("header_tags", LJII(map2));
        }
        Map<String, String> map3 = this.LIZ.LIZJ;
        if (map3 != null) {
            jSONObject.put("query_tags", LJII(map3));
        }
        Map<String, String> map4 = this.LIZ.LIZLLL;
        if (map4 != null) {
            jSONObject.put("body_tags", LJII(map4));
        }
        jSONObject.put("happen", this.LJI);
        jSONObject.put("interests", strLJIIJJI);
        C1236240iAN.LIZLLL(1, "network_atk", jSONObject);
    }

    public static JSONObject LJII(Map map) throws JSONException {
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
                        if (this.LJIILIIL == null && LIZJ() != null) {
                            ILogbookService iLogbookServiceLIZJ = LIZJ();
                            if (iLogbookServiceLIZJ != null) {
                                listLJII = iLogbookServiceLIZJ.LJII((String) this.LJIJJ.LIZJ.getValue());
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
                    if (this.LJIIL == null && LIZJ() != null) {
                        ILogbookService iLogbookServiceLIZJ2 = LIZJ();
                        if (iLogbookServiceLIZJ2 != null) {
                            listLJII = iLogbookServiceLIZJ2.LJIIIZ((String) this.LJIJJ.LIZJ.getValue());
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
                    value = LJJ;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (!this.LIZIZ.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                this.LIZIZ.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    Object objLIZ = ClassifierEnvPlugin.LIZ(this.LJIJJ, arrayList);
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

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0214, code lost:
    
        if (LJI(r4.LJIIIZ(), LJ()) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0144, code lost:
    
        if (r0.isEmpty() == false) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(X.C1242330iKC r12) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit.LIZLLL(X.0iKC):boolean");
    }

    public static boolean LJI(C470640IQx c470640IQx, Map map) {
        if (!SecRulerAdapter.LIZJ.LIZ(c470640IQx.LIZ(), map)) {
            return false;
        }
        List<C470640IQx> listLIZIZ = c470640IQx.LIZIZ();
        if (listLIZIZ == null || listLIZIZ.isEmpty()) {
            return true;
        }
        Iterator<C470640IQx> it = c470640IQx.LIZIZ().iterator();
        while (it.hasNext()) {
            if (LJI(it.next(), map)) {
                return true;
            }
        }
        return false;
    }

    public NetTrafficWorkUnit(C1242330iKC c1242330iKC, NetTrafficEvent netTrafficEvent, String str) {
        this.LJIJJ = netTrafficEvent;
        this.LJIJJLI = str;
    }
}
