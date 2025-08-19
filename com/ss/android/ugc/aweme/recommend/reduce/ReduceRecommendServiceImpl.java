package com.ss.android.ugc.aweme.recommend.reduce;

import X.AnonymousClass1164;
import X.C19423010s5;
import X.C19423110s6;
import X.InterfaceC19424410sJ;
import Y.AConsumerS125S0100000_38;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ReduceRecommendServiceImpl implements InterfaceC19424410sJ {
    public static final ReduceRecommendServiceImpl LIZ = new ReduceRecommendServiceImpl();

    @Override // X.InterfaceC19424410sJ
    public final void LIZIZ(String str) {
        int i = C19423010s5.LIZLLL;
        C19423110s6.LIZ().LJI(str);
    }

    @Override // X.InterfaceC19424410sJ
    public final void LIZ(int i) {
        int i2 = C19423010s5.LIZLLL;
        C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
        if (i == 0) {
            c19423010s5LIZ.LJ();
        } else {
            c19423010s5LIZ.getClass();
            AnonymousClass1164.LIZIZ.LJIIIIZZ().LIZIZ();
        }
    }

    @Override // X.InterfaceC19424410sJ
    public final Observable<BaseResponse> LIZJ(Boolean bool, Integer num, boolean z) {
        Observable<BaseResponse> observableDoOnNext = ReduceRecommendApi.LIZ(bool, num, z).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS20S0010000_9(z, 4), 132));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
