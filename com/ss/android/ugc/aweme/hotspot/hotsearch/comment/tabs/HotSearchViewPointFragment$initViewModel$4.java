package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment$initViewModel$4", f = "HotSearchViewPointFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HotSearchViewPointFragment$initViewModel$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ HotSearchViewPointFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchViewPointFragment$initViewModel$4(HotSearchViewPointFragment hotSearchViewPointFragment, Continuation<? super HotSearchViewPointFragment$initViewModel$4> continuation) {
        super(2, continuation);
        this.this$0 = hotSearchViewPointFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HotSearchViewPointFragment$initViewModel$4 hotSearchViewPointFragment$initViewModel$4 = new HotSearchViewPointFragment$initViewModel$4(this.this$0, continuation);
        hotSearchViewPointFragment$initViewModel$4.Z$0 = ((Boolean) obj).booleanValue();
        return hotSearchViewPointFragment$initViewModel$4;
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
        DmtStatusView dmtStatusView2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0 && (dmtStatusView = this.this$0.g) != null && dmtStatusView.getVisibility() == 0 && (dmtStatusView2 = this.this$0.g) != null) {
                dmtStatusView2.showLoading();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
