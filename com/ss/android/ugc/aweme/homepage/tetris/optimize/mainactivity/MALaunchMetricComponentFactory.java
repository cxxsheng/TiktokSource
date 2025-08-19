package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MALaunchMetricComponentFactory implements IBaseComponentFactory {
    public static volatile MALaunchMetricComponentFactory LIZ;

    public static MALaunchMetricComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MALaunchMetricComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MALaunchMetricComponentFactory();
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
        return 8000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MALaunchMetricComponent();
    }
}
