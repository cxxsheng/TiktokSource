package com.ss.android.ugc.aweme.nativetext;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$26 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$26(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onHashtagTriggerOrDismiss", "onHashtagTriggerOrDismiss(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        BaseNativeTextInputUIComponent baseNativeTextInputUIComponent = (BaseNativeTextInputUIComponent) this.receiver;
        if (z) {
            baseNativeTextInputUIComponent.o1(true);
            baseNativeTextInputUIComponent.setState(AFLambdaS373S0000000_17.get$arr$(18));
        } else {
            baseNativeTextInputUIComponent.getClass();
            baseNativeTextInputUIComponent.setState(AFLambdaS373S0000000_17.get$arr$(19));
        }
    }
}
