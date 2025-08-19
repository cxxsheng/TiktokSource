package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C0O4J;
import X.C1021870cac;
import X.C202377140m;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes36.dex */
public final class MPFFollowFeedAidPreloadPlayComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFollowFeedAidPreloadPlayComponentFactory LIZ;

    public static MPFFollowFeedAidPreloadPlayComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFollowFeedAidPreloadPlayComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFollowFeedAidPreloadPlayComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2075;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFollowFeedAidPreloadPlayComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ && C202377140m.LJII) {
            return true;
        }
        return false;
    }
}
