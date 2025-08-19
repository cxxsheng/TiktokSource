package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C0XEX;
import X.C395580FWf;
import X.C859370Xgi;
import X.RunnableC859260XgX;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.AdditionalInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.HotSearchViewPointViewModel;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS124S0101000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment$initViewModel$1", f = "HotSearchViewPointFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class HotSearchViewPointFragment$initViewModel$1 extends SuspendLambda implements Function2<EzPagingEvent.Success<HotViewPointItem>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HotSearchViewPointFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchViewPointFragment$initViewModel$1(HotSearchViewPointFragment hotSearchViewPointFragment, Continuation<? super HotSearchViewPointFragment$initViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = hotSearchViewPointFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HotSearchViewPointFragment$initViewModel$1 hotSearchViewPointFragment$initViewModel$1 = new HotSearchViewPointFragment$initViewModel$1(this.this$0, continuation);
        hotSearchViewPointFragment$initViewModel$1.L$0 = obj;
        return hotSearchViewPointFragment$initViewModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<HotViewPointItem> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DmtStatusView dmtStatusView;
        String landViewPointId;
        MutableLiveData<AdditionalInfoStruct> mutableLiveData;
        HotSearchCommentParam hotSearchCommentParam;
        HotSearchCommentParam hotSearchCommentParam2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
            HotSearchViewPointListAdapter hotSearchViewPointListAdapter = this.this$0.d;
            int iIntValue = 0;
            if (hotSearchViewPointListAdapter != null) {
                hotSearchViewPointListAdapter.LLLLLL(true, false);
            }
            if (success instanceof EzPagingEvent.Success.Refresh) {
                if (success.getData().isEmpty()) {
                    DmtStatusView dmtStatusView2 = this.this$0.g;
                    if (dmtStatusView2 != null) {
                        dmtStatusView2.showEmpty();
                    }
                } else {
                    DmtStatusView dmtStatusView3 = this.this$0.g;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.setVisibility(8);
                    }
                    HotSearchViewPointViewModel hotSearchViewPointViewModel = this.this$0.e;
                    String previousPage = null;
                    if (hotSearchViewPointViewModel != null && (hotSearchCommentParam2 = hotSearchViewPointViewModel.h) != null) {
                        landViewPointId = hotSearchCommentParam2.getLandViewPointId();
                    } else {
                        landViewPointId = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(landViewPointId)) {
                        HotSearchViewPointListAdapter hotSearchViewPointListAdapter2 = this.this$0.d;
                        if (hotSearchViewPointListAdapter2 != null) {
                            if (landViewPointId == null) {
                                landViewPointId = "";
                            }
                            Iterator<T> it = hotSearchViewPointListAdapter2.LLLLJI().getData().getData().iterator();
                            int i = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                HotViewPointItem hotViewPointItem = (HotViewPointItem) next;
                                if (Intrinsics.areEqual(hotViewPointItem.getViewpointId(), landViewPointId)) {
                                    iIntValue = ((Number) new Pair(Integer.valueOf(i), hotViewPointItem).getFirst()).intValue();
                                    break;
                                }
                                i = i2;
                            }
                        }
                        HotSearchViewPointViewModel hotSearchViewPointViewModel2 = this.this$0.e;
                        if (hotSearchViewPointViewModel2 != null && (hotSearchCommentParam = hotSearchViewPointViewModel2.h) != null) {
                            previousPage = hotSearchCommentParam.getPreviousPage();
                        }
                        if (Intrinsics.areEqual(previousPage, "search_discussion_tab")) {
                            HotSearchViewPointFragment hotSearchViewPointFragment = this.this$0;
                            RecyclerView recyclerView = hotSearchViewPointFragment.c;
                            if (recyclerView != null) {
                                TimonTransmit.android_view_View_post(recyclerView, new RunnableC859260XgX(hotSearchViewPointFragment, iIntValue));
                            }
                            this.this$0.l = true;
                        } else {
                            HotSearchViewPointFragment hotSearchViewPointFragment2 = this.this$0;
                            C859370Xgi c859370Xgi = hotSearchViewPointFragment2.f;
                            if (c859370Xgi != null && (mutableLiveData = c859370Xgi.e) != null) {
                                mutableLiveData.observe(hotSearchViewPointFragment2.getViewLifecycleOwner(), new C395580FWf(new ALambdaS124S0101000_20(this.this$0, iIntValue, 4)));
                            }
                        }
                    }
                }
            } else if ((success instanceof C0XEX) && (dmtStatusView = this.this$0.g) != null) {
                dmtStatusView.setVisibility(8);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
