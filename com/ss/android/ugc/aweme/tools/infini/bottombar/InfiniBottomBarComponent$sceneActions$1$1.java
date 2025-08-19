package com.ss.android.ugc.aweme.tools.infini.bottombar;

import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniBottomBarComponent.class, "onNextClick", "onNextClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniBottomBarComponent infiniBottomBarComponent = (InfiniBottomBarComponent) this.receiver;
        if (infiniBottomBarComponent.c3()) {
            ((InfiniNextApi) infiniBottomBarComponent.l.getValue(infiniBottomBarComponent, InfiniBottomBarComponent.s[4])).BW0(false);
            infiniBottomBarComponent.rg();
        }
    }
}
