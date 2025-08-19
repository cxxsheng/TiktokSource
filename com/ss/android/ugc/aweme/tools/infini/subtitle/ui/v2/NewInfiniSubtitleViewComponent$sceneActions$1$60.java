package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.AbstractC1371810lh2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$60 extends FunctionReferenceImpl implements Function2<AbstractC1371810lh2, Function0<? extends Unit>, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$60(Object obj) {
        super(2, obj, NewInfiniSubtitleViewComponent.class, "recognizeSubtitleWithSlots", "recognizeSubtitleWithSlots(Lcom/ss/android/ugc/aweme/tools/infini/subtitle/ui/v2/ShowState;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1371810lh2 abstractC1371810lh2, Function0<? extends Unit> function0) {
        invoke2(abstractC1371810lh2, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1371810lh2 abstractC1371810lh2, Function0<Unit> p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((NewInfiniSubtitleViewComponent) this.receiver).b1(abstractC1371810lh2, p1);
    }
}
