package com.ss.android.ugc.aweme.shortvideo.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class ActivityCallbackRegisterLogicComponent$listenerList$1 extends FunctionReferenceImpl implements Function0<Object> {
    public ActivityCallbackRegisterLogicComponent$listenerList$1(Object obj) {
        super(0, obj, ActivityCallbackRegisterLogicComponent.class, "currentBiz", "currentBiz()Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objInvoke;
        Function0<? extends Object> function0 = ((ActivityCallbackRegisterLogicComponent) this.receiver).p;
        if (function0 == null || (objInvoke = function0.invoke()) == null) {
            return Unit.INSTANCE;
        }
        return objInvoke;
    }
}
