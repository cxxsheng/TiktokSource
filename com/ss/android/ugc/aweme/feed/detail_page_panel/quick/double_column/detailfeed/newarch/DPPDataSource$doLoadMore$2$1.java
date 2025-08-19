package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch;

import Y.AObjectS70S0200000_13;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doLoadMore$2$1", f = "DPPDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DPPDataSource$doLoadMore$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<List<? extends Aweme>> $continuation;
    public int label;
    public final /* synthetic */ DPPDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DPPDataSource$doLoadMore$2$1(DPPDataSource dPPDataSource, Continuation<? super List<? extends Aweme>> continuation, Continuation<? super DPPDataSource$doLoadMore$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = dPPDataSource;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DPPDataSource$doLoadMore$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            QArchLiveData<List<Aweme>> qArchLiveDataXl1 = this.this$0.b.Xl1(DetailPagePanelFlow.RequestType.LoadMore);
            AObjectS70S0200000_13 aObjectS70S0200000_13 = new AObjectS70S0200000_13(this.$continuation, qArchLiveDataXl1, 2);
            if (qArchLiveDataXl1 != null) {
                qArchLiveDataXl1.observeForever(aObjectS70S0200000_13);
            }
            this.this$0.b.rl1(null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
