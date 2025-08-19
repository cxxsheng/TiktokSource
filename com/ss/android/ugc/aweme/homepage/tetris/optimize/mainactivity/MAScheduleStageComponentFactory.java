package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAScheduleStageComponentFactory implements IBaseComponentFactory {
    public static volatile MAScheduleStageComponentFactory LIZ;

    public static MAScheduleStageComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAScheduleStageComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAScheduleStageComponentFactory();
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
        return new MAScheduleStageComponent();
    }
}
