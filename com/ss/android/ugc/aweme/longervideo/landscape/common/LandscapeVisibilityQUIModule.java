package com.ss.android.ugc.aweme.longervideo.landscape.common;

import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeSelectResolutionModule;

/* loaded from: classes45.dex */
public abstract class LandscapeVisibilityQUIModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public boolean handleVisibility(int i) {
        return !(this instanceof LandscapeSelectResolutionModule);
    }

    public LandscapeVisibilityQUIModule(int i, int i2) {
        super((i2 & 1) != 0 ? -1 : i, null);
    }
}
