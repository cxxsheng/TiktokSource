package com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.config;

import X.C781890Uf2;
import X.C781910Uf4;
import X.InterfaceC781990UfC;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DefaultDualCameraParamConfigSelector extends C781910Uf4 {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0UfB] */
    public DefaultDualCameraParamConfigSelector() {
        final AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(293);
        final ?? r0 = new InterfaceC781990UfC() { // from class: X.0UfB
            @Override // X.InterfaceC781990UfC
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC781990UfC
            public final float LIZ() {
                return MomentUtilsInnerKt.LJ();
            }
        };
        new C781890Uf2(aFLambdaS377S0000000_19, r0) { // from class: X.0Uf4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(aFLambdaS377S0000000_19, r0);
                Intrinsics.checkNotNullParameter(aFLambdaS377S0000000_19, "typePredicate");
                Intrinsics.checkNotNullParameter(r0, "config");
            }
        };
    }
}
