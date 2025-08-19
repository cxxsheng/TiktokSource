package com.ss.android.ugc.aweme.basic.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFTabRefreshComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTabRefreshComponentFactory LIZ;

    public static MPFTabRefreshComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTabRefreshComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTabRefreshComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2140;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFTabRefreshComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        DefaultHomePageFlavorService.LJIJJ().LJIILL();
        return true;
    }
}
