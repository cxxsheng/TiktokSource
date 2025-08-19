package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFTabLandBackComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTabLandBackComponentFactory LIZ;

    public static MPFTabLandBackComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTabLandBackComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTabLandBackComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 41000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFTabLandBackComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return DefaultHomePageFlavorService.LJIJJ().LJIIJJI();
    }
}
