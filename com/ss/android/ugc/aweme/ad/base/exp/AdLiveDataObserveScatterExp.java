package com.ss.android.ugc.aweme.ad.base.exp;

import X.C965070b70;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("ad_live_data_observe_scatter_vsync")
/* loaded from: classes17.dex */
public final class AdLiveDataObserveScatterExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C965070b70 LIZ = new C965070b70(false, null, false, 0, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(140));

    public static C965070b70 LIZ() {
        return (C965070b70) LIZIZ.getValue();
    }

    @JvmStatic
    public static final long LIZIZ(String str) {
        long jLIZ;
        Long l;
        if (!LIZ().LIZIZ()) {
            return -1L;
        }
        if (LIZ().LIZJ()) {
            long jLIZ2 = LIZ().LIZ();
            long jLIZ3 = LIZ().LIZ();
            if (jLIZ2 < 0) {
                return 0L;
            }
            if (jLIZ2 > jLIZ3) {
                return jLIZ3;
            }
            return jLIZ2;
        }
        Map<String, Long> mapLIZLLL = LIZ().LIZLLL();
        if (mapLIZLLL == null || !mapLIZLLL.containsKey(str)) {
            return -1L;
        }
        Map<String, Long> mapLIZLLL2 = LIZ().LIZLLL();
        if (mapLIZLLL2 != null && (l = mapLIZLLL2.get(str)) != null) {
            jLIZ = l.longValue();
        } else {
            jLIZ = LIZ().LIZ();
        }
        if (jLIZ < 0) {
            return 0L;
        }
        return jLIZ;
    }
}
