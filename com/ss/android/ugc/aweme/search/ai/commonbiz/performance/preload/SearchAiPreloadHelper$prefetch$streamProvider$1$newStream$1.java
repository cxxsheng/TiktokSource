package com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload;

import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload.SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1", f = "SearchAiPreloadHelper.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<String, Unit> $onStreamOpen;
    public final /* synthetic */ String $path;
    public final /* synthetic */ Map<String, Object> $requestParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1(Function1<? super String, Unit> function1, String str, Map<String, ? extends Object> map, Continuation<? super SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1> continuation) {
        super(2, continuation);
        this.$onStreamOpen = function1;
        this.$path = str;
        this.$requestParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1(this.$onStreamOpen, this.$path, this.$requestParams, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1 searchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1 = new SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1(this.$path, this.$requestParams, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, searchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Intrinsics.checkNotNullExpressionValue(obj, "withContext(...)");
        this.$onStreamOpen.invoke(obj);
        return Unit.INSTANCE;
    }
}
