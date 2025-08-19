package com.ss.android.ugc.aweme.back_ground_play.datasource;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$response$1", f = "BgPlayAwemeRecommendFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class BgPlayAwemeRecommendFlow$request$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FeedItemList>, Object> {
    public int label;

    public BgPlayAwemeRecommendFlow$request$response$1(Continuation<? super BgPlayAwemeRecommendFlow$request$response$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BgPlayAwemeRecommendFlow$request$response$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FeedItemList> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        String eventType;
        String searchId;
        String searchResultId;
        String searchKeyword;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
            Aweme aweme = bgPlayAwemeRecommendFlow.f;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            bgPlayAwemeRecommendFlow.getClass();
            ListenFeedApi listenFeedApi = (ListenFeedApi) BgPlayAwemeRecommendFlow.l.getValue();
            long j = bgPlayAwemeRecommendFlow.a;
            long j2 = bgPlayAwemeRecommendFlow.b;
            bgPlayAwemeRecommendFlow.getClass();
            int i = BgPlayAwemeRecommendFlow.k;
            boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
            FeedParam feedParam = bgPlayAwemeRecommendFlow.e;
            String str = "";
            if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
                eventType = "";
            }
            FeedParam feedParam2 = bgPlayAwemeRecommendFlow.e;
            if (feedParam2 == null || (searchId = feedParam2.getSearchId()) == null) {
                searchId = "";
            }
            FeedParam feedParam3 = bgPlayAwemeRecommendFlow.e;
            if (feedParam3 == null || (searchResultId = feedParam3.getSearchResultId()) == null) {
                searchResultId = "";
            }
            FeedParam feedParam4 = bgPlayAwemeRecommendFlow.e;
            if (feedParam4 != null && (searchKeyword = feedParam4.getSearchKeyword()) != null) {
                str = searchKeyword;
            }
            return listenFeedApi.getRecommendFeedList(j, j2, i, "background_play", 0, aid, zIsAppBackground, 0, eventType, searchId, searchResultId, str).execute().body();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
