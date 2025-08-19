package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MRStateManagerComponentFactory implements IBaseComponentFactory {
    public static volatile MRStateManagerComponentFactory LIZ;

    public static MRStateManagerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRStateManagerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRStateManagerComponentFactory();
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
        return new MRStateManagerComponent();
    }
}
