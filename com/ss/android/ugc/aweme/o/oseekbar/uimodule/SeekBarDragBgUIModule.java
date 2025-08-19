package com.ss.android.ugc.aweme.o.oseekbar.uimodule;

import X.AbstractC1362670lSI;
import Y.AObserverS238S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class SeekBarDragBgUIModule extends QUIModule {
    public final OSeekbarConfig a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SeekBarDragBgUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final OSeekbarConfig oSeekbarConfig = this.a;
        return new AbstractC1362670lSI(oSeekbarConfig) { // from class: X.0lSK
            public final AObserverS238S0100000_4 i;

            @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
            public final void U() {
                NextLiveData<C2337008yz> nextLiveData;
                C2337208z1 c2337208z1T = T();
                if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
                    nextLiveData.observe(getQContext().lifecycleOwner(), this.i, this.h.e);
                }
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                NextLiveData<C2337008yz> nextLiveData;
                super.onUnBind();
                C2337208z1 c2337208z1T = T();
                if (c2337208z1T != null && (nextLiveData = c2337208z1T.a) != null) {
                    nextLiveData.removeObserver(this.i);
                }
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
            public final void V(OISeekbarModel oISeekbarModel) {
                getView().setVisibility(8);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(oSeekbarConfig);
                Intrinsics.checkNotNullParameter(oSeekbarConfig, "config");
                this.i = new AObserverS238S0100000_4(this, 94);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarDragBgUIModule(OSeekbarConfig config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (this.a.n) {
            return 0;
        }
        return 8;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0m69] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0m69] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.srf)) == null) {
            view = new View(context);
        }
        OSeekbarConfig oSeekbarConfig = this.a;
        if (oSeekbarConfig.n) {
            if (oSeekbarConfig.s == null) {
                oSeekbarConfig.s = new Object() { // from class: X.0m69
                };
            }
            if (oSeekbarConfig.s != null) {
                Integer num = -1;
                if (num.intValue() > 0) {
                    view.setBackgroundResource(num.intValue());
                }
            }
        }
        OSeekbarConfig oSeekbarConfig2 = this.a;
        if (oSeekbarConfig2.n && oSeekbarConfig2.s == null) {
            oSeekbarConfig2.s = new Object() { // from class: X.0m69
            };
        }
        return view;
    }
}
