package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2344521GjH;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListListingPresenter$observeData$1 extends FunctionReferenceImpl implements Function1<C2344521GjH, Unit> {
    public LivePromotionListListingPresenter$observeData$1(Object obj) {
        super(1, obj, LivePromotionListListingPresenter.class, "changeSelectedCategoryEvent", "changeSelectedCategoryEvent(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$ChangeSelectedCategoryEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344521GjH c2344521GjH) {
        invoke2(c2344521GjH);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344521GjH p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListListingPresenter livePromotionListListingPresenter = (LivePromotionListListingPresenter) this.receiver;
        LivePromotionListPageAdapter livePromotionListPageAdapter = livePromotionListListingPresenter.h;
        LivePromotionListPageAdapter livePromotionListPageAdapter2 = null;
        if (livePromotionListPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            livePromotionListPageAdapter = null;
        }
        livePromotionListPageAdapter.LLLLLIL(null);
        LivePromotionListPageAdapter livePromotionListPageAdapter3 = livePromotionListListingPresenter.h;
        if (livePromotionListPageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            livePromotionListPageAdapter3 = null;
        }
        if (livePromotionListPageAdapter3.c) {
            livePromotionListPageAdapter3.c = false;
            livePromotionListPageAdapter3.onShowFooterChanged(false);
        }
        LivePromotionListPageAdapter livePromotionListPageAdapter4 = livePromotionListListingPresenter.h;
        if (livePromotionListPageAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            livePromotionListPageAdapter4 = null;
        }
        if (livePromotionListPageAdapter4.LLLLLLLZIL(p0.LIZ.isAllTab())) {
            if (true != livePromotionListPageAdapter4.d) {
                livePromotionListPageAdapter4.d = true;
                livePromotionListPageAdapter4.LLLLLLZ(true);
            }
        } else if (livePromotionListPageAdapter4.d) {
            livePromotionListPageAdapter4.d = false;
            livePromotionListPageAdapter4.LLLLLLZ(false);
        }
        LivePromotionListPageAdapter livePromotionListPageAdapter5 = livePromotionListListingPresenter.h;
        if (livePromotionListPageAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            livePromotionListPageAdapter2 = livePromotionListPageAdapter5;
        }
        livePromotionListListingPresenter.LLJZIJLIL(livePromotionListPageAdapter2.d ? 1 : 0, 0);
    }
}
