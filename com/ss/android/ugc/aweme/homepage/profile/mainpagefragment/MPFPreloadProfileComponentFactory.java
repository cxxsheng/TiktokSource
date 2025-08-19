package com.ss.android.ugc.aweme.homepage.profile.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPreloadProfileComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPreloadProfileComponentFactory LIZ;

    public static MPFPreloadProfileComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPreloadProfileComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPreloadProfileComponentFactory();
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
        return 1200;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPreloadProfileComponent();
    }
}
