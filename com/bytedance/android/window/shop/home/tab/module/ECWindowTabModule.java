package com.bytedance.android.window.shop.home.tab.module;

import X.InterfaceC607640Nlf;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowTabPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowTabModule extends ECWindowBaseModule {
    public final View b;
    public final QLiveData<InterfaceC607640Nlf> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowTabModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        View view = this.b;
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new ECWindowTabPresenter(view, fragment, this.c);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowTabModule(View root, QLiveData qLiveData) {
        super(-1);
        Intrinsics.checkNotNullParameter(root, "root");
        this.b = root;
        this.c = qLiveData;
    }
}
