package com.ss.android.ugc.aweme.tools.infini.moment.bottom;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentEditBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentEditBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniMomentEditBottomBarComponent.class, "onBack", "onBack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent = (InfiniMomentEditBottomBarComponent) this.receiver;
        infiniMomentEditBottomBarComponent.getActivity().finish();
        infiniMomentEditBottomBarComponent.getActivity().overridePendingTransition(0, 0);
    }
}
