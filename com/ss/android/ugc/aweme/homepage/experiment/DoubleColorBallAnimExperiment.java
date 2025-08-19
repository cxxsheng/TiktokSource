package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("dux_double_color_ball_new_style_v2")
/* loaded from: classes30.dex */
public final class DoubleColorBallAnimExperiment {
    public static final DoubleColorBallAnimExperiment LIZ = new DoubleColorBallAnimExperiment();

    @Group(isDefault = true)
    public static final DoubleColorBallAnimExpConfig LIZIZ = new DoubleColorBallAnimExpConfig();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(BalanceExecutionNormalLow.ID));
}
