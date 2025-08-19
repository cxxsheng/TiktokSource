package com.bytedance.android.window.shop.home.module;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.window.shop.home.presenter.ECWindowHybridSubTabsPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowSubTabsPresenter;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowSubTabsModule extends ECWindowBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowSubTabsModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (WindowConstDef.LIZIZ(null, 3)) {
            return new ECWindowHybridSubTabsPresenter();
        }
        return new ECWindowSubTabsPresenter();
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowSubTabsModule(View rootView) {
        super((Object) null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }
}
