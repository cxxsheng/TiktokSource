package com.bytedance.android.shopping.store.home.module.kol;

import X.AbstractC596540NLd;
import Y.AObjectS141S0100000_1;
import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopInfoAreaModuleRed extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopInfoAreaModuleRed";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new ECShopMiddleInfoModule(this.a));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = this.a;
        qGroupPresenter.add(new AbstractC596540NLd(fragment) { // from class: X.0NNR
            @Override // X.AbstractC596540NLd
            public final Map<String, Object> M0() {
                String str;
                if (!d0().al1() && !d0().cl1()) {
                    str = "dark";
                } else {
                    str = "light";
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("color_mode", str));
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g4r);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
                this.s = viewGroup;
                d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, BuildConfig.VERSION_CODE), false);
            }
        });
        final Fragment fragment2 = this.a;
        qGroupPresenter.add(new ECShopBasePresenter(fragment2) { // from class: X.0E4Y
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                d0().C1.LIZIZ(i0(), new AObjectS141S0100000_1((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g4r), 7), false);
            }
        });
        return qGroupPresenter;
    }

    public ECShopInfoAreaModuleRed(Fragment fragment) {
        super(R.id.g34, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e5e, null);
    }
}
