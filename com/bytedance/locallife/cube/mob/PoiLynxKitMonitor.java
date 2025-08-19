package com.bytedance.locallife.cube.mob;

import X.C1490360omF;
import X.C1490370omG;
import X.C1533910puU;
import X.C1533960puZ;
import X.C1533980pub;
import X.C527070Kf0;
import X.C605102Hm;
import X.InterfaceC1490350omE;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PoiLynxKitMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(PoiLynxKitReportInfo poiLynxKitReportInfo) {
        BuildersKt__Builders_commonKt.launch$default(C527070Kf0.LIZJ, null, null, new PoiLynxKitMonitor$report$1(poiLynxKitReportInfo, null), 3, null);
    }

    public static void LIZJ(PoiLynxKitReportInfo info) throws JSONException {
        Intrinsics.checkNotNullParameter(info, "info");
        String eventName = info.getEventName();
        if (eventName != null && eventName.length() != 0) {
            C1533980pub.LJFF();
            C1533960puZ.LIZ.LIZ();
            String[] teaWhiteList = CubeSettings.LIZ().getTeaWhiteList();
            if (teaWhiteList != null && ArraysKt___ArraysKt.contains(teaWhiteList, eventName)) {
                C1533980pub.LIZLLL().LIZLLL();
                C1533910puU c1533910puU = C1533910puU.LIZ;
                C1490370omG c1490370omG = new C1490370omG();
                JSONObject metrics = info.getMetrics();
                if (metrics != null) {
                    Iterator<String> itKeys = metrics.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "metrics.keys()");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        c1490370omG.LIZ(metrics.opt(next), next);
                    }
                }
                JSONObject jSONObjectLIZ = LIZ(info.getUrl(), info.getEnterFrom(), info.getCategory());
                Iterator<String> itKeys2 = jSONObjectLIZ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "category.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    c1490370omG.LIZ(jSONObjectLIZ.opt(next2), next2);
                }
                String strLIZ = C605102Hm.LIZ(info.getUrl());
                C1490360omF c1490360omF = InterfaceC1490350omE.LIZ;
                ((HashMap) c1490370omG.LIZ).put("url", c1490360omF.LIZ(strLIZ));
                Map<String, String> map = c1490370omG.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                c1533910puU.LIZ(eventName, map);
            }
        }
    }

    public static JSONObject LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (!jSONObject.has("_full_url")) {
            jSONObject.put("_full_url", str);
        }
        if (!jSONObject.has("view_type")) {
            jSONObject.put("view_type", "card");
        }
        jSONObject.put("_container", "poi_custom");
        jSONObject.put("hybrid_platform", "lynx");
        if (!jSONObject.has("enter_from")) {
            jSONObject.put("enter_from", str2);
        }
        return jSONObject;
    }
}
