package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import X.C850260XGz;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher$loadMore$1$2", f = "QPagingFetcher.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class QPagingFetcher$loadMore$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ QPagingFetcher<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QPagingFetcher$loadMore$1$2(QPagingFetcher<Object, Object> qPagingFetcher, Continuation<? super QPagingFetcher$loadMore$1$2> continuation) {
        super(2, continuation);
        this.this$0 = qPagingFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QPagingFetcher$loadMore$1$2(this.this$0, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            QPagingFetcher$loadMore$1$2$result$1 qPagingFetcher$loadMore$1$2$result$1 = new QPagingFetcher$loadMore$1$2$result$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, qPagingFetcher$loadMore$1$2$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        EzPagingResult ezPagingResult = (EzPagingResult) obj;
        if (this.this$0.f) {
            return Unit.INSTANCE;
        }
        EzPagingResult.Success success = (EzPagingResult.Success) ezPagingResult;
        success.getClass();
        C850260XGz.LIZ(this.this$0.e, null, success.LIZIZ, 1);
        QPagingFetcher<Object, Object> qPagingFetcher = this.this$0;
        qPagingFetcher.b.LIZ(this.this$0.a.getKey(), success.LIZJ, qPagingFetcher.e.LIZ());
        this.this$0.LIZJ(true);
        return Unit.INSTANCE;
    }
}
