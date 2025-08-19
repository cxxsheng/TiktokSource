package com.ss.android.ugc.aweme.recommend;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFRecommendComponentFactory implements IBaseComponentFactory {
    public static volatile MPFRecommendComponentFactory LIZ;

    public static MPFRecommendComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFRecommendComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFRecommendComponentFactory();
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
        return 1530;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFRecommendComponent();
    }
}
