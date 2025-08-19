package com.ss.android.ugc.aweme.basic.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFNearbyLifeServiceOfflineDebugToolsComponentFactory implements IBaseComponentFactory {
    public static volatile MPFNearbyLifeServiceOfflineDebugToolsComponentFactory LIZ;

    public static MPFNearbyLifeServiceOfflineDebugToolsComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFNearbyLifeServiceOfflineDebugToolsComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFNearbyLifeServiceOfflineDebugToolsComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2200;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFNearbyLifeServiceOfflineDebugToolsComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        DefaultHomePageFlavorService.LJIJJ().LJIILL();
        return false;
    }
}
