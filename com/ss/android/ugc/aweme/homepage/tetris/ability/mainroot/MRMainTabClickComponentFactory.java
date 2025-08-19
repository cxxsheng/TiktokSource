package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MRMainTabClickComponentFactory implements IBaseComponentFactory {
    public static volatile MRMainTabClickComponentFactory LIZ;

    public static MRMainTabClickComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRMainTabClickComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRMainTabClickComponentFactory();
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
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MRMainTabClickComponent();
    }
}
