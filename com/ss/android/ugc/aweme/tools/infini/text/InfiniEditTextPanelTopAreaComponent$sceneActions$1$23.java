package com.ss.android.ugc.aweme.tools.infini.text;

import X.InterfaceC737250SpE;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$23 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$23(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "dismissReadTextPanel", "dismissReadTextPanel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InterfaceC737250SpE interfaceC737250SpEA0 = ((InfiniEditTextPanelTopAreaComponent) this.receiver).A0();
        if (interfaceC737250SpEA0 != null) {
            interfaceC737250SpEA0.hide();
        }
    }
}
