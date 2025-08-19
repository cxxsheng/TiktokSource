package com.ss.android.ugc.aweme.closefriends.homepage;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class ProfileMomentStateComponentFactory implements IBaseComponentFactory {
    public static volatile ProfileMomentStateComponentFactory LIZ;

    public static ProfileMomentStateComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (ProfileMomentStateComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new ProfileMomentStateComponentFactory();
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
        return 12000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new ProfileMomentStateComponent();
    }
}
