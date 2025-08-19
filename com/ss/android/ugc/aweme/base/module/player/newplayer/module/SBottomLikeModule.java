package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.C863580XnV;
import X.C865750Xr0;
import X.C865830Xr8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SBottomLikeModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SBottomLikeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xna
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                String strLIZ;
                C863580XnV c863580XnV;
                C865750Xr0 c865750Xr0;
                C863640Xnb c863640Xnb;
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.b == null) {
                    return;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._11e_res_0x7f0ab611);
                C865830Xr8 c865830Xr8 = model.b;
                if (c865830Xr8 != null && (c863580XnV = c865830Xr8.LIZ) != null && (c865750Xr0 = c863580XnV.LIZLLL) != null && (c863640Xnb = c865750Xr0.LIZIZ) != null) {
                    strLIZ = c863640Xnb.LIZ();
                } else {
                    strLIZ = null;
                }
                textView.setText(strLIZ);
            }
        };
    }

    public SBottomLikeModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C865830Xr8 c865830Xr8;
        C863580XnV c863580XnV;
        C865750Xr0 c865750Xr0;
        if (qModel == null || (c865830Xr8 = ((SearchCardParams) qModel).b) == null || (c863580XnV = c865830Xr8.LIZ) == null || (c865750Xr0 = c863580XnV.LIZLLL) == null || c865750Xr0.LIZIZ == null) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31af);
    }
}
