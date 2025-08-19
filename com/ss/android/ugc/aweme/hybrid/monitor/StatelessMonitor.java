package com.ss.android.ugc.aweme.hybrid.monitor;

import X.C1293540jen;
import X.C1HF7;
import X.C1HF8;
import X.C1HF9;
import X.C1HFA;
import X.C1HFD;
import X.C1HFE;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class StatelessMonitor {
    public static final Lazy<StatelessMonitor> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(176));

    public static void LIZ(String str, C1293540jen c1293540jen, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObject4 = jSONObject3;
        JSONObject jSONObject5 = jSONObject2;
        Object objLIZ = C1HF9.LIZ();
        C1HFE c1hfe = new C1HFE();
        if (C1HFA.LIZLLL == null) {
            synchronized (C1HFA.class) {
                if (C1HFA.LIZLLL == null) {
                    C1HFA.LIZLLL = new C1HFA();
                }
            }
        }
        C1HFA c1hfa = C1HFA.LIZLLL;
        c1hfa.LIZ("douyin");
        c1hfe.LIZIZ = c1hfa;
        C1HFD c1hfd = C1HFD.LIZLLL;
        c1hfd.LIZIZ = str;
        c1hfd.LIZJ = c1293540jen;
        c1hfe.LIZ = c1hfd;
        ((C1HF8) objLIZ).LIZ = c1hfe;
        C1HF7 c1hf7LIZ = C1HF9.LIZ();
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        ((C1HF9) c1hf7LIZ).LIZIZ("", "hybrid_monitor_gecko_event", jSONObject, jSONObject5, jSONObject4, 0);
    }
}
