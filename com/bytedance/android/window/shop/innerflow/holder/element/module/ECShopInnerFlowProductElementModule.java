package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C609270NoI;
import android.view.View;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowProductElementPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowProductElementModule extends ECShopInnerElementModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInnerFlowProductElementModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowProductElementPresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerFlowProductElementModule(View root) {
        super(root, C609270NoI.LIZ);
        Intrinsics.checkNotNullParameter(root, "root");
    }
}
