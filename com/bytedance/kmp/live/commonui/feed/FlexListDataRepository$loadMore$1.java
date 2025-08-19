package com.bytedance.kmp.live.commonui.feed;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.FlexListDataRepository$loadMore$1", f = "FlexListDataFetcher.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2, MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlexListDataRepository$loadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ QueryType $queryType;
    public int label;
    public final /* synthetic */ FlexListDataRepository<P, R> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexListDataRepository$loadMore$1(FlexListDataRepository<P, R> flexListDataRepository, QueryType queryType, Continuation<? super FlexListDataRepository$loadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = flexListDataRepository;
        this.$queryType = queryType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexListDataRepository$loadMore$1(this.this$0, this.$queryType, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FlexListDataRepository loadMore end ");
                    sb.append(this.$queryType.name());
                    OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            FlexListDataRepository$loadMore$1$result$1 flexListDataRepository$loadMore$1$result$1 = new FlexListDataRepository$loadMore$1$result$1(this.this$0, this.$queryType, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, flexListDataRepository$loadMore$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FlowCollector flowCollector = this.this$0.LIZLLL;
        this.label = 2;
        if (flowCollector.emit(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FlexListDataRepository loadMore end ");
        sb2.append(this.$queryType.name());
        OperationPageALogger.LIZIZ(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }
}
