package com.bytedance.android.window.shop.home.module;

import X.C357840Dtj;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.home.presenter.ECWindowFloatCartEntryPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowFloatCartEntryModule extends ECWindowBaseModule {
    public final Function0<Integer> b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowFloatCartEntryModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECWindowFloatCartEntryPresenter(this.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowFloatCartEntryModule(Function0 getViewHeight) {
        super(R.id.g3s);
        Intrinsics.checkNotNullParameter(getViewHeight, "getViewHeight");
        this.b = getViewHeight;
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        View view = new View(getUiManager().getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(C357840Dtj.LIZIZ(40), C357840Dtj.LIZIZ(40)));
        view.setBackgroundResource(R.drawable.__res_0x7f081afe);
        view.setVisibility(4);
        view.setTag("anchor_window_bottom_shop_cart");
        return view;
    }
}
