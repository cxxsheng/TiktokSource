package com.ss.android.ugc.aweme.tools.infini.text;

import X.InterfaceC740880Sv5;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$21 extends FunctionReferenceImpl implements Function2<List<? extends String>, Float, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$21(Object obj) {
        super(2, obj, InfiniEditTextPanelTopAreaComponent.class, "updateTextStickerScale", "updateTextStickerScale(Ljava/util/List;F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list, Float f) {
        invoke((List<String>) list, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<String> p0, float f) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InterfaceC740880Sv5 interfaceC740880Sv5X0 = ((InfiniEditTextPanelTopAreaComponent) this.receiver).x0();
        if (interfaceC740880Sv5X0 != null) {
            interfaceC740880Sv5X0.lH(f, p0);
        }
    }
}
