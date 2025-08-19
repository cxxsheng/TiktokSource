package com.bytedance.android.window.shop.home.header.module;

import X.C0NP8;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHeaderModule extends ECWindowBaseModule {
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WindowHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        View view = this.b;
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C0NP8(fragment, view);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHeaderModule(View root) {
        super(-1);
        Intrinsics.checkNotNullParameter(root, "root");
        this.b = root;
    }
}
