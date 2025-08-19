package com.ss.android.ugc.aweme.feed.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.feed.experiment.MAQuitOptExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MARecommendFeedQuitOptComponentFactory implements IBaseComponentFactory {
    public static volatile MARecommendFeedQuitOptComponentFactory LIZ;

    public static MARecommendFeedQuitOptComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MARecommendFeedQuitOptComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MARecommendFeedQuitOptComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MARecommendFeedQuitOptComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) MAQuitOptExp.LIZ.getValue()).booleanValue();
    }
}
