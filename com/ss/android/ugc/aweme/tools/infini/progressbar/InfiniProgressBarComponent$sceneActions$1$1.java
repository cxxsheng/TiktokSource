package com.ss.android.ugc.aweme.tools.infini.progressbar;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniProgressBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public InfiniProgressBarComponent$sceneActions$1$1(Object obj) {
        super(2, obj, InfiniProgressBarComponent.class, "onClick", "onClick(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        ((InfiniProgressBarComponent) this.receiver).A0(i, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
