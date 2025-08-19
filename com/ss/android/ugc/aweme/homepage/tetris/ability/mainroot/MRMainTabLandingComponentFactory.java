package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MRMainTabLandingComponentFactory implements IBaseComponentFactory {
    public static volatile MRMainTabLandingComponentFactory LIZ;

    public static MRMainTabLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRMainTabLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRMainTabLandingComponentFactory();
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
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MRMainTabLandingComponent();
    }
}
