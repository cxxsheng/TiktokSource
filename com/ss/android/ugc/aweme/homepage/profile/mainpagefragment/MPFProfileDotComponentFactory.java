package com.ss.android.ugc.aweme.homepage.profile.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFProfileDotComponentFactory implements IBaseComponentFactory {
    public static volatile MPFProfileDotComponentFactory LIZ;

    public static MPFProfileDotComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFProfileDotComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFProfileDotComponentFactory();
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
        return new MPFProfileDotComponent();
    }
}
