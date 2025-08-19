package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed;

import X.C979103lS;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.DPPC2FeedDetailFeedDataExtension$doRefresh$2$1", f = "DPPC2FeedDetailFeedDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DPPC2FeedDetailFeedDataExtension$doRefresh$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JsonObject $body;
    public final /* synthetic */ Continuation<List<? extends Aweme>> $continuation;
    public int label;
    public final /* synthetic */ DPPC2FeedDetailFeedDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DPPC2FeedDetailFeedDataExtension$doRefresh$2$1(JsonObject jsonObject, DPPC2FeedDetailFeedDataExtension dPPC2FeedDetailFeedDataExtension, Continuation<? super List<? extends Aweme>> continuation, Continuation<? super DPPC2FeedDetailFeedDataExtension$doRefresh$2$1> continuation2) {
        super(2, continuation2);
        this.$body = jsonObject;
        this.this$0 = dPPC2FeedDetailFeedDataExtension;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DPPC2FeedDetailFeedDataExtension$doRefresh$2$1(this.$body, this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final boolean z;
        HashMap<String, Object> mapHashMapOf;
        QArchLiveData<List<Aweme>> qArchLiveDataXl1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$body != null) {
                z = true;
            } else {
                z = false;
            }
            DetailPagePanelFlow injectData = this.this$0.getInjectData();
            if (injectData != null && (qArchLiveDataXl1 = injectData.Xl1(DetailPagePanelFlow.RequestType.Refresh)) != null) {
                FragmentActivity activity = this.this$0.getActivity();
                final DPPC2FeedDetailFeedDataExtension dPPC2FeedDetailFeedDataExtension = this.this$0;
                final Continuation<List<? extends Aweme>> continuation = this.$continuation;
                C979103lS.LIZ(qArchLiveDataXl1, activity, new Observer() { // from class: X.0LPS
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        List listEmptyList = (List) obj2;
                        int size = 0;
                        dPPC2FeedDetailFeedDataExtension.isRefreshing = false;
                        if (listEmptyList != null) {
                            size = listEmptyList.size();
                        }
                        if (z && size == 1) {
                            dPPC2FeedDetailFeedDataExtension.loadMore();
                        }
                        Continuation<List<? extends Aweme>> continuation2 = continuation;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Result.m1866constructorimpl(listEmptyList);
                        continuation2.resumeWith(listEmptyList);
                    }
                });
            }
            DetailPagePanelFlow injectData2 = this.this$0.getInjectData();
            if (injectData2 != null) {
                JsonObject jsonObject = this.$body;
                if (jsonObject != null) {
                    mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("query_chunk_full_data_body", jsonObject));
                } else {
                    mapHashMapOf = null;
                }
                injectData2.qU(mapHashMapOf);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
