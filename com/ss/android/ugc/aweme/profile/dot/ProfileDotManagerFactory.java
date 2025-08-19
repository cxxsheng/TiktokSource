package com.ss.android.ugc.aweme.profile.dot;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class ProfileDotManagerFactory implements IBaseComponentFactory {
    public static volatile ProfileDotManagerFactory LIZ;

    public static ProfileDotManagerFactory LIZJ() {
        if (LIZ == null) {
            synchronized (ProfileDotManagerFactory.class) {
                if (LIZ == null) {
                    LIZ = new ProfileDotManagerFactory();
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
    public final C0O4J<State> LIZ() {
        return ProfileDotManager.a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 19000;
    }
}
