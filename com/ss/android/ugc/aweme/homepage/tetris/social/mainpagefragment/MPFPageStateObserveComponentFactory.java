package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPageStateObserveComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPageStateObserveComponentFactory LIZ;

    public static MPFPageStateObserveComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPageStateObserveComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPageStateObserveComponentFactory();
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
        return 32000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPageStateObserveComponent();
    }
}
