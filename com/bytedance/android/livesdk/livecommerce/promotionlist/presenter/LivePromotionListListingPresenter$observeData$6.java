package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2344481GjD;
import com.bytedance.android.livesdk.livecommerce.promotionlist.utils.instant.InstantAddOnFloorManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListListingPresenter$observeData$6 extends FunctionReferenceImpl implements Function1<C2344481GjD, Unit> {
    public LivePromotionListListingPresenter$observeData$6(Object obj) {
        super(1, obj, LivePromotionListListingPresenter.class, "showCardBottomAddOnFloor", "showCardBottomAddOnFloor(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$ShowCardAddOnFloorEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344481GjD c2344481GjD) throws JSONException {
        invoke2(c2344481GjD);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344481GjD p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListListingPresenter livePromotionListListingPresenter = (LivePromotionListListingPresenter) this.receiver;
        if (livePromotionListListingPresenter.h != null && livePromotionListListingPresenter.g != null && livePromotionListListingPresenter.f != null) {
            ((InstantAddOnFloorManager) livePromotionListListingPresenter.n.getValue()).LIZIZ(p0);
        }
    }
}
