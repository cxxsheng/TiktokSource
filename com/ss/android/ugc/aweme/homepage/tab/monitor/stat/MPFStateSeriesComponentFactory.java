package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFStateSeriesComponentFactory implements IBaseComponentFactory {
    public static volatile MPFStateSeriesComponentFactory LIZ;

    public static MPFStateSeriesComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFStateSeriesComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFStateSeriesComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 52000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFStateSeriesComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return HomeStateSeriesExp.LIZ();
    }
}
