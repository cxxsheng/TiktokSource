package com.ss.android.ugc.aweme.shortvideo.record;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class PhotoSessionCompanions$showExpandAnim$6 extends FunctionReferenceImpl implements Function3<Integer, Integer, Function1<? super Bitmap, ? extends Unit>, Unit> {
    public PhotoSessionCompanions$showExpandAnim$6(Object obj) {
        super(3, obj, PhotoSessionCompanions.class, "shotScreenAndBlur", "shotScreenAndBlur(IILkotlin/jvm/functions/Function1;)V", 0);
    }

    public final void invoke(int i, int i2, Function1<? super Bitmap, Unit> p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((PhotoSessionCompanions) this.receiver).LJII(i, i2, p2);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Function1<? super Bitmap, ? extends Unit> function1) {
        invoke(num.intValue(), num2.intValue(), (Function1<? super Bitmap, Unit>) function1);
        return Unit.INSTANCE;
    }
}
