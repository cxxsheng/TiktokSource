package com.bytedance.android.window.shop.innerflow.holder.element.module;

import X.C611380Nrh;
import X.C613010NuK;
import android.view.View;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowBarrageElementPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInnerFlowBarrageElementModule extends ECShopInnerElementModule {
    public final C611380Nrh c;
    public final boolean d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInnerFlowBarrageElementModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowBarrageElementPresenter(this.c, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopInnerFlowBarrageElementModule(View root, C611380Nrh barrageElementPlayerProxy) {
        super(root, C613010NuK.LIZ);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(barrageElementPlayerProxy, "barrageElementPlayerProxy");
        this.c = barrageElementPlayerProxy;
        this.d = false;
    }
}
