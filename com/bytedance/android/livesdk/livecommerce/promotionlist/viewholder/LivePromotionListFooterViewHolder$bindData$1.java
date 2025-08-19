package com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder;

import X.C2344551GjK;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public /* synthetic */ class LivePromotionListFooterViewHolder$bindData$1 extends FunctionReferenceImpl implements Function1<C2344551GjK, Unit> {
    public LivePromotionListFooterViewHolder$bindData$1(Object obj) {
        super(1, obj, LivePromotionListFooterViewHolder.class, "updateStatus", "updateStatus(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$LoadAfterStatusChangeEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344551GjK c2344551GjK) {
        invoke2(c2344551GjK);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344551GjK p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LivePromotionListFooterViewHolder) this.receiver).i2(p0);
    }
}
