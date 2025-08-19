package com.ss.android.ugc.aweme.tools.infini.brush.ui;

import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes19.dex */
public /* synthetic */ class InfiniBrushUIComponentV2$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniBrushUIComponentV2$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniBrushUIComponentV2.class, "save", "save()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniBrushUIComponentV2 infiniBrushUIComponentV2 = (InfiniBrushUIComponentV2) this.receiver;
        infiniBrushUIComponentV2.F0().r5().getEditor().LIZ.LIZJ();
        infiniBrushUIComponentV2.F0().r5().getEditor().LIZ.LJFF();
        infiniBrushUIComponentV2.O0(false);
        BrushMobHelpKt.LJIIJ(infiniBrushUIComponentV2.B0());
    }
}
