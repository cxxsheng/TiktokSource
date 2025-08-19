package com.ss.android.ugc.aweme.localize.service.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [V] */
@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable$commitSuspend$2", f = "LocalizeRunnable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeRunnable$commitSuspend$2<V> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super V>, Object> {
    public int label;
    public final /* synthetic */ LocalizeRunnable<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeRunnable$commitSuspend$2(LocalizeRunnable<V> localizeRunnable, Continuation<? super LocalizeRunnable$commitSuspend$2> continuation) {
        super(2, continuation);
        this.this$0 = localizeRunnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeRunnable$commitSuspend$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super V> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.LIZ.invoke();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
