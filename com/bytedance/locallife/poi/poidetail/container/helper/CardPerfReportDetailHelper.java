package com.bytedance.locallife.poi.poidetail.container.helper;

import X.C1906550zbW;
import X.C1906590zba;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes32.dex */
public final class CardPerfReportDetailHelper {
    public static final CardPerfReportDetailHelper LIZ = new CardPerfReportDetailHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(266));

    public static Long LIZJ(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof Long) {
            return (Long) obj;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(obj));
    }

    public static Long LIZLLL(C1906550zbW c1906550zbW, String str) {
        Object obj;
        Map<String, Object> mapLIZIZ = c1906550zbW.LIZIZ();
        if (mapLIZIZ != null && (obj = mapLIZIZ.get(str)) != null) {
            if (obj instanceof Long) {
                return (Long) obj;
            }
            return StringsKt__StringNumberConversionsKt.toLongOrNull(obj.toString());
        }
        return null;
    }

    public static Long LIZIZ(C1906550zbW c1906550zbW, String str) {
        Object obj;
        Map map;
        Object obj2;
        Map<String, Object> mapLIZIZ = c1906550zbW.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("setup_timing");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map) || (map = (Map) obj) == null || (obj2 = map.get(str)) == null) {
            return null;
        }
        if (obj2 instanceof Long) {
            return (Long) obj2;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(obj2.toString());
    }

    public static Long LJFF(Long l, Long l2) {
        if (l != null && l2 != null && l.longValue() > 0 && l2.longValue() > 0) {
            return Long.valueOf(l.longValue() - l2.longValue());
        }
        return null;
    }

    public static void LIZ(C1906590zba c1906590zba, String cardKey, PoiChainDurationMonitor poiChainDurationMonitor, C1906550zbW c1906550zbW) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        Map<String, String> map6;
        boolean zLJ = c1906550zbW.LJ();
        Long lLJFF = LJFF(c1906550zbW.LIZJ().LIZLLL(), c1906550zbW.LIZJ().LIZ());
        Map<String, String> map7 = c1906590zba.LIZ;
        Object obj6 = null;
        if (lLJFF == null) {
            lLJFF = null;
        }
        map7.put("card_bind_size_change_duration", String.valueOf(lLJFF));
        Long lLJFF2 = LJFF(c1906550zbW.LIZJ().LIZ(), Long.valueOf(c1906550zbW.LIZJ().LIZJ()));
        Map<String, String> map8 = c1906590zba.LIZ;
        if (lLJFF2 == null) {
            lLJFF2 = null;
        }
        map8.put("card_create_component_duration", String.valueOf(lLJFF2));
        c1906590zba.LIZ.put("card_is_after_fmp", String.valueOf(zLJ));
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        c1906590zba.LIZ.put("card_key", cardKey);
        if (poiChainDurationMonitor != null && (map6 = poiChainDurationMonitor.LJIIJ) != null) {
            obj = ((LinkedHashMap) map6).get("fmp_card_tags");
        } else {
            obj = null;
        }
        c1906590zba.LIZJ(obj, "fmp_card_tags");
        if (poiChainDurationMonitor != null && (map5 = poiChainDurationMonitor.LJIIJ) != null) {
            obj2 = ((LinkedHashMap) map5).get("session_id");
        } else {
            obj2 = null;
        }
        c1906590zba.LIZJ(obj2, "session_id");
        if (poiChainDurationMonitor != null && (map4 = poiChainDurationMonitor.LJIIJ) != null) {
            obj3 = ((LinkedHashMap) map4).get("total_duration");
        } else {
            obj3 = null;
        }
        c1906590zba.LIZJ(obj3, "fmp_total_duration");
        if (poiChainDurationMonitor != null && (map3 = poiChainDurationMonitor.LJIIJ) != null) {
            obj4 = ((LinkedHashMap) map3).get("last_duration");
        } else {
            obj4 = null;
        }
        c1906590zba.LIZJ(obj4, "fmp_last_duration");
        if (poiChainDurationMonitor != null && (map2 = poiChainDurationMonitor.LJIIJ) != null) {
            obj5 = ((LinkedHashMap) map2).get("server_trace");
        } else {
            obj5 = null;
        }
        c1906590zba.LIZJ(obj5, "server_trace");
        if (poiChainDurationMonitor != null && (map = poiChainDurationMonitor.LJIIJ) != null) {
            obj6 = ((LinkedHashMap) map).get("network_detail_time");
        }
        c1906590zba.LIZJ(obj6, "network_detail_time");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r11, com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor r12, X.C1906550zbW r13, X.C1906560zbX r14) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.poidetail.container.helper.CardPerfReportDetailHelper.LJ(java.lang.String, com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor, X.0zbW, X.0zbX):void");
    }
}
