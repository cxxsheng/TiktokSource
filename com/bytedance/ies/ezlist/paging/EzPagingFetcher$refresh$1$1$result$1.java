package com.bytedance.ies.ezlist.paging;

import X.C0XH1;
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

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
@DebugMetadata(c = "com.bytedance.ies.ezlist.paging.EzPagingFetcher$refresh$1$1$result$1", f = "EzPagingFetcher.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class EzPagingFetcher$refresh$1$1$result$1<Key, Value> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EzPagingResult<Key, Value>>, Object> {
    public final /* synthetic */ C0XH1<Key> $pagingParam;
    public int label;
    public final /* synthetic */ EzPagingFetcher<Key, Value> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzPagingFetcher$refresh$1$1$result$1(EzPagingFetcher<Key, Value> ezPagingFetcher, C0XH1<Key> c0xh1, Continuation<? super EzPagingFetcher$refresh$1$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = ezPagingFetcher;
        this.$pagingParam = c0xh1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EzPagingFetcher$refresh$1$1$result$1(this.this$0, this.$pagingParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EzPagingResult<Key, Value>> continuation) {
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
            EzPagingSource<Key, Value> ezPagingSource = this.this$0.a;
            C0XH1<Key> c0xh1 = this.$pagingParam;
            this.label = 1;
            obj = ezPagingSource.refresh(c0xh1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
