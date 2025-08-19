package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHotLaunchEnterFamiliarComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHotLaunchEnterFamiliarComponentFactory LIZ;

    public static MPFHotLaunchEnterFamiliarComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHotLaunchEnterFamiliarComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHotLaunchEnterFamiliarComponentFactory();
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
        return 1500;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHotLaunchEnterFamiliarComponent();
    }
}
