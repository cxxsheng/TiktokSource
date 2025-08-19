package com.ss.android.ugc.aweme.homepage.antiburn;

import X.C0O4J;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFAntiBurnComponentFactory implements IBaseComponentFactory {
    public static volatile MPFAntiBurnComponentFactory LIZ;

    public static MPFAntiBurnComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFAntiBurnComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFAntiBurnComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 53000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFAntiBurnComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ScreenInBurnStrategyV6Experiment.LIZ();
    }
}
