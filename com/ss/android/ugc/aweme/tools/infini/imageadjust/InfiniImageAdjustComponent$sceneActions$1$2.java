package com.ss.android.ugc.aweme.tools.infini.imageadjust;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes42.dex */
public /* synthetic */ class InfiniImageAdjustComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniImageAdjustComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniImageAdjustComponent.class, "closePanel", "closePanel()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((InfiniImageAdjustComponent) this.receiver).closePanel();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
