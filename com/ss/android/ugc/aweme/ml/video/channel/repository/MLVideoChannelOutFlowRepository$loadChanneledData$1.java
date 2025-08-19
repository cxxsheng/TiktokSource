package com.ss.android.ugc.aweme.ml.video.channel.repository;

import X.C09I9;
import X.C1972707hK;
import X.C1B3W;
import X.C21331418Td;
import X.C882420Ycn;
import X.InterfaceC2202891B3k;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository$loadChanneledData$1", f = "MLVideoChannelOutFlowRepository.kt", i = {}, l = {367}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class MLVideoChannelOutFlowRepository$loadChanneledData$1 extends SuspendLambda implements Function2<FlowCollector<? super C09I9<C1B3W>>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MLVideoChannelOutFlowRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoChannelOutFlowRepository$loadChanneledData$1(MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository, Continuation<? super MLVideoChannelOutFlowRepository$loadChanneledData$1> continuation) {
        super(2, continuation);
        this.this$0 = mLVideoChannelOutFlowRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MLVideoChannelOutFlowRepository$loadChanneledData$1 mLVideoChannelOutFlowRepository$loadChanneledData$1 = new MLVideoChannelOutFlowRepository$loadChanneledData$1(this.this$0, continuation);
        mLVideoChannelOutFlowRepository$loadChanneledData$1.L$0 = obj;
        return mLVideoChannelOutFlowRepository$loadChanneledData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C09I9<C1B3W>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        List<Aweme> feedList;
        ChanFeedVideoStruct chanFeedVideoStruct;
        ChanFeedVideoStruct chanFeedVideoStruct2;
        List<Aweme> feedList2;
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Lazy lazy = MLFeedPreloadRepository.LIZ;
            if (!MLFeedPreloadRepository.LJ) {
                return Unit.INSTANCE;
            }
            MLViewChannelResponse mLViewChannelResponse = MLFeedPreloadRepository.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadChanneledData: feedList size: ");
            if (mLViewChannelResponse != null && (feedList2 = mLViewChannelResponse.getFeedList()) != null) {
                numBoxInt = Boxing.boxInt(feedList2.size());
            } else {
                numBoxInt = null;
            }
            sb.append(numBoxInt);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            if (mLViewChannelResponse != null && (feedList = mLViewChannelResponse.getFeedList()) != null && !feedList.isEmpty()) {
                String str = MLFeedPreloadRepository.LJFF;
                String str2 = MLFeedPreloadRepository.LJI;
                List<Aweme> feedList3 = mLViewChannelResponse.getFeedList();
                if (feedList3 != null) {
                    MLVideoChannelOutFlowRepository mLVideoChannelOutFlowRepository = this.this$0;
                    for (Aweme aweme : feedList3) {
                        if (Intrinsics.areEqual(aweme.getAuthorUid(), str2) && (chanFeedVideoStruct2 = aweme.chanFeedVideo) != null) {
                            chanFeedVideoStruct2.source = "same_author";
                        }
                        if (Intrinsics.areEqual(aweme.getGroupId(), str) && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                            chanFeedVideoStruct.source = "just_watched";
                        }
                        Object value = mLVideoChannelOutFlowRepository.LJIIJ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((IAwemeService) value).LLIIIZ(aweme);
                        C882420Ycn c882420Ycn = C1972707hK.LIZ;
                        String requestId = aweme.getRequestId();
                        LogPbBean logPbBean = new LogPbBean();
                        logPbBean.setImprId(aweme.getRequestId());
                        c882420Ycn.LJII(logPbBean, requestId);
                    }
                }
                InterfaceC2202891B3k interfaceC2202891B3kLJI = this.this$0.LJI();
                List<Aweme> feedList4 = mLViewChannelResponse.getFeedList();
                if (feedList4 == null) {
                    feedList4 = CollectionsKt__CollectionsKt.emptyList();
                }
                List<Aweme> listLIZIZ = interfaceC2202891B3kLJI.LIZIZ(feedList4);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadChanneledData classifyData ：");
                sb2.append(listLIZIZ.size());
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                List<C2Model> listLJ = this.this$0.LJI().LJ(listLIZIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadChanneledData transformData ：");
                sb3.append(listLJ.size());
                C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
                if (!listLJ.isEmpty()) {
                    C09I9 c09i9 = new C09I9(new C1B3W(ProcessType.REPLACE, listLJ, true, false, 0, false, 48));
                    this.label = 1;
                    if (flowCollector.emit(c09i9, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0.LJI().LJIJI();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
