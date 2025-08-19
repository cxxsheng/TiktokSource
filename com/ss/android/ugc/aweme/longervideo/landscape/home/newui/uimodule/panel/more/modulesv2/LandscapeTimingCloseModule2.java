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
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeTimingCloseExp;
import com.ss.android.ugc.aweme.longervideo.landscape.view.MorePanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeTimingCloseModule2 extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeTimingCloseModule2";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeTimingClosePresenter(fragment);
    }

    public LandscapeTimingCloseModule2(int i) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (((Boolean) LandscapeTimingCloseExp.LIZ.getValue()).booleanValue()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = MorePanelCommonItemView.n;
        MorePanelCommonItemView morePanelCommonItemViewLIZ = C23671099e.LIZ(context);
        MorePanelCommonItemView.E1(morePanelCommonItemViewLIZ, R.drawable.__res_0x7f082abd);
        morePanelCommonItemViewLIZ.I1("定时关闭");
        morePanelCommonItemViewLIZ.setSortedPriority(140);
        return morePanelCommonItemViewLIZ;
    }
}
