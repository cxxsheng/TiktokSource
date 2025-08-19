package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MADexImageComponentFactory implements IBaseComponentFactory {
    public static volatile MADexImageComponentFactory LIZ;

    public static MADexImageComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MADexImageComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MADexImageComponentFactory();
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
        return 17000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MADexImageComponent();
    }
}
