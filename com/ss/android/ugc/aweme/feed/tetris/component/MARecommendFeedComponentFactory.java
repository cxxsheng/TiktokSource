package com.ss.android.ugc.aweme.feed.tetris.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MARecommendFeedComponentFactory implements IBaseComponentFactory {
    public static volatile MARecommendFeedComponentFactory LIZ;

    public static MARecommendFeedComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MARecommendFeedComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MARecommendFeedComponentFactory();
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
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MARecommendFeedComponent();
    }
}
