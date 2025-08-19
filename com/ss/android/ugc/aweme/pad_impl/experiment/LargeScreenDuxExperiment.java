package com.ss.android.ugc.aweme.pad_impl.experiment;

import X.C965250b7I;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("large_screen_dux_exp_config")
/* loaded from: classes17.dex */
public final class LargeScreenDuxExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final C965250b7I LIZ;
    public static final Lazy LIZIZ;

    static {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        LIZ = new C965250b7I(1, 1, 1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(773));
    }
}
