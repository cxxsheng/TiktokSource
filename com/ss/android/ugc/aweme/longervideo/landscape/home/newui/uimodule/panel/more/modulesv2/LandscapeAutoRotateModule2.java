package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C23671099e;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeAutoRotateModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeAutoRotateModule2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeAutoRotatePresenter(fragment);
    }

    public LandscapeAutoRotateModule2(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (LongerVideoProxyService.landscapeService().LJFF().LJIIJ()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = MorePanelCommonItemView.n;
        MorePanelCommonItemView morePanelCommonItemViewLIZ = C23671099e.LIZ(context);
        MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f0814b5);
        morePanelCommonItemViewLIZ.I1("自动旋转");
        morePanelCommonItemViewLIZ.setSortedPriority(100);
        return morePanelCommonItemViewLIZ;
    }
}
