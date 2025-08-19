package com.ss.android.ugc.aweme.tools.infini.cover;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class FusionRenderBorderComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public FusionRenderBorderComponent$sceneActions$1$2(Object obj) {
        super(0, obj, FusionRenderBorderComponent.class, "onAnimStart", "onAnimStart()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FusionRenderBorderComponent fusionRenderBorderComponent = (FusionRenderBorderComponent) this.receiver;
        Function0<Unit> function0 = fusionRenderBorderComponent.e;
        if (function0 != null) {
            function0.invoke();
        }
        fusionRenderBorderComponent.e = null;
    }
}
