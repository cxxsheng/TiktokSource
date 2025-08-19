package com.ss.android.ugc.aweme.player.ab.abs;

import X.AbstractC392601Xt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("player_option_read_opt")
/* loaded from: classes30.dex */
public final class PlayerOptionReadOptExp extends AbstractC392601Xt {
    public static final PlayerOptionReadOptExp LIZ = new PlayerOptionReadOptExp();

    @Group("只读keva")
    public static final int LIZIZ = 1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(217));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(218));

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "keva_player_option_read_opt";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_option_read_opt", 31744, 0));
    }
}
