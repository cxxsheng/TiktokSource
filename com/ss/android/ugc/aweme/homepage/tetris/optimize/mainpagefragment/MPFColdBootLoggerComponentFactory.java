package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFColdBootLoggerComponentFactory implements IBaseComponentFactory {
    public static volatile MPFColdBootLoggerComponentFactory LIZ;

    public static MPFColdBootLoggerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFColdBootLoggerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFColdBootLoggerComponentFactory();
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
        return new MPFColdBootLoggerComponent();
    }
}
