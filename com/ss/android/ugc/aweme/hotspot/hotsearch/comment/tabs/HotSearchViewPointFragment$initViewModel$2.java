package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs;

import X.C383960Eul;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchViewPointFragment$initViewModel$2", f = "HotSearchViewPointFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HotSearchViewPointFragment$initViewModel$2 extends SuspendLambda implements Function2<C383960Eul<HotViewPointItem>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ HotSearchViewPointFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchViewPointFragment$initViewModel$2(HotSearchViewPointFragment hotSearchViewPointFragment, Continuation<? super HotSearchViewPointFragment$initViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = hotSearchViewPointFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSearchViewPointFragment$initViewModel$2(this.this$0, continuation);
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
            DmtStatusView dmtStatusView = this.this$0.g;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
