package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_half_screen_pre_open_opt")
/* loaded from: classes17.dex */
public final class GrouponHalfPreOpenOpt {

    @Group(isDefault = true, value = "线上，POI + 商详使用优化策略")
    public static final PreOpenConfig LIZ = new PreOpenConfig(true, true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(154));
}
