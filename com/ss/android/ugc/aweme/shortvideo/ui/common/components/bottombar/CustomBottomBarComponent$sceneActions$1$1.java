package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.InterfaceC1387300m61;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class CustomBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public CustomBottomBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, CustomBottomBarComponent.class, "onShareImClick", "onShareImClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CustomBottomBarComponent customBottomBarComponent = (CustomBottomBarComponent) this.receiver;
        InterfaceC1387300m61 interfaceC1387300m61 = (InterfaceC1387300m61) customBottomBarComponent.f.getValue(customBottomBarComponent, CustomBottomBarComponent.j[3]);
        if (interfaceC1387300m61 != null) {
            interfaceC1387300m61.S6(false);
        }
    }
}
