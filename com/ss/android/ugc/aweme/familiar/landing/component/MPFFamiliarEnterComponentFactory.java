package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFFamiliarEnterComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFamiliarEnterComponentFactory LIZ;

    public static MPFFamiliarEnterComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFamiliarEnterComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFamiliarEnterComponentFactory();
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
        return 1800;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFamiliarEnterComponent();
    }
}
