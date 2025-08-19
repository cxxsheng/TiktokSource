package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C0O4J;
import X.C1021870cac;
import X.C202377140m;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes36.dex */
public final class MFFollowFeedAidCacheAdvanceCheckComponentFactory implements IBaseComponentFactory {
    public static volatile MFFollowFeedAidCacheAdvanceCheckComponentFactory LIZ;

    public static MFFollowFeedAidCacheAdvanceCheckComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFFollowFeedAidCacheAdvanceCheckComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFFollowFeedAidCacheAdvanceCheckComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 12000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFollowFeedAidCacheAdvanceCheckComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        boolean z = C1021870cac.LIZ;
        if (!C1021870cac.LIZ && C202377140m.LJI) {
            return true;
        }
        return false;
    }
}
