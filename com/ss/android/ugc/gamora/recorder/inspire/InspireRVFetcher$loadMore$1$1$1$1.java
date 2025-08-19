package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.LoadType;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadMore$1$1$1$1", f = "InspireRVFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireRVFetcher$loadMore$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IFetcherCallback<InspirePanel> $callback;
    public final /* synthetic */ List<MaterialDetail> $it;
    public final /* synthetic */ Pair<List<MaterialDetail>, Boolean> $searchAndRecommendInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InspireRVFetcher$loadMore$1$1$1$1(IFetcherCallback<? super InspirePanel> iFetcherCallback, List<MaterialDetail> list, Pair<? extends List<MaterialDetail>, Boolean> pair, Continuation<? super InspireRVFetcher$loadMore$1$1$1$1> continuation) {
        super(2, continuation);
        this.$callback = iFetcherCallback;
        this.$it = list;
        this.$searchAndRecommendInfo = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireRVFetcher$loadMore$1$1$1$1(this.$callback, this.$it, this.$searchAndRecommendInfo, continuation);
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
            this.$callback.onFetchSuccess(LoadType.MORE, new InspirePanel(this.$it, this.$searchAndRecommendInfo.getSecond().booleanValue(), false));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
