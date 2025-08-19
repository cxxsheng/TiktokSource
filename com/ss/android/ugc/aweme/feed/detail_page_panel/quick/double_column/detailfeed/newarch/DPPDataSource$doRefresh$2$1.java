package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch;

import X.C979103lS;
import Y.AObjectS70S0200000_13;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource$doRefresh$2$1", f = "DPPDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DPPDataSource$doRefresh$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JsonObject $body;
    public final /* synthetic */ Continuation<List<? extends Aweme>> $continuation;
    public int label;
    public final /* synthetic */ DPPDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DPPDataSource$doRefresh$2$1(DPPDataSource dPPDataSource, JsonObject jsonObject, Continuation<? super List<? extends Aweme>> continuation, Continuation<? super DPPDataSource$doRefresh$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = dPPDataSource;
        this.$body = jsonObject;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DPPDataSource$doRefresh$2$1(this.this$0, this.$body, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap<String, Object> mapHashMapOf;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            QArchLiveData<List<Aweme>> qArchLiveDataXl1 = this.this$0.b.Xl1(DetailPagePanelFlow.RequestType.Refresh);
            if (qArchLiveDataXl1 != null) {
                C979103lS.LIZ(qArchLiveDataXl1, this.this$0.LJIILL().getActivity(), new AObjectS70S0200000_13(this.this$0, this.$continuation, 3));
            }
            DetailPagePanelFlow detailPagePanelFlow = this.this$0.b;
            JsonObject jsonObject = this.$body;
            if (jsonObject != null) {
                mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("query_chunk_full_data_body", jsonObject));
            } else {
                mapHashMapOf = null;
            }
            detailPagePanelFlow.qU(mapHashMapOf);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
