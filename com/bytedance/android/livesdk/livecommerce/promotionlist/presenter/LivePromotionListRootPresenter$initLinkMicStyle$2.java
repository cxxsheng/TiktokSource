package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final /* synthetic */ class LivePromotionListRootPresenter$initLinkMicStyle$2 extends FunctionReferenceImpl implements Function1<Integer, View> {
    public LivePromotionListRootPresenter$initLinkMicStyle$2(Object obj) {
        super(1, obj, LivePromotionListRootPresenter.class, "getPageView", "getPageView(I)Landroid/view/View;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ View invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final View invoke(int i) {
        LivePromotionListRootPresenter livePromotionListRootPresenter = (LivePromotionListRootPresenter) this.receiver;
        if (i == 0) {
            View view = livePromotionListRootPresenter.g;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
            return view;
        }
        return livePromotionListRootPresenter.LLJLLL();
    }
}
