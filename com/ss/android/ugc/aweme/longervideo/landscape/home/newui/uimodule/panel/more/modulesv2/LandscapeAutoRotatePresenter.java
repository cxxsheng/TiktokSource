package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C20150213m5;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.jvm.internal.ALambdaS85S0400000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeAutoRotatePresenter extends QPresenter {
    public boolean a;

    public LandscapeAutoRotatePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        C20150213m5 c20150213m5LJFF = LongerVideoProxyService.landscapeService().LJFF();
        this.a = c20150213m5LJFF.LIZ();
        MorePanelCommonItemView morePanelCommonItemView = (MorePanelCommonItemView) getQuery().viewNullable();
        if (morePanelCommonItemView != null) {
            final ALambdaS85S0400000_4 aLambdaS85S0400000_4 = new ALambdaS85S0400000_4(this, c20150213m5LJFF, qModel, landscapeActivityVM, 3);
            morePanelCommonItemView.H1(this.a, new CompoundButton.OnCheckedChangeListener() { // from class: X.099d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    aLambdaS85S0400000_4.invoke(Boolean.valueOf(z));
                }
            });
        }
    }
}
