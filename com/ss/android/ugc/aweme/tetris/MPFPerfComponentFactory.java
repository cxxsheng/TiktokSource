package com.ss.android.ugc.aweme.tetris;

import X.C0O4J;

/* loaded from: classes12.dex */
public final class MPFPerfComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPerfComponentFactory LIZ;

    public static MPFPerfComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPerfComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPerfComponentFactory();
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
        return new MPFPerfComponent();
    }
}
