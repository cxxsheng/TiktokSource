package com.ss.android.ugc.aweme.playlet.tab.landing;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPlayletTabLandingComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPlayletTabLandingComponentFactory LIZ;

    public static MPFPlayletTabLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPlayletTabLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPlayletTabLandingComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1300;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPlayletTabLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJIJI();
        return true;
    }
}
