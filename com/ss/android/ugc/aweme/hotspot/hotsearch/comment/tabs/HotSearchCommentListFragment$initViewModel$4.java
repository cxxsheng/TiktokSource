package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C859720XhH;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment$initViewModel$4", f = "HotSearchCommentListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HotSearchCommentListFragment$initViewModel$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ HotSearchCommentListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchCommentListFragment$initViewModel$4(HotSearchCommentListFragment hotSearchCommentListFragment, Continuation<? super HotSearchCommentListFragment$initViewModel$4> continuation) {
        super(2, continuation);
        this.this$0 = hotSearchCommentListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HotSearchCommentListFragment$initViewModel$4 hotSearchCommentListFragment$initViewModel$4 = new HotSearchCommentListFragment$initViewModel$4(this.this$0, continuation);
        hotSearchCommentListFragment$initViewModel$4.Z$0 = ((Boolean) obj).booleanValue();
        return hotSearchCommentListFragment$initViewModel$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DmtStatusView dmtStatusView;
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0 && (dmtStatusView = this.this$0.h) != null && dmtStatusView.getVisibility() == 0) {
                DmtStatusView dmtStatusView2 = this.this$0.h;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showLoading();
                }
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    numBoxInt = Boxing.boxInt(activity.hashCode());
                } else {
                    numBoxInt = null;
                }
                EventBusWrapper.post(new C859720XhH(true, true, numBoxInt));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
