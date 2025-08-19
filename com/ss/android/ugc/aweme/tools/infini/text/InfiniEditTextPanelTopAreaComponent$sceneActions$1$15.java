package com.ss.android.ugc.aweme.tools.infini.text;

import X.InterfaceC740880Sv5;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function3<String, Integer, Integer, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$15(Object obj) {
        super(3, obj, InfiniEditTextPanelTopAreaComponent.class, "onScalePreviewInputTextChange", "onScalePreviewInputTextChange(Ljava/lang/String;II)V", 0);
    }

    public final void invoke(String p0, int i, int i2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InterfaceC740880Sv5 interfaceC740880Sv5X0 = ((InfiniEditTextPanelTopAreaComponent) this.receiver).x0();
        if (interfaceC740880Sv5X0 != null) {
            interfaceC740880Sv5X0.Ne1(i, i2, p0);
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, Integer num2) {
        invoke(str, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
