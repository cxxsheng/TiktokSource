package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFTabSwitchLoadingComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTabSwitchLoadingComponentFactory LIZ;

    public static MPFTabSwitchLoadingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTabSwitchLoadingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTabSwitchLoadingComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFTabSwitchLoadingComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return HomeTopTabFragLoadDelay.LIZ();
    }
}
