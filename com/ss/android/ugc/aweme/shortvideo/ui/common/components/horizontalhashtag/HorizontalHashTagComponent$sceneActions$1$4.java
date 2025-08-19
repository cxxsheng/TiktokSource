package com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag;

import X.C0TMB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class HorizontalHashTagComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public HorizontalHashTagComponent$sceneActions$1$4(Object obj) {
        super(0, obj, HorizontalHashTagComponent.class, "performToggleExpandStatesClick", "performToggleExpandStatesClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C0TMB c0tmbS0 = ((HorizontalHashTagComponent) this.receiver).s0();
        if (c0tmbS0 != null) {
            c0tmbS0.PA();
        }
    }
}
