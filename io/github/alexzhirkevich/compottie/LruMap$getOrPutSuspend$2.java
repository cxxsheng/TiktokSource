package io.github.alexzhirkevich.compottie;

import X.C02RG;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LruMap$getOrPutSuspend$2", f = "LruMap.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LruMap$getOrPutSuspend$2 extends SuspendLambda implements Function1<Continuation<Object>, Object> {
    public final /* synthetic */ Object $key;
    public final /* synthetic */ Function1<Continuation<Object>, Object> $put;
    public int label;
    public final /* synthetic */ C02RG<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LruMap$getOrPutSuspend$2(C02RG<Object> c02rg, Object obj, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super LruMap$getOrPutSuspend$2> continuation) {
        super(1, continuation);
        this.this$0 = c02rg;
        this.$key = obj;
        this.$put = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LruMap$getOrPutSuspend$2(this.this$0, this.$key, this.$put, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            C02RG<Object> c02rg = this.this$0;
            Object obj2 = this.$key;
            Object objRemove = c02rg.a.remove(obj2);
            if (objRemove == null) {
                Function1<Continuation<Object>, Object> function1 = this.$put;
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                c02rg.LIZ(obj2, objRemove);
                return objRemove;
            }
        }
        this.this$0.LIZ(this.$key, obj);
        return obj;
    }
}
