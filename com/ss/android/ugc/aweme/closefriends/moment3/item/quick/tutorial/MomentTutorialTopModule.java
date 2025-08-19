package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial;

import X.C1382180lxl;
import X.C1382200lxn;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentTutorialTopModule extends QUIModule {
    public final QGroupPresenter2 a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentTutorialTopModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return new ArrayList();
    }

    public MomentTutorialTopModule() {
        super(R.id.ris);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1382200lxn());
        qGroupPresenter2.add(new C1382180lxl() { // from class: X.0lxm
        });
        qGroupPresenter2.add(new MomentPageTopLayoutPresenter() { // from class: X.0mT4
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                super.initView(rootView);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mm8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter
            public final void Z(ConstraintSet cs) {
                Intrinsics.checkNotNullParameter(cs, "cs");
                cs.clear(R.id.b_1_res_0x7f0a1314, 6);
                cs.clear(R.id.b_1_res_0x7f0a1314, 3);
                cs.connect(R.id.b_1_res_0x7f0a1314, 7, 0, 7);
                cs.connect(R.id.b_1_res_0x7f0a1314, 4, 0, 4);
                cs.setMargin(R.id.b_1_res_0x7f0a1314, 4, 40);
                cs.setMargin(R.id.b_1_res_0x7f0a1314, 3, 0);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter
            public final void c0(int i) {
                QArchLiveData<Boolean> qArchLiveData;
                InterfaceC1402700mUr interfaceC1402700mUr;
                InterfaceC1403140mVZ interfaceC1403140mVZLIZJ;
                boolean zAreEqual;
                QArchLiveData<Boolean> qArchLiveData2;
                C1401650mTA c1401650mTA = this.a.LIZIZ;
                if (c1401650mTA != null && (qArchLiveData = c1401650mTA.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE) && (interfaceC1402700mUr = this.a.LIZLLL) != null && (interfaceC1403140mVZLIZJ = interfaceC1402700mUr.LIZJ()) != null) {
                    C1401650mTA c1401650mTA2 = this.a.LIZIZ;
                    if (c1401650mTA2 != null && (qArchLiveData2 = c1401650mTA2.c) != null) {
                        zAreEqual = Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.FALSE);
                    } else {
                        zAreEqual = false;
                    }
                    interfaceC1403140mVZLIZJ.o11(0.0f, 0, zAreEqual);
                }
            }
        });
        this.a = qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0fff, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
