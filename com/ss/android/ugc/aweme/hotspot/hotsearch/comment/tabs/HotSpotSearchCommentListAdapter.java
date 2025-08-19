package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C383960Eul;
import X.C847730X7g;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.hotspot.hotflow.holders.HotSpotDetailFooterViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class HotSpotSearchCommentListAdapter extends EzListAdapter<Long, HotFlowCardItem> {

    /* renamed from: m, reason: collision with root package name */
    public final HotSearchCommentListFragment f10424m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotSearchCommentListAdapter(HotSearchCommentListFragment fragment) {
        super(new EzListConfig(new C847730X7g(1), null, HotSpotDetailFooterViewHolder.class, null, null, null, null, 122), null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10424m = fragment;
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter.onAttachedToRecyclerView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HotSpotSearchCommentListAdapter.this.LLLLJI().observeLoadError(new C02631(HotSpotSearchCommentListAdapter.this, null));
                HotSpotSearchCommentListAdapter.this.LLLLJI().observeLoadSuccess(new AnonymousClass2(HotSpotSearchCommentListAdapter.this, null));
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter$onAttachedToRecyclerView$1$1", f = "HotSpotSearchCommentListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter$onAttachedToRecyclerView$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C02631 extends SuspendLambda implements Function2<C383960Eul<HotFlowCardItem>, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ HotSpotSearchCommentListAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02631(HotSpotSearchCommentListAdapter hotSpotSearchCommentListAdapter, Continuation<? super C02631> continuation) {
                    super(2, continuation);
                    this.this$0 = hotSpotSearchCommentListAdapter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02631(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(C383960Eul<HotFlowCardItem> c383960Eul, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.LLLLLL(false, true);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter$onAttachedToRecyclerView$1$2", f = "HotSpotSearchCommentListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSpotSearchCommentListAdapter$onAttachedToRecyclerView$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<EzPagingEvent.Success<HotFlowCardItem>, Continuation<? super Unit>, Object> {
                public /* synthetic */ Object L$0;
                public int label;
                public final /* synthetic */ HotSpotSearchCommentListAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(HotSpotSearchCommentListAdapter hotSpotSearchCommentListAdapter, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = hotSpotSearchCommentListAdapter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(EzPagingEvent.Success<HotFlowCardItem> success, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Integer cardType;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
                        if (success.getData().isEmpty()) {
                            this.this$0.LLLLLL(false, true);
                        }
                        HotFlowCardItem hotFlowCardItem = (HotFlowCardItem) CollectionsKt___CollectionsKt.lastOrNull(success.getData());
                        if (hotFlowCardItem != null && (cardType = hotFlowCardItem.getCardType()) != null && cardType.equals(Boxing.boxInt(8))) {
                            this.this$0.LLLLLL(false, true);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        });
    }

    public final Pair<Integer, HotFlowCardItem> LLLLLLLLL(String cid) {
        Comment comment;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Iterator<T> it = LLLLJI().getData().getData().iterator();
        int i = 0;
        while (true) {
            String cid2 = null;
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            HotFlowCardItem hotFlowCardItem = (HotFlowCardItem) next;
            HotFlowCardInfoStruct data = hotFlowCardItem.getData();
            if (data != null && (comment = data.getComment()) != null) {
                cid2 = comment.getCid();
            }
            if (Intrinsics.areEqual(cid2, cid)) {
                return new Pair<>(Integer.valueOf(i), hotFlowCardItem);
            }
            i = i2;
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter
    public final void LLLLLILLIL(boolean z, boolean z2) {
        super.LLLLLILLIL(z, z2);
    }
}
