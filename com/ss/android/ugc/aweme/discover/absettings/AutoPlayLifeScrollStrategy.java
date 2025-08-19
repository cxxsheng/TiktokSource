package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("auto_play_life_scroll_strategy")
/* loaded from: classes50.dex */
public final class AutoPlayLifeScrollStrategy {

    @Group(isDefault = true, value = "关闭策略")
    public static final AutoPlayLifeScrollStrategyConfig LIZ = new AutoPlayLifeScrollStrategyConfig();
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;

    static {
        int speedLimit;
        AutoPlayLifeScrollStrategyConfig autoPlayLifeScrollStrategyConfig = new AutoPlayLifeScrollStrategyConfig();
        boolean z = true;
        autoPlayLifeScrollStrategyConfig.setOpen(true);
        autoPlayLifeScrollStrategyConfig.setSpeedLimit(5);
        AutoPlayLifeScrollStrategyConfig autoPlayLifeScrollStrategyConfig2 = new AutoPlayLifeScrollStrategyConfig();
        autoPlayLifeScrollStrategyConfig2.setOpen(true);
        autoPlayLifeScrollStrategyConfig2.setSpeedLimit(10);
        AutoPlayLifeScrollStrategyConfig autoPlayLifeScrollStrategyConfig3 = new AutoPlayLifeScrollStrategyConfig();
        autoPlayLifeScrollStrategyConfig3.setOpen(true);
        autoPlayLifeScrollStrategyConfig3.setSpeedLimit(60);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(161));
        LIZIZ = lazy;
        AutoPlayLifeScrollStrategyConfig autoPlayLifeScrollStrategyConfig4 = (AutoPlayLifeScrollStrategyConfig) lazy.getValue();
        if (autoPlayLifeScrollStrategyConfig4 == null || !autoPlayLifeScrollStrategyConfig4.getOpen()) {
            z = false;
        }
        LIZJ = z;
        AutoPlayLifeScrollStrategyConfig autoPlayLifeScrollStrategyConfig5 = (AutoPlayLifeScrollStrategyConfig) lazy.getValue();
        if (autoPlayLifeScrollStrategyConfig5 != null) {
            speedLimit = autoPlayLifeScrollStrategyConfig5.getSpeedLimit();
        } else {
            speedLimit = UserPublishActiveness.INVALID_VALUE;
        }
        LIZLLL = speedLimit;
    }
}
