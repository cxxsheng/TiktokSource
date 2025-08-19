package com.bytedance.ies.ugc.aweme.category.utils;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$suspendCoroutineSafely$2", f = "CoroutinesUtils.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoroutinesUtilsKt$suspendCoroutineSafely$2 extends SuspendLambda implements Function1<Continuation<Object>, Object> {
    public final /* synthetic */ Function1<Continuation<Object>, Unit> $block;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesUtilsKt$suspendCoroutineSafely$2(Function1<? super Continuation<Object>, Unit> function1, Continuation<? super CoroutinesUtilsKt$suspendCoroutineSafely$2> continuation) {
        super(1, continuation);
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CoroutinesUtilsKt$suspendCoroutineSafely$2(this.$block, continuation);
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
            Function1<Continuation<Object>, Unit> function1 = this.$block;
            this.L$0 = function1;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            function1.invoke(new Continuation<T>(cancellableContinuationImpl) { // from class: X.090U
                public final Continuation<T> a;
                public final AtomicBoolean b;

                @Override // kotlin.coroutines.Continuation
                public final CoroutineContext getContext() {
                    return this.a.getContext();
                }

                {
                    Intrinsics.checkNotNullParameter(cancellableContinuationImpl, "continuation");
                    this.a = cancellableContinuationImpl;
                    this.b = new AtomicBoolean();
                }

                @Override // kotlin.coroutines.Continuation
                public final void resumeWith(Object obj2) {
                    if (!this.b.compareAndSet(false, true)) {
                        return;
                    }
                    this.a.resumeWith(obj2);
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
