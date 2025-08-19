package com.ss.android.ugc.aweme.nativetext;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$18 extends FunctionReferenceImpl implements Function0<Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$18(Object obj) {
        super(0, obj, BaseNativeTextInputUIComponent.class, "cleanLastMentionTriggerFromBtnFlag", "cleanLastMentionTriggerFromBtnFlag()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((BaseNativeTextInputUIComponent) this.receiver).c = false;
    }
}
