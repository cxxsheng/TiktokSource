package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center;

import X.C09FR;
import X.C09FV;
import X.C1693080u3D;
import X.C1697760uAl;
import X.C2383509Fm;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CenterPaymentMaskModule extends BaseLVRecommendModule {
    public C2383509Fm a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CenterPaymentMaskModule";
    }

    public CenterPaymentMaskModule() {
        super(R.id._4go_res_0x7f0ac5b7, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new CenterPaymentMaskPresenter());
        qGroupPresenter2.add(new C09FR());
        qGroupPresenter2.add(new C09FV() { // from class: X.09FJ
            @Override // X.C09FV
            public final void Y(C2383509Fm model) {
                Intrinsics.checkNotNullParameter(model, "model");
                if (!LVTheaterLargeFontAdaptationExp.LIZ()) {
                    return;
                }
                View viewT = T(R.id.ndb);
                AppCompatTextView appCompatTextView = (AppCompatTextView) T(R.id._2zr_res_0x7f0abc1a);
                if (viewT != null) {
                    ViewGroup.LayoutParams layoutParams = viewT.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = DuxUnitExtensionKt.LJ(28);
                        layoutParams.height = DuxUnitExtensionKt.LJ(28);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewT, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                if (appCompatTextView != null) {
                    appCompatTextView.setTextSize(2, 17.0f);
                }
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.BaseLVRecommendModule
    public final int LJIIZILJ(C2383509Fm model) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        Aweme aweme2 = null;
        if (c1697760uAl.LJI(model.b)) {
            C2383509Fm c2383509Fm = this.a;
            if (c2383509Fm != null) {
                aweme2 = c2383509Fm.b;
            }
            if (!c1697760uAl.LJIIIZ(aweme2)) {
                return 0;
            }
        }
        C2383509Fm c2383509Fm2 = this.a;
        if (c2383509Fm2 != null && (aweme = c2383509Fm2.b) != null && C1693080u3D.LJIIJ(aweme)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2391, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
