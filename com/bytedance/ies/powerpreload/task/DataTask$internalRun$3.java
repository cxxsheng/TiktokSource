package com.bytedance.ies.powerpreload.task;

import X.C1882060yy1;
import X.InterfaceC1882070yy2;
import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.powerpreload.task.DataTask$internalRun$3", f = "DataTask.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes32.dex */
public final class DataTask$internalRun$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1882070yy2 $preload;
    public Object L$0;
    public Object L$1;
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ DataTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataTask$internalRun$3(DataTask dataTask, InterfaceC1882070yy2 interfaceC1882070yy2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dataTask;
        this.$preload = interfaceC1882070yy2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DataTask$internalRun$3 dataTask$internalRun$3 = new DataTask$internalRun$3(this.this$0, this.$preload, continuation);
        dataTask$internalRun$3.p$ = (CoroutineScope) obj;
        return dataTask$internalRun$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1882060yy1<Object> c1882060yy1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c1882060yy1 = (C1882060yy1) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = this.p$;
            DataTask dataTask = this.this$0;
            c1882060yy1 = dataTask.h;
            if (c1882060yy1 != null) {
                InterfaceC1882070yy2 interfaceC1882070yy2 = this.$preload;
                if (dataTask.e == null) {
                    new Bundle();
                }
                this.L$0 = coroutineScope;
                this.L$1 = c1882060yy1;
                this.label = 1;
                obj = interfaceC1882070yy2.preload();
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (obj != null) {
            c1882060yy1.LIZ.LIZ.postValue(obj);
            return Unit.INSTANCE;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Any");
    }
}
