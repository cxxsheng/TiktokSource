package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAFamiliarTabColdLaunchRequestComponentFactory implements IBaseComponentFactory {
    public static volatile MAFamiliarTabColdLaunchRequestComponentFactory LIZ;

    public static MAFamiliarTabColdLaunchRequestComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAFamiliarTabColdLaunchRequestComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAFamiliarTabColdLaunchRequestComponentFactory();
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
        return 10000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFamiliarTabColdLaunchRequestComponent();
    }
}
