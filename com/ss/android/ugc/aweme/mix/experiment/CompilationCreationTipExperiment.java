package com.ss.android.ugc.aweme.mix.experiment;

import X.C1919330zw8;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("mix_creation_tip_v2")
/* loaded from: classes33.dex */
public final class CompilationCreationTipExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1919330zw8 LIZ = new C1919330zw8(0, 365);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(449));

    public static C1919330zw8 LIZ() {
        return (C1919330zw8) LIZIZ.getValue();
    }
}
