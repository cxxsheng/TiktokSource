package com.ss.android.ugc.aweme.player.dasp;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DaspControlDispatcher {
    public static final DaspControlDispatcher LIZ = new DaspControlDispatcher();

    public static void LIZ(Object obj, String str, Function1 function1) {
        if (obj instanceof Long) {
            function1.invoke(Integer.valueOf((int) ((Number) obj).longValue()));
        } else if (!(obj instanceof Double)) {
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DASP-SL] update ");
        sb.append(str);
        sb.append(" : ");
        sb.append(obj);
        SimRadar.keyScan("DASP", StringBuilderCache.release(sb), new Object[0]);
    }

    public final void onStrategyEvent(String str, int i, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        switch (i) {
            case 10001:
                LIZ(obj, "SIMP_CONTROL_ID_PREWORK_LEVEL", AFLambdaS377S0000000_19.get$arr$(414));
                break;
            case BuildConfig.VERSION_CODE /* 10002 */:
                LIZ(obj, "SIMP_CONTROL_ID_SIMPLAYER_ASYNC_MODE", AFLambdaS377S0000000_19.get$arr$(415));
                break;
            case 10003:
                LIZ(obj, "SIMP_CONTROL_ID_PREWORK_FEED_PREV_ENABLE", AFLambdaS377S0000000_19.get$arr$(416));
                break;
            case 10004:
                LIZ(obj, "SIMP_CONTROL_ID_PREWORK_FEED_CHECK_SIZE", AFLambdaS377S0000000_19.get$arr$(417));
                break;
            case 10005:
                LIZ(obj, "SIMP_CONTROL_ID_PREWORK_ENABLE", AFLambdaS377S0000000_19.get$arr$(418));
                break;
            case 10006:
                LIZ(obj, "SIMP_CONTROL_ID_PREWORK_TRIGGER_SURFACE", AFLambdaS377S0000000_19.get$arr$(419));
                break;
            case 10007:
                LIZ(obj, "SIMP_CONTROL_ID_PREWORK_TRIGGER_SURFACE", AFLambdaS377S0000000_19.get$arr$(420));
                break;
            default:
                switch (i) {
                    case 70001:
                        LIZ(obj, "PLAYER_SYSTEM_DEMAND", AFLambdaS377S0000000_19.get$arr$(421));
                        break;
                    case 70002:
                        LIZ(obj, "PLAYER_NETWORK_DEMAND", AFLambdaS377S0000000_19.get$arr$(422));
                        break;
                    case 70003:
                        LIZ(obj, "VIDEO_IMMERSIVE_STATUS", AFLambdaS377S0000000_19.get$arr$(413));
                        break;
                }
        }
        SimRadar.keyScan("DASP", "[DASP-SL] onStrategyEvent", new Object[0]);
    }
}
