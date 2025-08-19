package com.ss.android.ugc.aweme.familiar.utils;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MASocialSceneStatisticsComponentFactory implements IBaseComponentFactory {
    public static volatile MASocialSceneStatisticsComponentFactory LIZ;

    public static MASocialSceneStatisticsComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MASocialSceneStatisticsComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MASocialSceneStatisticsComponentFactory();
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
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MASocialSceneStatisticsComponent();
    }
}
