package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.LoadType;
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

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher$loadFirst$2$handleSuccess$2", f = "InspireRVFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InspireRVFetcher$loadFirst$2$handleSuccess$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IFetcherCallback<InspirePanel> $callback;
    public final /* synthetic */ List<MaterialDetail> $data;
    public final /* synthetic */ boolean $hasMore;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InspireRVFetcher$loadFirst$2$handleSuccess$2(IFetcherCallback<? super InspirePanel> iFetcherCallback, List<MaterialDetail> list, boolean z, Continuation<? super InspireRVFetcher$loadFirst$2$handleSuccess$2> continuation) {
        super(2, continuation);
        this.$callback = iFetcherCallback;
        this.$data = list;
        this.$hasMore = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InspireRVFetcher$loadFirst$2$handleSuccess$2(this.$callback, this.$data, this.$hasMore, continuation);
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
            this.$callback.onFetchSuccess(LoadType.FIRST, new InspirePanel(this.$data, this.$hasMore, false));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
