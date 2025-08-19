package com.ss.android.ugc.aweme.basic.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFNearbyLandingComponentFactory implements IBaseComponentFactory {
    public static volatile MPFNearbyLandingComponentFactory LIZ;

    public static MPFNearbyLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFNearbyLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFNearbyLandingComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2160;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFNearbyLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        DefaultHomePageFlavorService.LJIJJ().LJIILL();
        return true;
    }
}
