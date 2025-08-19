package com.ss.android.ugc.aweme.gateway;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFMonitorColdLandingTabComponentFactory implements IBaseComponentFactory {
    public static volatile MPFMonitorColdLandingTabComponentFactory LIZ;

    public static MPFMonitorColdLandingTabComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFMonitorColdLandingTabComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFMonitorColdLandingTabComponentFactory();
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
        return 55000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFMonitorColdLandingTabComponent();
    }
}
