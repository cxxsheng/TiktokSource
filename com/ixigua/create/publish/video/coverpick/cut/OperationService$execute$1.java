package com.ixigua.create.publish.video.coverpick.cut;

import X.AbstractC972770bJQ;
import X.C1777200wEt;
import X.C1777240wEx;
import X.C1777330wF6;
import X.C1777350wF8;
import X.InterfaceC1777250wEy;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.OperationService$execute$1", f = "OperationService.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class OperationService$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC972770bJQ $action;
    public final /* synthetic */ InterfaceC1777250wEy $listener;
    public int label;
    public final /* synthetic */ OperationService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperationService$execute$1(AbstractC972770bJQ abstractC972770bJQ, OperationService operationService, InterfaceC1777250wEy interfaceC1777250wEy, Continuation<? super OperationService$execute$1> continuation) {
        super(2, continuation);
        this.$action = abstractC972770bJQ;
        this.this$0 = operationService;
        this.$listener = interfaceC1777250wEy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OperationService$execute$1(this.$action, this.this$0, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC1777250wEy interfaceC1777250wEy;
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
            AbstractC972770bJQ abstractC972770bJQ = this.$action;
            C1777330wF6 c1777330wF6 = this.this$0.b;
            this.label = 1;
            obj = abstractC972770bJQ.LIZ(c1777330wF6, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1777240wEx c1777240wEx = (C1777240wEx) obj;
        C1777350wF8 c1777350wF8LIZ = this.this$0.c.LIZ();
        c1777350wF8LIZ.LJ = System.currentTimeMillis();
        this.this$0.e.onNext(new C1777200wEt(c1777350wF8LIZ, this.$action, c1777240wEx));
        if (c1777240wEx != null && (interfaceC1777250wEy = this.$listener) != null) {
            interfaceC1777250wEy.LIZ(c1777240wEx);
        }
        return Unit.INSTANCE;
    }
}
