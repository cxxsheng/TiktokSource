package com.bytedance.android.window.shop.innerflow.module;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.bytedance.android.window.shop.innerflow.holder.element.module.ECWindowFloatLynxModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowRootModule extends ECWindowBaseModule {
    public final View b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowInnerFlowRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0Nma
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.g4_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        arrayList.add(new ECWindowInnerFlowToolbarModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.g40);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        arrayList.add(new ECWindowInnerFlowListModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
        arrayList.add(new ECWindowFloatLynxModule());
        return arrayList;
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowRootModule(View root) {
        super((Object) null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.b = root;
        this.a = root;
    }
}
