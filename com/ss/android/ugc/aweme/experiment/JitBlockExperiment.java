package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("jit_block_and_jit_priority_ab")
/* loaded from: classes21.dex */
public final class JitBlockExperiment {

    @Group(isDefault = true, value = "默认不开启")
    public static final JitBlockConfig LIZ = new JitBlockConfig(-1, false, -1, 100);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(711));
    public static boolean LIZJ;
}
