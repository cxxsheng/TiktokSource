package com.ss.android.ugc.aweme.story.newinteract;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordHandsFreeComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public RecordHandsFreeComponent$sceneActions$1$2(Object obj) {
        super(1, obj, RecordHandsFreeComponent.class, "updateTouchingArea", "updateTouchingArea(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((RecordHandsFreeComponent) this.receiver).ho(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
