package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

@ABKey("poi_life_scene_tickets_preload_gecko")
/* loaded from: classes26.dex */
public final class LifeSceneTicketGeckoPreloadExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean zBooleanValue;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(316));
        LIZ = lazy;
        Boolean bool = (Boolean) lazy.getValue();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LIZIZ = zBooleanValue;
    }
}
