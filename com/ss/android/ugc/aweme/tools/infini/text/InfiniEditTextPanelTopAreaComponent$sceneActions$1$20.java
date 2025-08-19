package com.ss.android.ugc.aweme.tools.infini.text;

import X.InterfaceC740880Sv5;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$20 extends FunctionReferenceImpl implements Function1<List<? extends String>, Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$20(Object obj) {
        super(1, obj, InfiniEditTextPanelTopAreaComponent.class, "updateTextStickerContent", "updateTextStickerContent(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke2((List<String>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<String> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InterfaceC740880Sv5 interfaceC740880Sv5X0 = ((InfiniEditTextPanelTopAreaComponent) this.receiver).x0();
        if (interfaceC740880Sv5X0 != null) {
            interfaceC740880Sv5X0.xY(p0);
        }
    }
}
