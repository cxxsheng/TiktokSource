package com.ss.android.ugc.gamora.recorder.inspire.search;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireSearchComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<InspireSearchPageStatus, Unit> {
    public InspireSearchComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InspireSearchComponent.class, "changePageStatus", "changePageStatus(Lcom/ss/android/ugc/gamora/recorder/inspire/search/InspireSearchPageStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InspireSearchPageStatus inspireSearchPageStatus) {
        invoke2(inspireSearchPageStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InspireSearchPageStatus p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS893S0100000_9(p0, 1150));
    }
}
