package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.AbstractC1400490mRI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class MomentBaseCoverPresenter$onImageLoadSuccess$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public MomentBaseCoverPresenter$onImageLoadSuccess$1(Object obj) {
        super(2, obj, AbstractC1400490mRI.class, "onBgColorParseSuccess", "onBgColorParseSuccess(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        ((AbstractC1400490mRI) this.receiver).a0(i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
