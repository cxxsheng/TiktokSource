package com.bytedance.kmp.live.ug.livetab.capsule.feedup;

import X.C370440EXn;
import X.C372670EcY;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.bean.base.LiveResponse;
import com.bytedance.kmp.network.KmpNetworkManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.feedup.FeedUpRepository$fetchFeedUpInfo$2", f = "FeedUpRepository.kt", i = {0, 1}, l = {MotionEventCompat.AXIS_GENERIC_16, MotionEventCompat.AXIS_GENERIC_2, MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class FeedUpRepository$fetchFeedUpInfo$2 extends SuspendLambda implements Function2<FlowCollector<? super FeedFollowUpVisitData>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C372670EcY this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedUpRepository$fetchFeedUpInfo$2(C372670EcY c372670EcY, Continuation<? super FeedUpRepository$fetchFeedUpInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = c372670EcY;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedUpRepository$fetchFeedUpInfo$2 feedUpRepository$fetchFeedUpInfo$2 = new FeedUpRepository$fetchFeedUpInfo$2(this.this$0, continuation);
        feedUpRepository$fetchFeedUpInfo$2.L$0 = obj;
        return feedUpRepository$fetchFeedUpInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super FeedFollowUpVisitData> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0095: INVOKE (r0 I:java.lang.Object) = (r4 I:kotlinx.coroutines.flow.FlowCollector), (r5 I:java.lang.Object), (r10 I:kotlin.coroutines.Continuation) INTERFACE call: kotlinx.coroutines.flow.FlowCollector.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object A[MD:(T, kotlin.coroutines.Continuation<? super kotlin.Unit>):java.lang.Object (m)] (LINE:17170581), block:B:27:0x006a */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlinx.coroutines.flow.FlowCollector] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? Emit;
        FlowCollector flowCollector;
        FeedFollowUpVisitData feedFollowUpVisitData;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.km.l.ug.liv254.capsule.feedup.FeedUpRepository$fetchFeedUpInfo$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedup request failed: ");
            sb.append(e.getMessage());
            C370440EXn.LIZIZ("FeedUpRepository", StringBuilderCache.release(sb));
            this.L$0 = null;
            this.label = 3;
            if (Emit.emit(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            KmpNetworkManager kmpNetworkManager = KmpNetworkManager.LIZ;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            FeedUpRepository$fetchFeedUpInfo$2$invokeSuspend$$inlined$get$default$1 feedUpRepository$fetchFeedUpInfo$2$invokeSuspend$$inlined$get$default$1 = new FeedUpRepository$fetchFeedUpInfo$2$invokeSuspend$$inlined$get$default$1(null, "https://webcast.amemv.com/webcast/feed/follow_up_visit/", null, null);
            this.L$0 = flowCollector;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, feedUpRepository$fetchFeedUpInfo$2$invokeSuspend$$inlined$get$default$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LiveResponse liveResponse = (LiveResponse) obj;
        this.this$0.getClass();
        C370440EXn.LIZJ("FeedUpRepository", "fetchFeedUpInfo success");
        if (liveResponse == null) {
            feedFollowUpVisitData = null;
        } else {
            feedFollowUpVisitData = (FeedFollowUpVisitData) liveResponse.LIZ;
        }
        this.L$0 = flowCollector;
        this.label = 2;
        if (flowCollector.emit(feedFollowUpVisitData, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
