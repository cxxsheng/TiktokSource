package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MASnapShotViewComponentFactory implements IBaseComponentFactory {
    public static volatile MASnapShotViewComponentFactory LIZ;

    public static MASnapShotViewComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MASnapShotViewComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MASnapShotViewComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MASnapShotViewComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return DefaultHomePageFlavorService.LJIJJ().LIZ();
    }
}
