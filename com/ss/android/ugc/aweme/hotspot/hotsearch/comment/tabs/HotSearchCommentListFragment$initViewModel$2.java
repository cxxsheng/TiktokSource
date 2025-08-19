package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C383960Eul;
import X.C859310Xgc;
import X.C859720XhH;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment$initViewModel$2", f = "HotSearchCommentListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HotSearchCommentListFragment$initViewModel$2 extends SuspendLambda implements Function2<C383960Eul<HotFlowCardItem>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ HotSearchCommentListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchCommentListFragment$initViewModel$2(HotSearchCommentListFragment hotSearchCommentListFragment, Continuation<? super HotSearchCommentListFragment$initViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = hotSearchCommentListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSearchCommentListFragment$initViewModel$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C383960Eul<HotFlowCardItem> c383960Eul, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c383960Eul, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DmtStatusView dmtStatusView = this.this$0.h;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            HotSearchCommentListFragment hotSearchCommentListFragment = this.this$0;
            C859310Xgc c859310Xgc = hotSearchCommentListFragment.c;
            if (c859310Xgc != null) {
                c859310Xgc.n = true;
            }
            FragmentActivity activity = hotSearchCommentListFragment.getActivity();
            if (activity != null) {
                numBoxInt = Boxing.boxInt(activity.hashCode());
            } else {
                numBoxInt = null;
            }
            EventBusWrapper.post(new C859720XhH(true, false, numBoxInt));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
