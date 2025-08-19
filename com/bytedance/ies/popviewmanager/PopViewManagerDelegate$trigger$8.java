package com.bytedance.ies.popviewmanager;

import X.C112J;
import X.C19527511Li;
import androidx.lifecycle.Lifecycle;
import java.util.Set;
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

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.PopViewManagerDelegate$trigger$8", f = "PopViewManagerDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PopViewManagerDelegate$trigger$8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<Trigger> $this_trigger;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopViewManagerDelegate$trigger$8(Set<Trigger> set, Continuation<? super PopViewManagerDelegate$trigger$8> continuation) {
        super(2, continuation);
        this.$this_trigger = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopViewManagerDelegate$trigger$8(this.$this_trigger, continuation);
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
            for (Trigger trigger : this.$this_trigger) {
                C112J c112jRemove = PopViewManagerDelegate.LJIIIIZZ.remove(trigger);
                if (c112jRemove != null) {
                    C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 42));
                    if (c112jRemove.LIZIZ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        PopViewManagerDelegate.LIZ.getClass();
                        PopViewManagerDelegate.LJJI(c112jRemove, trigger);
                    } else {
                        C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 43));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
