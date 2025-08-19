package com.bytedance.applog.priority.original;

import X.C21679319m8;
import X.InterfaceC21680119mG;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.applog.priority.original.Worker$run$1$1$1$1", f = "Worker.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class Worker$run$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C21679319m8<JSONObject> $header;
    public final /* synthetic */ InterfaceC21680119mG $it;
    public final /* synthetic */ long $runTimeSecs;
    public int label;
    public final /* synthetic */ Worker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker$run$1$1$1$1(Worker worker, InterfaceC21680119mG interfaceC21680119mG, C21679319m8<JSONObject> c21679319m8, long j, Continuation<? super Worker$run$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = worker;
        this.$it = interfaceC21680119mG;
        this.$header = c21679319m8;
        this.$runTimeSecs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Worker$run$1$1$1$1(this.this$0, this.$it, this.$header, this.$runTimeSecs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Worker worker = this.this$0;
            InterfaceC21680119mG interfaceC21680119mG = this.$it;
            C21679319m8<JSONObject> c21679319m8 = this.$header;
            long j = this.$runTimeSecs;
            this.label = 1;
            worker.getClass();
            interfaceC21680119mG.LIZIZ(c21679319m8, j);
            if (Unit.INSTANCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
