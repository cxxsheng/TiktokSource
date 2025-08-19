package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C383960Eul;
import X.C847730X7g;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSearchViewPointFooterViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class HotSearchViewPointListAdapter extends EzListAdapter<Long, HotViewPointItem> {

    /* renamed from: m, reason: collision with root package name */
    public final HotSearchViewPointFragment f10423m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchViewPointListAdapter(HotSearchViewPointFragment fragment) {
        super(new EzListConfig(new C847730X7g(1), null, HotSearchViewPointFooterViewHolder.class, null, null, null, null, 122), null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f10423m = fragment;
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointListAdapter.onAttachedToRecyclerView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HotSearchViewPointListAdapter.this.LLLLJI().observeLoadError(new C02621(HotSearchViewPointListAdapter.this, null));
                HotSearchViewPointListAdapter.this.LLLLJI().observeLoadSuccess(new AnonymousClass2(HotSearchViewPointListAdapter.this, null));
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointListAdapter$onAttachedToRecyclerView$1$1", f = "HotSearchViewPointListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointListAdapter$onAttachedToRecyclerView$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C02621 extends SuspendLambda implements Function2<C383960Eul<HotViewPointItem>, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ HotSearchViewPointListAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02621(HotSearchViewPointListAdapter hotSearchViewPointListAdapter, Continuation<? super C02621> continuation) {
                    super(2, continuation);
                    this.this$0 = hotSearchViewPointListAdapter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02621(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(C383960Eul<HotViewPointItem> c383960Eul, Continuation<? super Unit> continuation) {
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

            @DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointListAdapter$onAttachedToRecyclerView$1$2", f = "HotSearchViewPointListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointListAdapter$onAttachedToRecyclerView$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<EzPagingEvent.Success<HotViewPointItem>, Continuation<? super Unit>, Object> {
                public /* synthetic */ Object L$0;
                public int label;
                public final /* synthetic */ HotSearchViewPointListAdapter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(HotSearchViewPointListAdapter hotSearchViewPointListAdapter, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = hotSearchViewPointListAdapter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(EzPagingEvent.Success<HotViewPointItem> success, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (((EzPagingEvent.Success) this.L$0).getData().isEmpty()) {
                            this.this$0.LLLLLL(false, true);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        });
    }
}
