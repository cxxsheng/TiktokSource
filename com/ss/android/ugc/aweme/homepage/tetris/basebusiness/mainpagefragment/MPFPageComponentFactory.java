package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPageComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPageComponentFactory LIZ;

    public static MPFPageComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPageComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPageComponentFactory();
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
        return 30000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPageComponent();
    }
}
