package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomePizzaComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHomePizzaComponentFactory LIZ;

    public static MPFHomePizzaComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomePizzaComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomePizzaComponentFactory();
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
        return 36000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomePizzaComponent();
    }
}
