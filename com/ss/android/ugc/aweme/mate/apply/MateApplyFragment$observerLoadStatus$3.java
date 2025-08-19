package com.ss.android.ugc.aweme.mate.apply;

import X.C0FFR;
import X.C0FFS;
import X.C19334810dr;
import X.InterfaceC391130FFc;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyFragment$observerLoadStatus$3", f = "MateApplyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateApplyFragment$observerLoadStatus$3 extends SuspendLambda implements Function2<EzPagingEvent.Success<InterfaceC391130FFc>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MateApplyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyFragment$observerLoadStatus$3(MateApplyFragment mateApplyFragment, Continuation<? super MateApplyFragment$observerLoadStatus$3> continuation) {
        super(2, continuation);
        this.this$0 = mateApplyFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MateApplyFragment$observerLoadStatus$3 mateApplyFragment$observerLoadStatus$3 = new MateApplyFragment$observerLoadStatus$3(this.this$0, continuation);
        mateApplyFragment$observerLoadStatus$3.L$0 = obj;
        return mateApplyFragment$observerLoadStatus$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EzPagingEvent.Success<InterfaceC391130FFc> success, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(success, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecyclerView.LayoutManager layoutManager;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EzPagingEvent.Success success = (EzPagingEvent.Success) this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeLoadSuccess, isRefresh: ");
            sb.append(this.this$0.xV().isRefresh());
            sb.append(", data size: ");
            sb.append(success.getData().size());
            RelationLog.i("Social_Friends_MateApplyFragment", StringBuilderCache.release(sb));
            if (this.this$0.xV().isRefresh()) {
                RecyclerView recyclerView = this.this$0.d;
                LinearLayoutManager linearLayoutManager = null;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if (layoutManager instanceof LinearLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) layoutManager;
                }
                int i = 0;
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                }
                FamiliarTabService.INSTANCE.getNewFriendDotHelper().LIZ();
                C0FFS c0ffsZV = this.this$0.zV();
                int size = success.getData().size();
                boolean zHasNext = this.this$0.xV().hasNext();
                List data = success.getData();
                if (!(data instanceof Collection) || !data.isEmpty()) {
                    Iterator it = data.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC391130FFc) it.next()).LIZJ() && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                c0ffsZV.LJFF(new C19334810dr(true, size, zHasNext, i));
                MateApplyFragment mateApplyFragment = this.this$0;
                C0FFR c0ffr = mateApplyFragment.e;
                if (c0ffr != null) {
                    MateApplyViewModel mateApplyViewModelXV = mateApplyFragment.xV();
                    mateApplyViewModelXV.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mobFirstFrameEvent, pageParams: ");
                    sb2.append(c0ffr);
                    sb2.append(", enterTime: ");
                    sb2.append(mateApplyViewModelXV.e);
                    RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb2));
                    if (mateApplyViewModelXV.e > 0) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - mateApplyViewModelXV.e);
                        eventMapBuilderNewBuilder.appendParam("enter_from", c0ffr.LIZ);
                        eventMapBuilderNewBuilder.appendParam("enter_method", c0ffr.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("enter_with_notice", c0ffr.LIZJ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("first_frame_mate_apply_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel", "com.ss.android.ugc.aweme.mate.apply.MateApplyViewModel", "mobFirstFrameEvent", "(Lcom/ss/android/ugc/aweme/mate/managepage/PageParams;)V", "0");
                    }
                }
            } else if (!this.this$0.xV().hasNext()) {
                this.this$0.zV().LJIIJJI();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
