package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C613030NuM;
import android.view.View;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowTagListElementPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowTagListElementModule extends ECShopInnerElementModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInnerFlowTagListElementModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowTagListElementPresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerFlowTagListElementModule(View root) {
        super(root, C613030NuM.LIZ);
        Intrinsics.checkNotNullParameter(root, "root");
    }
}
