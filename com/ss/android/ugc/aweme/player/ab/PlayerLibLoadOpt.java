package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392601Xt;
import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@ABKey("player_lib_load_opt")
/* loaded from: classes36.dex */
public final class PlayerLibLoadOpt extends AbstractC392601Xt {
    public static final PlayerLibLoadOpt LIZ = new PlayerLibLoadOpt();

    @Group("预加载MDL库")
    public static final int LIZIZ = 1;

    @Group("预加载播放库")
    public static final int LIZJ = 2;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "key_player_lib_load_opt";
    }

    @JvmStatic
    public static final void LIZ() {
        AFLambdaS338S0000000_40 block = AFLambdaS338S0000000_40.get$arr$(742);
        Intrinsics.checkNotNullParameter(block, "block");
        Task.callInBackground(new ACallableS427S0100000_40((Function0) block, 32));
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_lib_load_opt", 31744, 0));
    }
}
