package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import X.InterfaceC1396280mKV;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBrushUIComponentV2$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniBrushUIComponentV2$sceneActions$1$6(Object obj) {
        super(0, obj, InfiniBrushUIComponentV2.class, "onRedoClick", "onRedoClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniBrushUIComponentV2 infiniBrushUIComponentV2 = (InfiniBrushUIComponentV2) this.receiver;
        InterfaceC1396280mKV interfaceC1396280mKVA0 = infiniBrushUIComponentV2.A0();
        if (interfaceC1396280mKVA0 != null) {
            interfaceC1396280mKVA0.LJIJ();
        }
        infiniBrushUIComponentV2.U0(true);
        BrushMobHelpKt.LJIILJJIL(infiniBrushUIComponentV2.B0());
    }
}
