package com.ss.android.ugc.gamora.recorder.dockbar.v3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordDockBarSlotComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public RecordDockBarSlotComponent$sceneActions$1$1(Object obj) {
        super(0, obj, RecordDockBarSlotComponent.class, "onNoTouchEvent", "onNoTouchEvent()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((RecordDockBarSlotComponent) this.receiver).onNoTouchEvent();
    }
}
