package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFLauncherPageStateComponentFactory implements IBaseComponentFactory {
    public static volatile MPFLauncherPageStateComponentFactory LIZ;

    public static MPFLauncherPageStateComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFLauncherPageStateComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFLauncherPageStateComponentFactory();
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
        return 29000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFLauncherPageStateComponent();
    }
}
