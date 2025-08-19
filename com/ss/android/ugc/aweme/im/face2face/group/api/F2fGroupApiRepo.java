package com.ss.android.ugc.aweme.im.face2face.group.api;

import X.C1376810lp6;
import Y.AConsumerS116S0100000_29;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGroupApiRepo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS327S0000000_29.get$arr$(317));

    public static void LIZ(C1376810lp6 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        ((F2fGroupApi) LIZ.getValue()).removeFromPreEnter(param.LIZ()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(98), 78), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(356), 78));
    }
}
