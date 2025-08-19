package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C0O4J;
import X.C1021870cac;
import X.C202377140m;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes36.dex */
public final class MPFFollowFeedAidCacheAdvanceCheckComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFollowFeedAidCacheAdvanceCheckComponentFactory LIZ;

    public static MPFFollowFeedAidCacheAdvanceCheckComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFollowFeedAidCacheAdvanceCheckComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFollowFeedAidCacheAdvanceCheckComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2050;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFollowFeedAidCacheAdvanceCheckComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        boolean z = C1021870cac.LIZ;
        if (C1021870cac.LIZ && C202377140m.LJI) {
            return true;
        }
        return false;
    }
}
