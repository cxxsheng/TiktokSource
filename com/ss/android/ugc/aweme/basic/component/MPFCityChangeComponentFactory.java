package com.ss.android.ugc.aweme.basic.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFCityChangeComponentFactory implements IBaseComponentFactory {
    public static volatile MPFCityChangeComponentFactory LIZ;

    public static MPFCityChangeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFCityChangeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFCityChangeComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2120;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFCityChangeComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        DefaultHomePageFlavorService.LJIJJ().LJIILL();
        return true;
    }
}
