package com.bytedance.live.datacontext;

import X.C1606510rna;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ConstantKt {
    public static final <T> C951570alE<InterfaceC1702406ep<T>> LIZIZ(C1627510sLS c1627510sLS, Function1<? super ConstantMemberConfig<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        ConstantMemberConfig constantMemberConfig = new ConstantMemberConfig(c1627510sLS.Yk1(), AFLambdaS330S0000000_32.get$arr$(432));
        config.invoke(constantMemberConfig);
        return new C951570alE<>(new ConstantNullable(constantMemberConfig));
    }

    public static final <T> C951570alE<InterfaceC1702306eo<T>> LIZ(C1627510sLS c1627510sLS, T defaultValue, Function1<? super ConstantMemberConfig<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(config, "config");
        ConstantMemberConfig constantMemberConfig = new ConstantMemberConfig(c1627510sLS.Yk1(), new ALambdaS854S0100000_23(defaultValue, 28));
        config.invoke(constantMemberConfig);
        return new C951570alE<>(new C1606510rna(constantMemberConfig));
    }
}
