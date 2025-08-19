package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyAdjustRangeUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public UnifyAdjustRangeUIComponent$sceneActions$1$4(Object obj) {
        super(1, obj, UnifyAdjustRangeUIComponent.class, "onScrolled", "onScrolled(J)V", 0);
    }

    public final void invoke(long j) {
        ((UnifyAdjustRangeUIComponent) this.receiver).s0(j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }
}
