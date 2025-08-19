package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFFamiliarTabClickComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFamiliarTabClickComponentFactory LIZ;

    public static MPFFamiliarTabClickComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFamiliarTabClickComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFamiliarTabClickComponentFactory();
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
        return 2700;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFamiliarTabClickComponent();
    }
}
