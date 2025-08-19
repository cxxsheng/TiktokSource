package com.ss.android.ugc.gamora.recorder.inspire;

import X.InterfaceC420350GTm;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireUIComponent$sceneActions$1$7(Object obj) {
        super(0, obj, InspireUIComponent.class, "goToSearchPage", "goToSearchPage()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InspireUIComponent inspireUIComponent = (InspireUIComponent) this.receiver;
        inspireUIComponent.getClass();
        InterfaceC420350GTm interfaceC420350GTm = (InterfaceC420350GTm) inspireUIComponent.findReadyComponent(inspireUIComponent, InterfaceC420350GTm.class);
        if (interfaceC420350GTm != null) {
            interfaceC420350GTm.ix0();
        }
    }
}
