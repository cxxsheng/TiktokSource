package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.C850710XIs;
import X.C863440XnH;
import X.C863580XnV;
import X.C865750Xr0;
import X.C865830Xr8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SBottomTitleModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SBottomTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C863440XnH() { // from class: X.0Xnc
            @Override // X.C863440XnH
            public final void c0(C865830Xr8 config) {
                C863660Xnd c863660Xnd;
                C865750Xr0 c865750Xr0;
                Intrinsics.checkNotNullParameter(config, "config");
                C863580XnV c863580XnV = config.LIZ;
                String strLIZ = null;
                if (c863580XnV != null && (c865750Xr0 = c863580XnV.LIZLLL) != null) {
                    c863660Xnd = c865750Xr0.LIZLLL;
                } else {
                    c863660Xnd = null;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.title);
                if (textView != null) {
                    if (c863660Xnd != null) {
                        strLIZ = c863660Xnd.LIZ();
                    }
                    textView.setText(strLIZ);
                }
            }
        };
    }

    public SBottomTitleModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C865830Xr8 c865830Xr8;
        C863580XnV c863580XnV;
        C865750Xr0 c865750Xr0;
        if (qModel == null || (c865830Xr8 = ((SearchCardParams) qModel).b) == null || (c863580XnV = c865830Xr8.LIZ) == null || (c865750Xr0 = c863580XnV.LIZLLL) == null || c865750Xr0.LIZLLL == null) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31b0);
        ViewGroup.LayoutParams layoutParams2 = viewLJIIZILJ.getLayoutParams();
        if (!(layoutParams2 instanceof RelativeLayout.LayoutParams) || (layoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
            layoutParams = new RelativeLayout.LayoutParams(viewLJIIZILJ.getLayoutParams());
        }
        layoutParams.setMarginStart((int) C850710XIs.LIZIZ(8));
        layoutParams.setMarginEnd((int) C850710XIs.LIZIZ(40));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams);
        return viewLJIIZILJ;
    }
}
