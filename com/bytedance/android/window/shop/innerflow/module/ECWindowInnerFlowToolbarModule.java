package com.bytedance.android.window.shop.innerflow.module;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.bytedance.android.window.shop.innerflow.presenter.ECWindowInnerFlowToolbarPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowToolbarModule extends ECWindowBaseModule {
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowInnerFlowToolbarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowInnerFlowToolbarPresenter();
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowToolbarModule(View moduleView) {
        super((Object) null);
        Intrinsics.checkNotNullParameter(moduleView, "moduleView");
        this.b = moduleView;
    }
}
