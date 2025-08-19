package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.C972460bIv;
import X.C973460bKX;
import X.C973590bKk;
import X.C975700bO9;
import X.C976460bPN;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.GrouponHomePageRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors.HomePagePrefetchInterceptor$process$2$struct$1", f = "HomePagePrefetchInterceptor.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class HomePagePrefetchInterceptor$process$2$struct$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C973460bKX>, Object> {
    public final /* synthetic */ C973590bKk<C975700bO9> $params;
    public final /* synthetic */ GrouponHomePageRepository $repository;
    public final /* synthetic */ C976460bPN $requestMonitorEvent;
    public final /* synthetic */ C972460bIv $trace;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomePagePrefetchInterceptor$process$2$struct$1(GrouponHomePageRepository grouponHomePageRepository, C973590bKk<C975700bO9> c973590bKk, C976460bPN c976460bPN, C972460bIv c972460bIv, Continuation<? super HomePagePrefetchInterceptor$process$2$struct$1> continuation) {
        super(2, continuation);
        this.$repository = grouponHomePageRepository;
        this.$params = c973590bKk;
        this.$requestMonitorEvent = c976460bPN;
        this.$trace = c972460bIv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomePagePrefetchInterceptor$process$2$struct$1(this.$repository, this.$params, this.$requestMonitorEvent, this.$trace, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C973460bKX> continuation) {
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
            GrouponHomePageRepository grouponHomePageRepository = this.$repository;
            if (grouponHomePageRepository != null) {
                C975700bO9 c975700bO9 = this.$params.LIZJ;
                C976460bPN c976460bPN = this.$requestMonitorEvent;
                C972460bIv c972460bIv = this.$trace;
                this.label = 1;
                obj = grouponHomePageRepository.LJIIIZ(c975700bO9, c976460bPN, c972460bIv, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
