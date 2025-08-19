package com.ss.android.ugc.aweme.feed.preload.exp;

import X.C1277010jE8;
import X.C818850VxY;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("familiar_feed_preload_outside")
/* loaded from: classes21.dex */
public final class FamiliarPreloadV2Experiment {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "familiar_feed_preload_outside", 31744, 1);

    public static boolean LIZ() {
        Object objInvoke;
        Boolean bool = Boolean.FALSE;
        AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(896);
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            objInvoke = C1277010jE8.LIZIZ(nunki.LIZIZ().LJ("familiar_feed_preload", bool, aFLambdaS325S0000000_27), aFLambdaS325S0000000_27);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nunki is not working!!!hasInit:");
            sb.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb));
            objInvoke = aFLambdaS325S0000000_27.invoke();
        }
        return ((Boolean) objInvoke).booleanValue();
    }
}
