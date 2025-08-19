package com.bytedance.ies.popviewmanager;

import X.AbstractC19822712aM;
import X.C11DC;
import X.C19527511Li;
import X.C548440LWd;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$dismissTrigger$1", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PopViewManagerDelegate$dismissTrigger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Trigger $trigger;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewManagerDelegate$dismissTrigger$1(Trigger trigger, Continuation<? super PopViewManagerDelegate$dismissTrigger$1> continuation) {
        super(2, continuation);
        this.$trigger = trigger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$dismissTrigger$1(this.$trigger, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C19527511Li.LIZ(new ALambdaS844S0100000_13(this.$trigger, 40));
            C11DC c11dc = PopViewManagerDelegate.LJ.get(this.$trigger.getClass());
            if (c11dc != null) {
                Trigger trigger = this.$trigger;
                C548440LWd c548440LWd = new AbstractC19822712aM() { // from class: X.0LWd
                };
                c11dc.aG(c548440LWd);
                c11dc.T8(c548440LWd);
                PopViewManagerDelegate.LIZ.getClass();
                PopViewManagerDelegate.LJIJJ(trigger, false, c548440LWd);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
