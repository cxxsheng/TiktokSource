package com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public /* synthetic */ class TheaterDynamicPageListLoadPresenter$listAdapter$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public TheaterDynamicPageListLoadPresenter$listAdapter$2$1(Object obj) {
        super(1, obj, TheaterDynamicPageListLoadPresenter.class, "onCardFocused", "onCardFocused(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
    }
}
