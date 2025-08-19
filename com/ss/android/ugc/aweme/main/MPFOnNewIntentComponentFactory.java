package com.ss.android.ugc.aweme.main;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFOnNewIntentComponentFactory implements IBaseComponentFactory {
    public static volatile MPFOnNewIntentComponentFactory LIZ;

    public static MPFOnNewIntentComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFOnNewIntentComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFOnNewIntentComponentFactory();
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
        return 40000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFOnNewIntentComponent();
    }
}
