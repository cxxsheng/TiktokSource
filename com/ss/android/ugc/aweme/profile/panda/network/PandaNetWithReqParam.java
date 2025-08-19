package com.ss.android.ugc.aweme.profile.panda.network;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PandaNetWithReqParam<Req, Res> {
    public Function0<Unit> LIZ;
    public Function1<? super Req, ? extends Res> LIZIZ;
    public Function2<? super Req, ? super Res, Unit> LIZJ;
    public Function2<? super Req, ? super Res, Boolean> LIZLLL = AFLambdaS422S0000000_9.get$arr$(32);
    public Function2<? super Req, ? super Throwable, Unit> LJ;
    public Function1<? super Req, Unit> LJFF;

    public final void LIZ(Function2<? super Req, ? super Res, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.LIZLLL = function2;
    }
}
