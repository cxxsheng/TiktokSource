package com.ss.android.ugc.aweme.im.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFMessageTabComponentFactory implements IBaseComponentFactory {
    public static volatile MPFMessageTabComponentFactory LIZ;

    public static MPFMessageTabComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFMessageTabComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFMessageTabComponentFactory();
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
        return 2100;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFMessageTabComponent();
    }
}
