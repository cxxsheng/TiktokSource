package com.ss.android.ugc.aweme.homepage.tab.monitor;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class StateManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(657));
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZLLL = new LinkedHashMap();
    public static final Map<String, Integer> LJ = new LinkedHashMap();

    public static int LIZ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Integer num = (Integer) ((LinkedHashMap) LIZIZ).get(businessId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static boolean LIZIZ(int i, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Integer num = (Integer) ((LinkedHashMap) LJ).get(businessId);
        if ((num != null && num.intValue() == 1) || i == 3 || i == 51) {
            return true;
        }
        return false;
    }
}
