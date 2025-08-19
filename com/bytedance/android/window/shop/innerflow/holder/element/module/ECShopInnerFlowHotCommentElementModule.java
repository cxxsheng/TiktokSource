package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C611380Nrh;
import X.C613020NuL;
import android.view.View;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowHotCommentElementPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowHotCommentElementModule extends ECShopInnerElementModule {
    public final C611380Nrh c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInnerFlowHotCommentElementModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowHotCommentElementPresenter(this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerFlowHotCommentElementModule(View root, C611380Nrh hotElementPlayerProxy) {
        super(root, C613020NuL.LIZ);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(hotElementPlayerProxy, "hotElementPlayerProxy");
        this.c = hotElementPlayerProxy;
    }
}
