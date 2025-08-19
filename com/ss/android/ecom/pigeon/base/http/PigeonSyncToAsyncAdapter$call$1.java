package com.ss.android.ecom.pigeon.base.http;

import X.C1099700ec9;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.base.http.PigeonSyncToAsyncAdapter$call$1", f = "PigeonSyncToAsyncAdapter.kt", i = {}, l = {MotionEventCompat.AXIS_LTRIGGER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PigeonSyncToAsyncAdapter$call$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super C1099700ec9<E>>, Object> $func;
    public int label;
    public final /* synthetic */ PigeonSyncToAsyncAdapter<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PigeonSyncToAsyncAdapter$call$1(Function1<? super Continuation<? super C1099700ec9<E>>, ? extends Object> function1, PigeonSyncToAsyncAdapter<E> pigeonSyncToAsyncAdapter, Continuation<? super PigeonSyncToAsyncAdapter$call$1> continuation) {
        super(2, continuation);
        this.$func = function1;
        this.this$0 = pigeonSyncToAsyncAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PigeonSyncToAsyncAdapter$call$1(this.$func, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            Function1<Continuation<? super C1099700ec9<E>>, Object> function1 = this.$func;
            this.label = 1;
            obj = function1.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1099700ec9 c1099700ec9 = (C1099700ec9) obj;
        PigeonError pigeonErrorLIZIZ = c1099700ec9.LIZIZ();
        T t2 = c1099700ec9.LIZJ;
        if (pigeonErrorLIZIZ != null) {
            this.this$0.LIZIZ.onFail(pigeonErrorLIZIZ);
        } else if (t2 == 0) {
            this.this$0.LIZIZ.onFail(new PigeonError(10503));
        } else {
            this.this$0.LIZIZ.onSuccess(t2);
        }
        return Unit.INSTANCE;
    }
}
