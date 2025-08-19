package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content;

import X.AbstractC1400490mRI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class MomentBaseCoverPresenter$loadCover$1$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public MomentBaseCoverPresenter$loadCover$1$2(Object obj) {
        super(1, obj, AbstractC1400490mRI.class, "onImageLoadFailed", "onImageLoadFailed(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        ((AbstractC1400490mRI) this.receiver).b0(th);
    }
}
