package com.ss.android.ugc.aweme.mix.refactor.detail.interact;

import X.C554370Lhw;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public /* synthetic */ class CompilationCollectInteractFragment$initObservers$1$1 extends FunctionReferenceImpl implements Function1<C554370Lhw<MixCollectedUserStruct>, Unit> {
    public CompilationCollectInteractFragment$initObservers$1$1(Object obj) {
        super(1, obj, CompilationCollectInteractFragment.class, "onDataUpdate", "onDataUpdate(Lcom/ss/android/ugc/aweme/feed/viewmodel/FlowDataSet;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C554370Lhw<MixCollectedUserStruct> c554370Lhw) {
        invoke2(c554370Lhw);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C554370Lhw<MixCollectedUserStruct> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CompilationCollectInteractFragment) this.receiver).onDataUpdate(p0);
    }
}
