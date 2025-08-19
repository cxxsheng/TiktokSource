package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher$refresh$1$2", f = "QPagingFetcher.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class QPagingFetcher$refresh$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ QPagingFetcher<Key, Value> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QPagingFetcher$refresh$1$2(QPagingFetcher<Key, Value> qPagingFetcher, Continuation<? super QPagingFetcher$refresh$1$2> continuation) {
        super(2, continuation);
        this.this$0 = qPagingFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QPagingFetcher$refresh$1$2(this.this$0, continuation);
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
            this.this$0.e.LIZJ(null, null);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            QPagingFetcher$refresh$1$2$result$1 qPagingFetcher$refresh$1$2$result$1 = new QPagingFetcher$refresh$1$2$result$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, qPagingFetcher$refresh$1$2$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        EzPagingResult ezPagingResult = (EzPagingResult) obj;
        if (this.this$0.f) {
            return Unit.INSTANCE;
        }
        ezPagingResult.getClass();
        if (ezPagingResult instanceof EzPagingResult.Success) {
            Intrinsics.checkNotNull(ezPagingResult, "null cannot be cast to non-null type com.bytedance.ies.ezlist.paging.EzPagingResult.Success<Key of com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher, Value of com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher>");
            EzPagingResult.Success success = (EzPagingResult.Success) ezPagingResult;
            this.this$0.e.LIZJ(success.LIZ, success.LIZIZ);
            QPagingFetcher<Key, Value> qPagingFetcher = this.this$0;
            qPagingFetcher.b.LIZIZ(this.this$0.a.getKey(), success.LIZJ, qPagingFetcher.e.LIZIZ(), this.this$0.e.LIZ());
        } else {
            QPagingFetcher<Key, Value> qPagingFetcher2 = this.this$0;
            Throwable thLIZ = ezPagingResult.LIZ();
            Intrinsics.checkNotNull(thLIZ);
            qPagingFetcher2.LIZIZ(thLIZ, EzPagingLoadType.REFRESH, this.this$0.a.getKey());
        }
        this.this$0.LIZJ(ezPagingResult instanceof EzPagingResult.Success);
        return Unit.INSTANCE;
    }
}
