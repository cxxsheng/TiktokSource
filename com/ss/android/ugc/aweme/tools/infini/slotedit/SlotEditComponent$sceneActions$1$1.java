package com.ss.android.ugc.aweme.tools.infini.slotedit;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SlotEditComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public SlotEditComponent$sceneActions$1$1(Object obj) {
        super(1, obj, SlotEditComponent.class, "onUserTouchProgress", "onUserTouchProgress(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((SlotEditComponent) this.receiver).u0(z, false);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
