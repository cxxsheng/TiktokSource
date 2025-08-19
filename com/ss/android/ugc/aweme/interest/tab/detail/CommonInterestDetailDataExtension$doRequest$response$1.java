package com.ss.android.ugc.aweme.interest.tab.detail;

import X.C1972707hK;
import X.C1BH6;
import X.C1BH7;
import X.C555740Lk9;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$response$1", f = "CommonInterestDetailDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class CommonInterestDetailDataExtension$doRequest$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
    public final /* synthetic */ boolean $isFromRefresh;
    public int label;
    public final /* synthetic */ CommonInterestDetailDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonInterestDetailDataExtension$doRequest$response$1(CommonInterestDetailDataExtension commonInterestDetailDataExtension, boolean z, Continuation<? super CommonInterestDetailDataExtension$doRequest$response$1> continuation) {
        super(2, continuation);
        this.this$0 = commonInterestDetailDataExtension;
        this.$isFromRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonInterestDetailDataExtension$doRequest$response$1(this.this$0, this.$isFromRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String imprId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1BH6 c1bh6CreateRequestParams = this.this$0.createRequestParams();
            if (this.$isFromRefresh) {
                c1bh6CreateRequestParams.k = Boxing.boxInt(1);
                c1bh6CreateRequestParams.a = 1;
            } else {
                c1bh6CreateRequestParams.k = Boxing.boxInt(2);
                c1bh6CreateRequestParams.a = 4;
            }
            SsResponse<FeedItemList> ssResponseExecute = C1BH7.LIZJ(this.this$0.getApi(), c1bh6CreateRequestParams, "homepage_square").execute();
            C555740Lk9.LIZ(c1bh6CreateRequestParams, ssResponseExecute);
            if (ssResponseExecute.isSuccessful() && ssResponseExecute.body().status_code == 0) {
                this.this$0.maxCursor = ssResponseExecute.body().getMaxCursor();
                this.this$0.minCursor = ssResponseExecute.body().getMinCursor();
                this.this$0.haseMore = ssResponseExecute.body().isHasMore();
                LogPbBean logPb = ssResponseExecute.body().getLogPb();
                if (logPb != null) {
                    C1972707hK.LIZ.LJII(logPb, logPb.getImprId());
                }
                List<Aweme> items = ssResponseExecute.body().getItems();
                if (items != null) {
                    for (Aweme aweme : items) {
                        LogPbBean logPb2 = ssResponseExecute.body().getLogPb();
                        if (logPb2 != null) {
                            imprId = logPb2.getImprId();
                        } else {
                            imprId = null;
                        }
                        aweme.setRequestId(imprId);
                        aweme.logPb = ssResponseExecute.body().getLogPb();
                    }
                }
            }
            List<Aweme> items2 = ssResponseExecute.body().getItems();
            if (items2 == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return items2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
