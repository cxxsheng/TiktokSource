package com.ss.android.ugc.aweme.tools.infini.text;

import X.C733600SjL;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$16 extends FunctionReferenceImpl implements Function3<String, Integer, Integer, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$16(Object obj) {
        super(3, obj, InfiniEditTextPanelTopAreaComponent.class, "onTextTemplateInputTextChange", "onTextTemplateInputTextChange(Ljava/lang/String;II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num, Integer num2) {
        invoke(str, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, int i, int i2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) this.receiver;
        infiniEditTextPanelTopAreaComponent.x0().Kz(i, i2, p0);
        C733600SjL c733600SjLFP = infiniEditTextPanelTopAreaComponent.x0().fP();
        if (c733600SjLFP != null && c733600SjLFP.L.LIZIZ.isUseNewTextTemplate()) {
            infiniEditTextPanelTopAreaComponent.B0().LLL(c733600SjLFP);
        }
    }
}
