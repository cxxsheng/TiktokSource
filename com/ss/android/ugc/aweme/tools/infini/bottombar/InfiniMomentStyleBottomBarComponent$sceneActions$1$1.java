package com.ss.android.ugc.aweme.tools.infini.bottombar;

import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniMomentStyleBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniMomentStyleBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniMomentStyleBottomBarComponent.class, "onNextClick", "onNextClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = (InfiniMomentStyleBottomBarComponent) this.receiver;
        ((InfiniNextApi) infiniMomentStyleBottomBarComponent.j.getValue(infiniMomentStyleBottomBarComponent, InfiniMomentStyleBottomBarComponent.u[3])).BW0(false);
    }
}
