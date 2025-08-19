package com.ss.android.ugc.aweme.feed.cache.recall;

import X.C1020630cYc;
import X.C140Z;
import X.C978530bSi;
import X.InterfaceC1022760cc3;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import kotlin.jvm.internal.ALambdaS142S0400000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SideReviseStrategy implements InterfaceC1022760cc3 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC1022760cc3
    public final void LIZ(C1020630cYc model, Aweme cacheAweme) {
        BaseListFragmentPanel baseListFragmentPanel;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(cacheAweme, "cacheAweme");
        Fragment fragment = model.b;
        if (!(fragment instanceof C140Z)) {
            return;
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLl = ((C140Z) fragment).Ll();
        if ((iBaseListFragmentPanelLl instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelLl) != null) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ALambdaS142S0400000_23 aLambdaS142S0400000_23 = new ALambdaS142S0400000_23(this, model, baseListFragmentPanel, cacheAweme, 6);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aLambdaS142S0400000_23);
        }
    }

    public SideReviseStrategy(boolean z, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
    }
}
