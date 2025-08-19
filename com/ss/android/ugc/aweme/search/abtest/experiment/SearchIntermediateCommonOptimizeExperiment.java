package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1168070gOQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_intermediate_common_optimize")
/* loaded from: classes20.dex */
public final class SearchIntermediateCommonOptimizeExperiment {

    @Group(isDefault = true, value = "默认")
    public static final C1168070gOQ LIZ = new C1168070gOQ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(512));

    public static C1168070gOQ LIZ() {
        return (C1168070gOQ) LIZIZ.getValue();
    }
}
