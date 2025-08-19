package com.ss.android.ugc.aweme.mix.refactor.detail.interact;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes42.dex */
public /* synthetic */ class CompilationCollectInteractFragment$initObservers$1$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CompilationCollectInteractFragment$initObservers$1$4(Object obj) {
        super(1, obj, CompilationCollectInteractFragment.class, "onRefreshSuccess", "onRefreshSuccess(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((CompilationCollectInteractFragment) this.receiver).onRefreshSuccess(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
