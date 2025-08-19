package com.ss.android.ugc.aweme.im.abtest;

import X.C1703230uJa;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("chat_fluency_check_exp_key")
/* loaded from: classes29.dex */
public final class ImFluencyCheckerExperiment {
    public static final ImFluencyCheckerExperiment LIZ = new ImFluencyCheckerExperiment();

    @Group(isDefault = true, value = "默认配置")
    public static final C1703230uJa LIZIZ;
    public static final Lazy LIZJ;

    static {
        C1703230uJa c1703230uJa = new C1703230uJa();
        c1703230uJa.LJFF();
        c1703230uJa.LJI(3L);
        c1703230uJa.LJIIIZ(10L);
        c1703230uJa.LJIIIIZZ(3);
        c1703230uJa.LJII(5);
        c1703230uJa.LJ(7);
        LIZIZ = c1703230uJa;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(238));
    }
}
