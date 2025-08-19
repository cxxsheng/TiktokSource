package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFColdLandingComponentFactory implements IBaseComponentFactory {
    public static volatile MPFColdLandingComponentFactory LIZ;

    public static MPFColdLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFColdLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFColdLandingComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFColdLandingComponent();
    }
}
