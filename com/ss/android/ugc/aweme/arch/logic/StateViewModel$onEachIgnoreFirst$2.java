package com.ss.android.ugc.aweme.arch.logic;

import X.C2321308wS;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$2", f = "StateViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class StateViewModel$onEachIgnoreFirst$2 extends SuspendLambda implements Function2<C2321308wS<Object>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StateViewModel$onEachIgnoreFirst$2(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super StateViewModel$onEachIgnoreFirst$2> continuation) {
        super(2, continuation);
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StateViewModel$onEachIgnoreFirst$2 stateViewModel$onEachIgnoreFirst$2 = new StateViewModel$onEachIgnoreFirst$2(this.$action, continuation);
        stateViewModel$onEachIgnoreFirst$2.L$0 = obj;
        return stateViewModel$onEachIgnoreFirst$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C2321308wS<Object> c2321308wS, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c2321308wS, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Object obj2 = ((C2321308wS) this.L$0).LIZ;
            Function2<Object, Continuation<? super Unit>, Object> function2 = this.$action;
            this.label = 1;
            if (function2.invoke(obj2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
