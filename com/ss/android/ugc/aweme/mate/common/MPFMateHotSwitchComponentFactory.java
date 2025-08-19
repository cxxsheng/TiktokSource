package com.ss.android.ugc.aweme.mate.common;

import X.C0O4J;
import X.C19362310iI;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFMateHotSwitchComponentFactory implements IBaseComponentFactory {
    public static volatile MPFMateHotSwitchComponentFactory LIZ;

    public static MPFMateHotSwitchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFMateHotSwitchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFMateHotSwitchComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2900;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFMateHotSwitchComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return C19362310iI.LIZIZ.LJIILIIL();
    }
}
