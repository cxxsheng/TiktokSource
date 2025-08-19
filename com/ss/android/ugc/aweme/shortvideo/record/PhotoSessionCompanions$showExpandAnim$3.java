package com.ss.android.ugc.aweme.shortvideo.record;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class PhotoSessionCompanions$showExpandAnim$3 extends FunctionReferenceImpl implements Function3<Integer, Integer, Function0<? extends Unit>, Unit> {
    public PhotoSessionCompanions$showExpandAnim$3(Object obj) {
        super(3, obj, PhotoSessionCompanions.class, "addVEBlurV2", "addVEBlurV2(IILkotlin/jvm/functions/Function0;)V", 0);
    }

    public final void invoke(int i, int i2, Function0<Unit> p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((PhotoSessionCompanions) this.receiver).LIZ(i, i2, p2);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Function0<? extends Unit> function0) {
        invoke(num.intValue(), num2.intValue(), (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }
}
