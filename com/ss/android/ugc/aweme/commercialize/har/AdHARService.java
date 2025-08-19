package com.ss.android.ugc.aweme.commercialize.har;

import X.C1200820hFF;
import X.C135L;
import X.InterfaceC1183840gnr;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdHARBatteryOptExperiment;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdHAREnableExperiment;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AdHARService implements InterfaceC1183840gnr {
    public static final AdHARService LIZ = new AdHARService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(49));

    @Override // X.InterfaceC1183840gnr
    public final String LIZ() throws JSONException {
        JSONObject jSONObject;
        if (!SearchAdHAREnableExperiment.LIZ().LIZJ()) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (SearchAdHAREnableExperiment.LIZ().LIZ()) {
            if (((Boolean) SearchAdHARBatteryOptExperiment.LIZ.getValue()).booleanValue()) {
                C1200820hFF c1200820hFF = (C1200820hFF) LIZIZ.getValue();
                c1200820hFF.LIZ();
                Pair pair = new Pair(Boolean.valueOf(c1200820hFF.LIZJ), Integer.valueOf(c1200820hFF.LIZLLL));
                jSONObject2.put("charging", ((Boolean) pair.getFirst()).booleanValue());
                jSONObject2.put("qoe", ((Number) pair.getSecond()).intValue());
            } else {
                Lazy lazy = LIZIZ;
                C1200820hFF c1200820hFF2 = (C1200820hFF) lazy.getValue();
                c1200820hFF2.LIZ();
                jSONObject2.put("charging", c1200820hFF2.LIZJ ? 1 : 0);
                C1200820hFF c1200820hFF3 = (C1200820hFF) lazy.getValue();
                c1200820hFF3.LIZ();
                jSONObject2.put("qoe", c1200820hFF3.LIZLLL);
            }
        }
        if (SearchAdHAREnableExperiment.LIZ().LIZIZ()) {
            SmartHARService.Companion.getClass();
            Map<String, Float> lastResult = C135L.LIZ.getLastResult();
            if (lastResult == null) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(lastResult);
            }
            jSONObject2.put("har_info", jSONObject);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
    }
}
