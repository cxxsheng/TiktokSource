package com.ss.android.ugc.aweme.feed.cache.recall;

import X.C1020630cYc;
import X.C140Z;
import X.C978530bSi;
import X.InterfaceC1017880cUB;
import X.InterfaceC1022760cc3;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import kotlin.jvm.internal.ALambdaS142S0400000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LoadingReviseStrategy implements InterfaceC1022760cc3 {
    public final InterfaceC1022760cc3 LIZ;
    public final boolean LIZIZ;

    public LoadingReviseStrategy(InterfaceC1022760cc3 next, boolean z) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.LIZ = next;
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC1022760cc3
    public final void LIZ(C1020630cYc model, Aweme cacheAweme) {
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        BaseListFragmentPanel baseListFragmentPanel;
        C140Z c140z;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(cacheAweme, "cacheAweme");
        Fragment fragment = model.b;
        InterfaceC1017880cUB swipeRefresh = null;
        if ((fragment instanceof C140Z) && (c140z = (C140Z) fragment) != null) {
            iBaseListFragmentPanelLl = c140z.Ll();
        } else {
            iBaseListFragmentPanelLl = null;
        }
        if ((iBaseListFragmentPanelLl instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelLl) != null) {
            swipeRefresh = baseListFragmentPanel.getSwipeRefresh();
        }
        if (this.LIZIZ) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ALambdaS142S0400000_23 aLambdaS142S0400000_23 = new ALambdaS142S0400000_23(model, swipeRefresh, this, cacheAweme, 5);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aLambdaS142S0400000_23);
            return;
        }
        if (swipeRefresh != null && swipeRefresh.isRefreshing()) {
            swipeRefresh.setRefreshing(false);
        }
        this.LIZ.LIZ(model, cacheAweme);
    }
}
