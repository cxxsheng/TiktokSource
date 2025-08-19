package com.ss.android.ugc.aweme.tools.infini.text;

import X.InterfaceC740880Sv5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$12(Object obj) {
        super(1, obj, InfiniEditTextPanelTopAreaComponent.class, "setCurrentTextTemplateIndex", "setCurrentTextTemplateIndex(I)V", 0);
    }

    public final void invoke(int i) {
        InterfaceC740880Sv5 interfaceC740880Sv5X0 = ((InfiniEditTextPanelTopAreaComponent) this.receiver).x0();
        if (interfaceC740880Sv5X0 != null) {
            interfaceC740880Sv5X0.PC0(i);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
