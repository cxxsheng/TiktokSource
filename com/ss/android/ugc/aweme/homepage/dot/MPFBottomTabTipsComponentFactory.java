package com.ss.android.ugc.aweme.homepage.dot;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFBottomTabTipsComponentFactory implements IBaseComponentFactory {
    public static volatile MPFBottomTabTipsComponentFactory LIZ;

    public static MPFBottomTabTipsComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFBottomTabTipsComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFBottomTabTipsComponentFactory();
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
        return 6000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFBottomTabTipsComponent();
    }
}
