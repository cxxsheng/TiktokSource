package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C613040NuN;
import android.view.View;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowRecommendTextElementPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowRecommendTextElementModule extends ECShopInnerElementModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInnerFlowRecommendTextElementModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowRecommendTextElementPresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerFlowRecommendTextElementModule(View root) {
        super(root, C613040NuN.LIZ);
        Intrinsics.checkNotNullParameter(root, "root");
    }
}
