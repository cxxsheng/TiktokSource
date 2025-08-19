package com.ss.android.ugc.aweme.localize.service.storage.read;

import X.C378090ElI;
import java.util.List;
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
@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.read.LocalizePrimaryTableReadRunnable$commitSuspend$2", f = "LocalizePrimaryTableReadRunnable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizePrimaryTableReadRunnable$commitSuspend$2<V> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C378090ElI<List<? extends V>>>, Object> {
    public int label;
    public final /* synthetic */ LocalizePrimaryTableReadRunnable<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizePrimaryTableReadRunnable$commitSuspend$2(LocalizePrimaryTableReadRunnable<V> localizePrimaryTableReadRunnable, Continuation<? super LocalizePrimaryTableReadRunnable$commitSuspend$2> continuation) {
        super(2, continuation);
        this.this$0 = localizePrimaryTableReadRunnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizePrimaryTableReadRunnable$commitSuspend$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C378090ElI<List<V>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.commit();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
