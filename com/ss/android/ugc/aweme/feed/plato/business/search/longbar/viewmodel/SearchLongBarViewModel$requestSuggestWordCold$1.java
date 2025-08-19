package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel;

import X.C1894850zIe;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public /* synthetic */ class SearchLongBarViewModel$requestSuggestWordCold$1 extends FunctionReferenceImpl implements Function1<C1894850zIe, Unit> {
    public SearchLongBarViewModel$requestSuggestWordCold$1(Object obj) {
        super(1, obj, SearchLongBarViewModel.class, "timeOutCheckCold", "timeOutCheckCold(Lbolts/CancellationTokenSource;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1894850zIe c1894850zIe) {
        invoke2(c1894850zIe);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1894850zIe p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SearchLongBarViewModel) this.receiver).el1(p0);
    }
}
