package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MateObdTabClickComponentFactory implements IBaseComponentFactory {
    public static volatile MateObdTabClickComponentFactory LIZ;

    public static MateObdTabClickComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MateObdTabClickComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MateObdTabClickComponentFactory();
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
        return 1560;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MateObdTabClickComponent();
    }
}
