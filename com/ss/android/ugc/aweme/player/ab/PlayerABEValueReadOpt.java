package com.ss.android.ugc.aweme.player.ab;

import X.AbstractC392601Xt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("player_ab_value_read_opt")
/* loaded from: classes.dex */
public final class PlayerABEValueReadOpt extends AbstractC392601Xt {
    public static final PlayerABEValueReadOpt LIZ = new PlayerABEValueReadOpt();

    @Group("打开DefaultSettingLancet优化")
    public static final int LIZIZ = 1;

    @Group("异步Expose")
    public static final int LIZJ = 2;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((PlayerABEValueReadOpt$enableExposeAsync$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerABEValueReadOpt$enableExposeAsync$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            int iIntValue = PlayerABEValueReadOpt.LIZ.getValue().intValue();
            int i = PlayerABEValueReadOpt.LIZJ;
            if ((iIntValue & i) == i) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((PlayerABEValueReadOpt$enablePreReadOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.player.ab.PlayerABEValueReadOpt$enablePreReadOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            int iIntValue = PlayerABEValueReadOpt.LIZ.getValue().intValue();
            int i = PlayerABEValueReadOpt.LIZIZ;
            if ((iIntValue & i) == i) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "key_player_ab_value_read_opt";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_ab_value_read_opt", 31744, 0));
    }
}
