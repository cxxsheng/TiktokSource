package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C611380Nrh;
import X.C613050NuO;
import android.view.View;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowVideoElementPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowVideoElementModule extends ECShopInnerElementModule {
    public final C611380Nrh c;
    public final C611380Nrh d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInnerFlowVideoElementModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowVideoElementPresenter(this.c, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerFlowVideoElementModule(View root, C611380Nrh videoPlayerProxy, C611380Nrh c611380Nrh) {
        super(root, C613050NuO.LIZ);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(videoPlayerProxy, "videoPlayerProxy");
        this.c = videoPlayerProxy;
        this.d = c611380Nrh;
    }
}
