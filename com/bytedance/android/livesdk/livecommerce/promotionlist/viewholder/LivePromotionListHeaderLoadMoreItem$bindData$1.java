package com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder;

import X.C2344611GjQ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public /* synthetic */ class LivePromotionListHeaderLoadMoreItem$bindData$1 extends FunctionReferenceImpl implements Function1<C2344611GjQ, Unit> {
    public LivePromotionListHeaderLoadMoreItem$bindData$1(Object obj) {
        super(1, obj, LivePromotionListHeaderLoadMoreItem.class, "updateStatus", "updateStatus(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$LoadBeforeStatusChangeEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344611GjQ c2344611GjQ) {
        invoke2(c2344611GjQ);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344611GjQ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LivePromotionListHeaderLoadMoreItem) this.receiver).LIZIZ(p0);
    }
}
