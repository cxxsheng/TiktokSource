package com.ss.android.ugc.aweme.closefriends.moment3.cache;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class SocialAwemeCacheTasksComponentFactory implements IBaseComponentFactory {
    public static volatile SocialAwemeCacheTasksComponentFactory LIZ;

    public static SocialAwemeCacheTasksComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (SocialAwemeCacheTasksComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new SocialAwemeCacheTasksComponentFactory();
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
        return 13000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new SocialAwemeCacheTasksComponent();
    }
}
