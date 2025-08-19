package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import X.C0XH1;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher$loadLatest$1$2$result$1", f = "QPagingFetcher.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class QPagingFetcher$loadLatest$1$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EzPagingResult<Object, Object>>, Object> {
    public int label;
    public final /* synthetic */ QPagingFetcher<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QPagingFetcher$loadLatest$1$2$result$1(QPagingFetcher<Object, Object> qPagingFetcher, Continuation<? super QPagingFetcher$loadLatest$1$2$result$1> continuation) {
        super(2, continuation);
        this.this$0 = qPagingFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QPagingFetcher$loadLatest$1$2$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EzPagingResult<Object, Object>> continuation) {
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
            QPagingFetcher<Object, Object> qPagingFetcher = this.this$0;
            EzPagingSource<Object, Object> ezPagingSource = qPagingFetcher.a;
            C0XH1<Object> c0xh1 = new C0XH1<>(qPagingFetcher.c.LIZIZ, qPagingFetcher.e.LIZIZ);
            this.label = 1;
            obj = ezPagingSource.loadLatest(c0xh1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
