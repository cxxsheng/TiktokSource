package com.ss.android.ugc.aweme.feed.model;

import X.C892803Ud;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;

/* loaded from: classes28.dex */
public final class CommonBottomBarContext {
    public final C892803Ud bottomBarProviderStore = new C892803Ud();
    public BottomBarInfo currentBarInfo;
    public IBottomBarProvider currentBarProvider;

    public final C892803Ud LIZ() {
        return this.bottomBarProviderStore;
    }

    public final BottomBarInfo LIZIZ() {
        return this.currentBarInfo;
    }

    public final IBottomBarProvider LIZJ() {
        return this.currentBarProvider;
    }

    public final void LIZLLL(BottomBarInfo bottomBarInfo) {
        this.currentBarInfo = bottomBarInfo;
    }

    public final void LJ(IBottomBarProvider iBottomBarProvider) {
        this.currentBarProvider = iBottomBarProvider;
    }
}
