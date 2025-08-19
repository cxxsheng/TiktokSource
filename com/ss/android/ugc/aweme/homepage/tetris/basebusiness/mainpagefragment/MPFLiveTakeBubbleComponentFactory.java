package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFLiveTakeBubbleComponentFactory implements IBaseComponentFactory {
    public static volatile MPFLiveTakeBubbleComponentFactory LIZ;

    public static MPFLiveTakeBubbleComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFLiveTakeBubbleComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFLiveTakeBubbleComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 23000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFLiveTakeBubbleComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return DefaultHomePageFlavorService.LJIJJ().LIZJ();
    }
}
