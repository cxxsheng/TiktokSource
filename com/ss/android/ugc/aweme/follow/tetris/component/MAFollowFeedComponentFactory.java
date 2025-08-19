package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAFollowFeedComponentFactory implements IBaseComponentFactory {
    public static volatile MAFollowFeedComponentFactory LIZ;

    public static MAFollowFeedComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAFollowFeedComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAFollowFeedComponentFactory();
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
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFollowFeedComponent();
    }
}
