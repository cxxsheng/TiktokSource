package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C09I9;
import X.C0LTQ;
import X.C1352470lBq;
import X.C1972707hK;
import X.C1B3W;
import X.C21331418Td;
import X.C882420Ycn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1", f = "MLVideoChannelOutFlowRepository.kt", i = {0}, l = {285, 323}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u245"}, s = {"L$1"})
/* loaded from: classes42.dex */
public final class MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I9<C1B3W>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, Continuation<? super MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1> continuation) {
        super(2, continuation);
        this.this$0 = mLVideoChannelOutFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1 mLVideoChannelOutFlowRepository$loadNoDidPreloadData$1 = new MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1(this.this$0, continuation);
        mLVideoChannelOutFlowRepository$loadNoDidPreloadData$1.L$0 = obj;
        return mLVideoChannelOutFlowRepository$loadNoDidPreloadData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I9<C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository;
        String aid;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.rep.MLVideoChannelOutFlowRepository$loadNoDidPreloadData$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objAwait);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$1;
            mLVideoChannelOutFlowRepository = (MLVideoChannelOutFlowRepository) this.L$0;
            ResultKt.throwOnFailure(objAwait);
        } else {
            ResultKt.throwOnFailure(objAwait);
            flowCollector = (FlowCollector) this.L$0;
            if (!this.this$0.LJIIL) {
                mLVideoChannelOutFlowRepository = this.this$0;
                MLVideoChannelCacheManager.LIZ.getClass();
                Deferred<MLViewChannelResponse> deferred = MLVideoChannelCacheManager.LJI;
                if (deferred != null) {
                    this.L$0 = mLVideoChannelOutFlowRepository;
                    this.L$1 = flowCollector;
                    this.label = 1;
                    objAwait = deferred.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        MLViewChannelResponse mLViewChannelResponse = (MLViewChannelResponse) objAwait;
        if (mLViewChannelResponse != null) {
            MLVideoChannelCacheManager.LIZ.getClass();
            MLVideoChannelCacheManager.LJI = null;
            if (!Intrinsics.areEqual(mLViewChannelResponse.LJJLIIIJLJLI(), "sort")) {
                C21331418Td.LIZIZ("providerHeader is not sort, 不使用noDid数据");
                return Unit.INSTANCE;
            }
            List<Aweme> feedList = mLViewChannelResponse.getFeedList();
            if (!mLVideoChannelOutFlowRepository.LJIIL) {
                C0LTQ c0ltq = new C0LTQ(feedList);
                DataFilterManager dataFilterManager = mLVideoChannelOutFlowRepository.LIZIZ;
                List<Aweme> listLIZ = c0ltq.LIZ();
                if (listLIZ == null) {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                List<? extends Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.toMutableList((Collection) dataFilterManager.LIZ(listLIZ)), 6));
                List<C2Model> listLJ = mLVideoChannelOutFlowRepository.LJI().LJ(mLVideoChannelOutFlowRepository.LJI().LIZIZ(mutableList));
                if (mutableList != null) {
                    int i2 = 0;
                    for (Object obj2 : mutableList) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme = (Aweme) obj2;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        C1352470lBq.LIZ.add(aid);
                        C882420Ycn c882420Ycn = C1972707hK.LIZ;
                        String requestId = aweme.getRequestId();
                        LogPbBean logPbBean = new LogPbBean();
                        logPbBean.setImprId(aweme.getRequestId());
                        c882420Ycn.LJII(logPbBean, requestId);
                        i2 = i3;
                    }
                }
                if (!mLVideoChannelOutFlowRepository.LJIIL) {
                    mLVideoChannelOutFlowRepository.LJIILIIL = true;
                    Lazy lazy = PageMonitor.LIZ;
                    PageMonitor.LJJZZI = true;
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    C09I9 c09i9 = new C09I9(new C1B3W(ProcessType.REPLACE, listLJ, CacheSetting.LIZ().LIZ(), false, 0, false, 48));
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (flowCollector.emit(c09i9, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    mLVideoChannelOutFlowRepository.LJI().LJIJI();
                }
                return Unit.INSTANCE;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
