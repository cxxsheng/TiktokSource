package com.ss.android.ugc.aweme.following.service;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class FollowRelationComponentFactory implements IBaseComponentFactory {
    public static volatile FollowRelationComponentFactory LIZ;

    public static FollowRelationComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (FollowRelationComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new FollowRelationComponentFactory();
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
        return 20000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new FollowRelationComponent();
    }
}
