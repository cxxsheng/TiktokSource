package com.bytedance.android.window.shop.home.tab.module;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenterDeprecated;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowTabModuleDeprecated extends ECWindowBaseModule {
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowTabModuleDeprecated";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        View view = this.b;
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new ECWindowTabPresenterDeprecated(fragment, view);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowTabModuleDeprecated(View root) {
        super(-1);
        Intrinsics.checkNotNullParameter(root, "root");
        this.b = root;
    }
}
