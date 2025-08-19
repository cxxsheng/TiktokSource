package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$3(Object obj) {
        super(0, obj, C1826230xVy.class, "cancel", "cancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((C1826230xVy) this.receiver).cancel();
    }
}
