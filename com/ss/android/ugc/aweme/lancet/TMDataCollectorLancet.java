package com.ss.android.ugc.aweme.lancet;

import X.C1243690iMO;
import X.C1243700iMP;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TMDataCollectorLancet {
    public final boolean doSamplerCall(String str, String str2, JSONObject jSONObject, boolean z, Map<String, String> map, Function1<? super Map<String, String>, Unit> function1) {
        C1243700iMP c1243700iMPPollFirst;
        if (C1243690iMO.LIZ && !C1243690iMO.LIZIZ) {
            C1243690iMO.LIZ(new C1243700iMP(str, str2, jSONObject, z, map, function1));
            return true;
        }
        while (true) {
            synchronized (C1243690iMO.class) {
                c1243700iMPPollFirst = C1243690iMO.LIZJ.pollFirst();
            }
            if (c1243700iMPPollFirst == null) {
                Object objCall = Origin.call();
                Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Boolean");
                return ((Boolean) objCall).booleanValue();
            }
            C1243690iMO.LIZIZ(c1243700iMPPollFirst);
        }
    }
}
