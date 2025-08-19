package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch;

import Y.ATListenerS216S0300000_33;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarUIModule;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PinchStableUIModule extends ResIdPreloadUIModule {
    public final String b;
    public final boolean c;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27f2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PinchStableUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PinchBtmBarUIModule(this.b));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QIPresenter pinchBasicPresenter;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        if (PhotosService.LIZIZ.LJJJI()) {
            pinchBasicPresenter = new PinchBasicPresenter() { // from class: X.0dyx
                public View E;

                @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter
                public final void LJJJLL(C1072310dty cardData) {
                    View viewAl1;
                    Intrinsics.checkNotNullParameter(cardData, "cardData");
                    super.LJJJLL(cardData);
                    if (PhotosService.LIZIZ.LJJIIZI()) {
                        viewAl1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIJIIJI().rootView(), R.id.n8k);
                    } else {
                        viewAl1 = LJJJJJL().al1();
                        if (viewAl1 == null) {
                            return;
                        }
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewAl1, R.id.tbg);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS216S0300000_33(new C2355051H0q(getContext(), new InterfaceC2355071H0s() { // from class: X.0dyy
                            @Override // X.InterfaceC2355071H0s
                            public final boolean LIZ(C2355051H0q c2355051H0q) {
                                return false;
                            }

                            @Override // X.InterfaceC2355071H0s
                            public final void LJFF(C2355051H0q c2355051H0q) {
                            }

                            @Override // X.InterfaceC2355071H0s
                            public final void LJI(C2355051H0q c2355051H0q) {
                                LJJJIL("pinch", false);
                            }
                        }), this, new ArrayList(), 0));
                    }
                }
            };
        } else if (this.c) {
            pinchBasicPresenter = new PinchFixedPresenter();
        } else {
            pinchBasicPresenter = new PinchBasicPresenter();
        }
        qGroupPresenter.add(pinchBasicPresenter);
        qGroupPresenter.add(new PinchDurationMobPresenter());
        if (this.c && !PhotosScaleService.INSTANCE.LJIILJJIL().LJI()) {
            qGroupPresenter.add(new PinchGuidePresenter());
        }
        return qGroupPresenter;
    }

    public PinchStableUIModule(String str) {
        super(0, 3);
        this.b = str;
        this.c = PhotosScaleService.INSTANCE.LJIILIIL(6, str);
    }
}
