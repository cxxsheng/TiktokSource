package com.bytedance.ies.ugc.aha.util.coroutines;

import X.C09I5;
import X.C09I9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.bytedance.ies.ugc.aha.util.coroutines.ResultKt$onSuccess$1", f = "Result.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ResultKt$onSuccess$1<T> extends SuspendLambda implements Function2<C09I5<? extends T>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<T, Unit> $onSuccess;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResultKt$onSuccess$1(Function1<? super T, Unit> function1, Continuation<? super ResultKt$onSuccess$1> continuation) {
        super(2, continuation);
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResultKt$onSuccess$1 resultKt$onSuccess$1 = new ResultKt$onSuccess$1(this.$onSuccess, continuation);
        resultKt$onSuccess$1.L$0 = obj;
        return resultKt$onSuccess$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C09I5<? extends T> c09i5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09i5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            C09I5 c09i5 = (C09I5) this.L$0;
            if (c09i5 instanceof C09I9) {
                this.$onSuccess.invoke(((C09I9) c09i5).LIZIZ);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
