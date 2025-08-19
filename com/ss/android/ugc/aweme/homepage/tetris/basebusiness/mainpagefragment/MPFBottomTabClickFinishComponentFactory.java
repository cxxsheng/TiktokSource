package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFBottomTabClickFinishComponentFactory implements IBaseComponentFactory {
    public static volatile MPFBottomTabClickFinishComponentFactory LIZ;

    public static MPFBottomTabClickFinishComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFBottomTabClickFinishComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFBottomTabClickFinishComponentFactory();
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
        return 14000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFBottomTabClickFinishComponent();
    }
}
