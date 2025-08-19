package com.ss.android.ugc.aweme.flux.exp;

import X.C18C2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("flux_exp_total_switch")
/* loaded from: classes40.dex */
public final class FluxExpTotalSwitch {

    @Group("线上对照")
    public static final C18C2 LIZ = new C18C2(false, false, false, false);

    @Group(isDefault = true, value = "本地实验组")
    public static final C18C2 LIZIZ = new C18C2(true, false, false, true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(576));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(575));
}
