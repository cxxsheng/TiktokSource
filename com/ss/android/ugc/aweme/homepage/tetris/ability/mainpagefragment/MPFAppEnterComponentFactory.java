package com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFAppEnterComponentFactory implements IBaseComponentFactory {
    public static volatile MPFAppEnterComponentFactory LIZ;

    public static MPFAppEnterComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFAppEnterComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFAppEnterComponentFactory();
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
        return new MPFAppEnterComponent();
    }
}
