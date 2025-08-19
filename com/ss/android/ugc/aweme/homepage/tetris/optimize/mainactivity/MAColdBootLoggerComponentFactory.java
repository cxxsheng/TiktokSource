package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAColdBootLoggerComponentFactory implements IBaseComponentFactory {
    public static volatile MAColdBootLoggerComponentFactory LIZ;

    public static MAColdBootLoggerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAColdBootLoggerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAColdBootLoggerComponentFactory();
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
        return 12000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAColdBootLoggerComponent();
    }
}
