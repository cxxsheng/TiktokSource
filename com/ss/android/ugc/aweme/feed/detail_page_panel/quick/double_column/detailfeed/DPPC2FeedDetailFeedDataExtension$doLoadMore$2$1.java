package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed;

import Y.AObjectS66S0200000_4;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.DPPC2FeedDetailFeedDataExtension$doLoadMore$2$1", f = "DPPC2FeedDetailFeedDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DPPC2FeedDetailFeedDataExtension$doLoadMore$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<List<? extends Aweme>> $continuation;
    public int label;
    public final /* synthetic */ DPPC2FeedDetailFeedDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DPPC2FeedDetailFeedDataExtension$doLoadMore$2$1(DPPC2FeedDetailFeedDataExtension dPPC2FeedDetailFeedDataExtension, Continuation<? super List<? extends Aweme>> continuation, Continuation<? super DPPC2FeedDetailFeedDataExtension$doLoadMore$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = dPPC2FeedDetailFeedDataExtension;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DPPC2FeedDetailFeedDataExtension$doLoadMore$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QArchLiveData<List<Aweme>> qArchLiveDataXl1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DetailPagePanelFlow injectData = this.this$0.getInjectData();
            if (injectData != null) {
                qArchLiveDataXl1 = injectData.Xl1(DetailPagePanelFlow.RequestType.LoadMore);
            } else {
                qArchLiveDataXl1 = null;
            }
            AObjectS66S0200000_4 aObjectS66S0200000_4 = new AObjectS66S0200000_4(this.$continuation, qArchLiveDataXl1, 8);
            if (qArchLiveDataXl1 != null) {
                qArchLiveDataXl1.observeForever(aObjectS66S0200000_4);
            }
            DetailPagePanelFlow injectData2 = this.this$0.getInjectData();
            if (injectData2 != null) {
                injectData2.rl1(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
